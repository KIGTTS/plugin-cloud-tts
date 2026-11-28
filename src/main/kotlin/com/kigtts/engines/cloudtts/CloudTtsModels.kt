package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.*
import org.json.JSONArray
import org.json.JSONObject
import java.net.URI
import java.util.UUID

enum class CloudTtsProvider(val key: String, val label: String, val defaultEndpoint: String) {
    TENCENT("tencent", "腾讯云", "https://tts.tencentcloudapi.com"),
    ALIYUN("aliyun", "阿里云", "https://nls-gateway-cn-shanghai.aliyuncs.com/stream/v1/tts"),
    AZURE("azure", "Azure", "https://eastasia.tts.speech.microsoft.com/cognitiveservices/v1"),
    BAIDU("baidu", "百度云", "https://tsn.baidu.com/text2audio"),
    IFlytek("iflytek", "讯飞", "https://tts-api.xfyun.cn/v2/tts"),
    MIMO("mimo", "Xiaomi MiMo", "https://api.xiaomimimo.com/v1/chat/completions"),
    DEEPSEEK("deepseek", "DeepSeek", "https://api.deepseek.com/v1/tools/tts");
    internal val apiKeyOnly get() = this in setOf(AZURE, MIMO, DEEPSEEK)
    companion object { fun of(key: String) = entries.firstOrNull { it.key == if (key == "arzue") "azure" else key } ?: AZURE }
}

enum class CloudVoiceKind { PRESET, CLONE, DESIGN }
internal fun CloudVoiceKind.label(copy: SpeechCopy): String = when (this) {
    CloudVoiceKind.PRESET -> copy("voice.preset", "预设声音")
    CloudVoiceKind.CLONE -> copy("voice.clone", "克隆声音")
    CloudVoiceKind.DESIGN -> copy("voice.design", "音色设计")
}

internal fun CloudTtsProvider.supports(kind: CloudVoiceKind): Boolean = when (kind) {
    CloudVoiceKind.PRESET -> true
    CloudVoiceKind.CLONE -> this == CloudTtsProvider.TENCENT || this == CloudTtsProvider.AZURE || this == CloudTtsProvider.MIMO
    CloudVoiceKind.DESIGN -> this == CloudTtsProvider.MIMO
}

data class CloudTtsConfig(val id: String, val provider: CloudTtsProvider, val name: String,
    val endpoint: String, val apiKey: String = "", val apiSecret: String = "", val appId: String = "",
    val model: String = "", val enabled: Boolean = true) {
    val configured: Boolean get() = runCatching { validate() }.isSuccess && apiKey.isNotBlank() &&
        (provider.apiKeyOnly || apiSecret.isNotBlank()) &&
        (provider !in listOf(CloudTtsProvider.ALIYUN, CloudTtsProvider.IFlytek) || appId.isNotBlank())
    fun validate() {
        val uri = try { URI(endpoint) } catch (_: java.net.URISyntaxException) {
            throw CloudSettingIssue("feedback.endpoint", "请输入有效的服务接口地址")
        }
        require(uri.scheme == "https" || provider == CloudTtsProvider.IFlytek && uri.scheme == "wss") { throw CloudSettingIssue("feedback.https", "接口地址必须使用 HTTPS") }
        require(!uri.host.isNullOrBlank() && uri.rawUserInfo == null && uri.rawFragment == null) { throw CloudSettingIssue("feedback.endpoint", "请输入有效的服务接口地址") }
        require(name.length <= 100 && apiKey.length <= 4096 && apiSecret.length <= 4096 && appId.length <= 512 && model.length <= 256) { throw CloudSettingIssue("feedback.too_long", "设置内容过长") }
    }
}

data class CloudVoice(val id: String, val packId: String, val providerId: String, val name: String,
    val language: String, val kind: CloudVoiceKind, val description: String = "", val remoteId: String = id,
    val instruction: String = "", val referencePath: String? = null)

data class CloudPack(val id: String, val providerId: String, val name: String, val remark: String = "",
    val voiceIds: List<String> = emptyList(), val pinned: Boolean = false, val order: Long = 0,
    val avatarPath: String? = null)

internal fun CloudTtsProvider.displayName(copy: SpeechCopy): String = copy("feedback.$key", label)

internal class CloudTtsSettings(private val storage: PluginStorage) {
    private val file = storage.file("config/cloud-tts.json").also { storage.configuration }
    private val configs = mutableListOf<CloudTtsConfig>()
    private val voices = mutableListOf<CloudVoice>()
    private val packs = mutableListOf<CloudPack>()
    val references = MiMoReferenceAudio(storage)
    var selectedProviderId: String? = null
    var selectedVoiceId: String? = null
    init { runCatching { load(JSONObject(file.readText())) } }
    private fun load(root: JSONObject) {
        selectedProviderId = root.optString("selectedProvider").takeIf { it.isNotBlank() }
        selectedVoiceId = root.optString("selectedVoice").takeIf { it.isNotBlank() }
        root.optJSONArray("configs")?.forEachObject { item ->
            val p = CloudTtsProvider.of(item.optString("provider")); configs += CloudTtsConfig(item.optString("id"), p,
                item.optString("name", p.label), item.optString("endpoint", p.defaultEndpoint).let { if (it.contains("api.arzue.example")) p.defaultEndpoint else it }, item.optString("apiKey"), item.optString("apiSecret"), item.optString("appId"), item.optString("model"), item.optBoolean("enabled", true))
        }
        root.optJSONArray("packs")?.forEachObject { item -> packs += CloudPack(item.optString("id"), item.optString("providerId"), item.optString("name"), item.optString("remark"), item.optJSONArray("voices")?.strings() ?: emptyList(), item.optBoolean("pinned"), item.optLong("order"), item.optString("avatarPath").takeIf { it.isNotBlank() }) }
        root.optJSONArray("voices")?.forEachObject { item -> voices += readCloudVoice(item) }
    }
    fun providers() = configs.toList()
    fun voiceList() = voices.toList()
    fun packList() = packs.toList()
    /** Selected configuration stays visible before credentials are filled so packs can be prepared first. */
    fun currentProvider() = configs.firstOrNull { it.id == selectedProviderId && it.enabled }
        ?: configs.firstOrNull { it.enabled && it.configured }
    fun currentVoice() = voices.firstOrNull { it.id == selectedVoiceId && configs.any { c -> c.id == it.providerId && c.enabled } }
    fun addProvider(provider: CloudTtsProvider): CloudTtsConfig = CloudTtsConfig("${provider.key}-${UUID.randomUUID().toString().take(8)}", provider, provider.label, provider.defaultEndpoint).also { configs += it; selectedProviderId = it.id; save() }
    fun updateProvider(id: String, field: String, value: String) {
        val i = configs.indexOfFirst { it.id == id }; require(i >= 0) { throw CloudSettingIssue("account.removed", "此账户已移除") }; val old = configs[i]
        val next = when (field) { "name" -> old.copy(name = value); "endpoint" -> old.copy(endpoint = value); "apiKey" -> old.copy(apiKey = value); "apiSecret" -> old.copy(apiSecret = value); "appId" -> old.copy(appId = value); "model" -> old.copy(model = value); else -> throw CloudSettingIssue("action.settings_gone", "此设置项已失效") }; next.validate(); configs[i] = next; save()
    }
    fun toggleProvider(id: String) { val i = configs.indexOfFirst { it.id == id }; require(i >= 0); configs[i] = configs[i].copy(enabled = !configs[i].enabled); save() }
    fun selectProvider(id: String) { require(configs.any { it.id == id }); selectedProviderId = id; if (currentVoice()?.providerId != id) selectedVoiceId = voices.firstOrNull { it.providerId == id }?.id; save() }
    fun removeProvider(id: String) {
        val removed = voices.filter { it.providerId == id }
        configs.removeIf { it.id == id }
        packs.removeIf { it.providerId == id }
        voices.removeAll(removed.toSet())
        if (selectedProviderId == id) selectedProviderId = configs.firstOrNull()?.id
        if (removed.any { it.id == selectedVoiceId }) selectedVoiceId = null
        save()
        removed.forEach { references.remove(it.referencePath) }
    }
    fun createPack(providerId: String, name: String, remark: String = ""): CloudPack {
        require(configs.any { it.id == providerId }) { throw CloudSettingIssue("account.removed", "此账户已移除") }
        require(name.isNotBlank() && name.length <= 100 && remark.length <= 500) { throw CloudSettingIssue("feedback.pack_name", "请填写语音包名称（最多 100 字）") }
        return CloudPack("pack-${UUID.randomUUID().toString().take(10)}", providerId, name.trim(), remark).also { packs += it; save() }
    }
    fun addVoice(packId: String, providerId: String, name: String, language: String, kind: CloudVoiceKind,
        remoteId: String, description: String = "", instruction: String = "", referencePath: String? = null): CloudVoice {
        require(packs.any { it.id == packId && it.providerId == providerId }) { throw CloudSettingIssue("feedback.pack_removed", "此语音包已移除") }
        val provider = configs.first { it.id == providerId }.provider
        if ((kind == CloudVoiceKind.DESIGN || provider == CloudTtsProvider.DEEPSEEK) && !provider.supports(kind))
            throw CloudSettingIssue("voice.unsupported_kind", "此服务不支持该音色类型")
        val usesRemoteId = kind == CloudVoiceKind.PRESET || provider != CloudTtsProvider.MIMO
        if (name.isBlank() || name.length > 100 || language.isBlank() || language.length > 64 ||
            usesRemoteId && (remoteId.isBlank() || remoteId.length > 512) || description.length > 500 || instruction.length > 500)
            throw CloudSettingIssue("feedback.voice_fields", "请检查声音名称、语言和音色设置")
        if (kind == CloudVoiceKind.DESIGN && instruction.isBlank())
            throw CloudSettingIssue("mimo.design_missing", "请填写音色描述")
        if (provider == CloudTtsProvider.MIMO && kind == CloudVoiceKind.CLONE && !references.available(referencePath))
            throw CloudSettingIssue("mimo.reference_missing", "请选择 WAV 或 MP3 参考音频")
        val remote = remoteId.trim().takeIf { usesRemoteId }.orEmpty()
        if (provider == CloudTtsProvider.DEEPSEEK && remote !in DEEPSEEK_TTS_VOICES)
            throw CloudSettingIssue("deepseek.voice_invalid", "请选择 Stella 或 Tide")
        if (voices.any { it.packId == packId && it.kind == kind && it.remoteId == remote &&
                it.instruction == instruction && it.referencePath == referencePath })
            throw CloudSettingIssue("feedback.voice_duplicate", "此声音已在语音包中")
        val voice = CloudVoice("voice-${UUID.randomUUID()}", packId, providerId, name.trim(), language.trim(),
            kind, description, remote, instruction, referencePath)
        voices += voice; val i = packs.indexOfFirst { it.id == packId }; packs[i] = packs[i].copy(voiceIds = (packs[i].voiceIds + voice.id).distinct()); if (selectedVoiceId == null) selectedVoiceId = voice.id; save(); return voice
    }
    fun selectVoice(id: String) { val voice = voices.firstOrNull { it.id == id } ?: throw CloudSettingIssue("feedback.voice_removed", "此声音已移除"); require(configs.any { it.id == voice.providerId && it.enabled && it.configured }) { throw CloudSettingIssue("feedback.configure", "请先完成服务配置并启用") }; selectedProviderId = voice.providerId; selectedVoiceId = id; save() }
    fun removePack(id: String) {
        val removed = voices.filter { it.packId == id }
        voices.removeAll(removed.toSet())
        packs.removeIf { it.id == id }
        if (removed.any { it.id == selectedVoiceId }) selectedVoiceId = null
        save()
        removed.forEach { references.remove(it.referencePath) }
    }
    fun removeVoice(id: String) {
        val removed = voices.firstOrNull { it.id == id }
        voices.removeIf { it.id == id }
        packs.indices.forEach { i -> packs[i] = packs[i].copy(voiceIds = packs[i].voiceIds - id) }
        if (selectedVoiceId == id) selectedVoiceId = voices.firstOrNull()?.id
        save()
        references.remove(removed?.referencePath)
    }
    fun renameVoice(id: String, name: String) { require(name.isNotBlank() && name.length <= 100) { throw CloudSettingIssue("feedback.voice_name", "请填写声音名称（最多 100 字）") }; val i = voices.indexOfFirst { it.id == id }; require(i >= 0) { throw CloudSettingIssue("feedback.voice_removed", "此声音已移除") }; voices[i] = voices[i].copy(name = name.trim()); save() }
    fun updatePack(id: String, metadata: VoicePackMetadata) {
        require(metadata.name.isNotBlank() && metadata.name.length <= 100 && metadata.remark.length <= 500) { throw CloudSettingIssue("feedback.pack_metadata", "请填写有效的语音包名称和备注") }
        val index = packs.indexOfFirst { it.id == id }; require(index >= 0) { throw CloudSettingIssue("feedback.pack_removed", "此语音包已移除") }
        packs[index] = packs[index].copy(name = metadata.name.trim(), remark = metadata.remark, pinned = metadata.pinned, order = metadata.order); save()
    }
    fun reorderPacks(ids: List<String>) {
        require(ids.distinct().size == ids.size && ids.all { id -> packs.any { it.id == id } }) { throw CloudSettingIssue("feedback.pack_changed", "语音包列表已变更，请重试") }
        val order = ids + packs.map { it.id }.filter { it !in ids }
        order.forEachIndexed { index, id -> val i = packs.indexOfFirst { it.id == id }; packs[i] = packs[i].copy(order = index.toLong()) }; save()
    }
    fun setAvatar(id: String, sourcePath: String) {
        val index = packs.indexOfFirst { it.id == id }; require(index >= 0) { throw CloudSettingIssue("feedback.pack_removed", "此语音包已移除") }
        val next = CloudVoiceAvatar.copy(storage, sourcePath)
        val previous = packs[index].avatarPath
        packs[index] = packs[index].copy(avatarPath = next); save()
        previous?.let { runCatching { storage.file(it).delete() } }
    }
    fun engineInfo(copy: SpeechCopy = defaultSpeechCopy): TtsInfo {
        val availableIds = configs.filter { it.enabled && it.configured }.map { it.id }.toSet()
        val availableVoices = voices.filter { it.providerId in availableIds && (it.referencePath == null || references.available(it.referencePath)) }
        return TtsInfo(availability = if (availableVoices.isNotEmpty()) EngineAvailability.READY else EngineAvailability.NEEDS_RESOURCES,
            voices = availableVoices.map { it.toInfo(packs, copy) }, selectedVoiceId = currentVoice()?.id?.takeIf { id -> availableVoices.any { it.id == id } },
            role = TtsRole.PROVIDER, managesVoices = true, packs = packs.filter { it.providerId in availableIds }.map { it.toInfo() })
    }
    fun toProvider(): TtsProvider? = if (configs.isEmpty()) null else TtsProvider("engine.cloud-tts", "云端语音合成", engineInfo())
    private fun CloudVoice.toInfo(packs: List<CloudPack>, copy: SpeechCopy) = VoiceInfo(id, name, language,
        listOf(kind.label(copy), description).filter(String::isNotBlank).joinToString(" · "),
        deletable = true, packName = packs.firstOrNull { it.id == packId }?.name, packId = packId)
    private fun CloudPack.toInfo() = VoicePackInfo(id, VoicePackMetadata(name, remark, pinned, order), voiceIds, avatarPath = avatarPath, editable = true, deletable = true,
        providerLabel = configs.firstOrNull { it.id == providerId }?.provider?.label.orEmpty())
    fun save() { val c = JSONArray(); configs.forEach { x -> c.put(JSONObject().put("id", x.id).put("provider", x.provider.key).put("name", x.name).put("endpoint", x.endpoint).put("apiKey", x.apiKey).put("apiSecret", x.apiSecret).put("appId", x.appId).put("model", x.model).put("enabled", x.enabled)) }; val p = JSONArray(); packs.forEach { x -> p.put(JSONObject().put("id", x.id).put("providerId", x.providerId).put("name", x.name).put("remark", x.remark).put("voices", JSONArray(x.voiceIds)).put("pinned", x.pinned).put("order", x.order).put("avatarPath", x.avatarPath)) }; val v = JSONArray(voices.map(::writeCloudVoice)); file.writeText(JSONObject().put("selectedProvider", selectedProviderId).put("selectedVoice", selectedVoiceId).put("configs", c).put("packs", p).put("voices", v).toString(), Charsets.UTF_8) }
}

private fun readCloudVoice(item: JSONObject): CloudVoice {
    val kind = runCatching { CloudVoiceKind.valueOf(item.optString("kind", "PRESET")) }.getOrDefault(CloudVoiceKind.PRESET)
    return CloudVoice(item.optString("id"), item.optString("packId"), item.optString("providerId"),
        item.optString("name"), item.optString("language", "zh-CN"), kind, item.optString("description"),
        item.optString("remoteId", item.optString("id")), item.optString("instruction"),
        item.optString("referencePath").takeIf(String::isNotBlank))
}

private fun writeCloudVoice(voice: CloudVoice) = JSONObject().put("id", voice.id).put("packId", voice.packId)
    .put("providerId", voice.providerId).put("name", voice.name).put("language", voice.language)
    .put("kind", voice.kind.name).put("description", voice.description).put("remoteId", voice.remoteId)
    .put("instruction", voice.instruction).put("referencePath", voice.referencePath)

private fun JSONArray.forEachObject(action: (JSONObject) -> Unit) { for (i in 0 until length()) optJSONObject(i)?.let(action) }
private fun JSONArray.strings() = (0 until length()).map { optString(it) }.filter { it.isNotBlank() }
