package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.UUID

class CloudTtsPlugin : KigPlugin {
    override val descriptor = PluginDescriptor("engine.cloud-tts", "云端语音合成", "使用云端声音朗读文字", version = "1.0.0", license = "GPL-3.0-only")
    override val localization = PluginLocalization("zh-CN", listOf("zh-CN", "en", "ko", "ja"))
    private var strings = PluginStrings(emptyMap())
    private lateinit var environment: PluginEnvironment

    private fun labels(locale: String): (String, String) -> String =
        { key, fallback -> strings.text(key, locale, fallback = fallback) }

    private lateinit var settings: CloudTtsSettings
    private lateinit var engine: CloudTtsEngine
    private lateinit var guides: CloudApiGuides
    private val drafts = linkedMapOf<String, CloudVoiceDraft>()
    override val tts: TtsEngine get() = engine
    override val voiceManager: VoiceManager get() = manager
    private val manager = object : VoiceManager {
        override suspend fun command(command: VoiceCommand): PluginOutcome = outcome(environment.locale) {
            val copy = labels(environment.locale)
            when (command.operation) {
                VoiceOperation.SELECT -> { settings.selectVoice(requireNotNull(command.voiceId) { throw LocalizedSettingIssue(copy("action.choose_voice", "请选择声音")) }); PluginOutcome.RefreshUi }
                VoiceOperation.DELETE -> {
                    if (command.packId != null) settings.removePack(command.packId!!) else settings.removeVoice(requireNotNull(command.voiceId) { throw LocalizedSettingIssue(copy("action.choose_voice", "请选择声音")) })
                    PluginOutcome.RefreshUi
                }
                VoiceOperation.RENAME -> {
                    val name = requireNotNull(command.value) { throw LocalizedSettingIssue(copy("action.enter_name", "请输入名称")) }
                    if (command.packId != null) {
                        val pack = pack(command.packId!!)
                        settings.updatePack(pack.id, VoicePackMetadata(name, pack.remark, pack.pinned, pack.order))
                    } else settings.renameVoice(requireNotNull(command.voiceId), name)
                    PluginOutcome.RefreshUi
                }
                VoiceOperation.UPDATE_METADATA -> { settings.updatePack(requireNotNull(command.packId), requireNotNull(command.metadata)); PluginOutcome.RefreshUi }
                VoiceOperation.SET_AVATAR -> { settings.setAvatar(requireNotNull(command.packId), requireNotNull(command.resourcePath)); PluginOutcome.RefreshUi }
                VoiceOperation.REORDER -> { settings.reorderPacks(command.order); PluginOutcome.RefreshUi }
                VoiceOperation.REFRESH -> PluginOutcome.RefreshUi
                else -> PluginOutcome.Message(copy("action.manage_voices", "请在云端语音合成中管理账户和声音"))
            }
        }
    }
    override suspend fun attach(environment: PluginEnvironment) {
        withContext(Dispatchers.IO) {
            strings = PluginStrings.fromAssets(environment.assets)
            this@CloudTtsPlugin.environment = environment
            settings = CloudTtsSettings(environment.storage)
            guides = CloudApiGuides(environment)
            engine = CloudTtsEngine(settings, copy = { key, fallback -> strings.text(key, environment.locale, fallback = fallback) })
        }
    }
    override val contributions get() = contributions(PluginContext("", ""))
    override fun contributions(context: PluginContext): PluginContributions {
        val copy = labels(context.locale)
        return PluginContributions(settingsEntries = listOf(
        SettingsEntry("cloud-tts", copy("plugin.title", "云端语音合成"), "settings", PluginIcon.SPEAKER, "audio", copy("action.audio", "音频"), copy("plugin.summary", "管理云端账户和声音"), 40)))
    }
    override fun page(pageId: String, context: PluginContext): PluginPage? {
        val copy = labels(context.locale)
        return guides.page(pageId, context.locale, copy) ?: ttsSettingsPage(settings, drafts, pageId, copy)
    }
    override suspend fun execute(actionId: String, context: PluginContext): PluginOutcome = outcome(context.locale) {
        val copy = labels(context.locale)
        val p = actionId.split('/')
        fun id() = ttsDecode(requireNotNull(p.getOrNull(1)))
        fun account() = settings.providers().firstOrNull { it.id == id() } ?: throw LocalizedSettingIssue(copy("account.removed", "此账户已移除"))
        fun value() = context.inputs["value"]?.trim() ?: throw LocalizedSettingIssue(copy("action.input_retry", "请重新打开设置项并保存"))
        fun draft() = drafts[id()] ?: throw LocalizedSettingIssue(copy("action.draft_gone", "声音草稿已失效，请重新添加"))
        when (p[0]) {
            "guides", "guide" -> if (guides.page(actionId, context.locale, copy) != null)
                PluginOutcome.OpenPluginPage(descriptor.id, actionId)
            else PluginOutcome.Message(copy("guide.missing", "暂无接入说明"))
            "provider", "pack", "voice" -> { requireNotNull(page(actionId, context)); PluginOutcome.OpenPluginPage(descriptor.id, actionId) }
            "add-provider" -> if (p.size == 1) PluginOutcome.Menu(copy("action.choose_provider", "选择服务商"), CloudTtsProvider.entries.map { PageAction("add-provider/${it.key}", it.displayName(copy), PluginIcon.SPEAKER) })
                else { val next = settings.addProvider(CloudTtsProvider.of(p[1])); PluginOutcome.OpenPluginPage(descriptor.id, "provider/${ttsEncode(next.id)}") }
            "toggle" -> { settings.toggleProvider(id()); PluginOutcome.RefreshUi }
            "select-provider" -> { settings.selectProvider(id()); PluginOutcome.RefreshUi }
            "remove-provider" -> { val c = account(); PluginOutcome.Confirm(copy("action.remove_account", "移除此账户？"), copy("action.remove_notice", "将移除此账户及其语音包和声音：") + " " + c.name, PageAction("remove-provider-confirm/${ttsEncode(c.id)}", copy("account.remove", "移除"), PluginIcon.CLOSE, symbol = "delete"), cancelLabel = copy("feedback.cancel", "取消")) }
            "remove-provider-confirm" -> { settings.removeProvider(id()); PluginOutcome.OpenPluginPage(descriptor.id, "settings") }
            "edit" -> {
                val c = account(); val field = ttsFields(c, copy).firstOrNull { it.key == p.getOrNull(2) } ?: throw LocalizedSettingIssue(copy("action.settings_gone", "此设置项已失效"))
                PluginOutcome.TextInput(field.label, "save/${ttsEncode(c.id)}/${field.key}", field.value, secret = field.secret)
            }
            "save" -> { settings.updateProvider(id(), requireNotNull(p.getOrNull(2)), value()); PluginOutcome.RefreshUi }
            "add-pack" -> { val c = account(); PluginOutcome.TextInput(copy("pack.name", "语音包名称"), "new-pack/${ttsEncode(c.id)}") }
            "new-pack" -> { val c = account(); val pack = settings.createPack(c.id, value()); PluginOutcome.OpenPluginPage(descriptor.id, "pack/${ttsEncode(pack.id)}") }
            "remove-pack" -> { val pack = pack(id()); PluginOutcome.Confirm(copy("action.remove_pack", "移除此语音包？"), pack.name, PageAction("remove-pack-confirm/${ttsEncode(pack.id)}", copy("account.remove", "移除"), PluginIcon.CLOSE, symbol = "delete"), cancelLabel = copy("feedback.cancel", "取消")) }
            "remove-pack-confirm" -> { val pack = pack(id()); settings.removePack(pack.id); PluginOutcome.OpenPluginPage(descriptor.id, "provider/${ttsEncode(pack.providerId)}") }
            "add-voice" -> {
                val pack = pack(id()); val provider = settings.providers().first { it.id == pack.providerId }
                val options = CloudVoiceKind.entries.filter(provider.provider::supports).map { kind ->
                    val symbol = when (kind) {
                        CloudVoiceKind.PRESET -> "volume_up"
                        CloudVoiceKind.CLONE -> "record_voice_over"
                        CloudVoiceKind.DESIGN -> "tune"
                    }
                    PageAction("new-voice/${ttsEncode(pack.id)}/${kind.name}", kind.label(copy), PluginIcon.SPEAKER, symbol)
                }
                PluginOutcome.Menu(copy("voice.add", "添加声音"), options)
            }
            "new-voice" -> {
                val pack = pack(id()); val kind = CloudVoiceKind.valueOf(requireNotNull(p.getOrNull(2)))
                val provider = settings.providers().first { it.id == pack.providerId }.provider
                if (!provider.supports(kind)) throw CloudSettingIssue("voice.unsupported_kind", "此服务不支持该音色类型")
                if (drafts.size >= 8) discardDraft(drafts.keys.first())
                val preset = when {
                    provider == CloudTtsProvider.MIMO && kind == CloudVoiceKind.PRESET -> "MiMo" to "mimo_default"
                    provider == CloudTtsProvider.DEEPSEEK -> "Stella" to "stella"
                    else -> "" to ""
                }
                val draft = CloudVoiceDraft(UUID.randomUUID().toString(), pack.id, kind, provider,
                    name = preset.first, remoteId = preset.second)
                drafts[draft.id] = draft
                PluginOutcome.OpenPluginPage(descriptor.id, "draft/${ttsEncode(draft.id)}")
            }
            "edit-draft" -> {
                val draft = draft(); val field = draft.fields(copy).firstOrNull { it.key == p.getOrNull(2) } ?: throw LocalizedSettingIssue(copy("action.settings_gone", "此设置项已失效"))
                if (draft.provider == CloudTtsProvider.DEEPSEEK && field.key == "remoteId")
                    PluginOutcome.Menu(field.label, DEEPSEEK_TTS_VOICES.map { voice ->
                        PageAction("deepseek-voice/${ttsEncode(draft.id)}/$voice", deepSeekVoiceName(voice), PluginIcon.SPEAKER)
                    })
                else PluginOutcome.TextInput(field.label, "save-draft/${ttsEncode(draft.id)}/${field.key}", field.value,
                    multiline = field.key == "instruction")
            }
            "deepseek-voice" -> {
                val draft = draft()
                val selected = p.getOrNull(2)
                if (draft.provider != CloudTtsProvider.DEEPSEEK || selected == null || selected !in DEEPSEEK_TTS_VOICES)
                    throw CloudSettingIssue("deepseek.voice_invalid", "请选择 Stella 或 Tide")
                val name = if (draft.name == deepSeekVoiceName(draft.remoteId)) deepSeekVoiceName(selected) else draft.name
                drafts[draft.id] = draft.copy(name = name, remoteId = selected)
                PluginOutcome.RefreshUi
            }
            "choose-reference" -> {
                val draft = draft()
                require(draft.needsReference)
                PluginOutcome.ImportResource(copy("mimo.reference", "参考音频"), settings.references.inbox(draft.id),
                    "receive-reference/${ttsEncode(draft.id)}", mimeTypes = listOf("audio/*"))
            }
            "receive-reference" -> {
                val draft = draft()
                require(draft.needsReference)
                val path = requireNotNull(context.inputs["resourcePath"])
                val reference = withContext(Dispatchers.IO) { settings.references.stage(draft.id, path) }
                settings.references.remove(draft.referencePath)
                drafts[draft.id] = draft.copy(referencePath = reference)
                PluginOutcome.RefreshUi
            }
            "save-draft" -> { val draft = draft(); val text = value(); require(text.length <= 512) { throw LocalizedSettingIssue(copy("action.too_long", "内容过长")) }; drafts[draft.id] = draft.update(requireNotNull(p.getOrNull(2)), text); PluginOutcome.RefreshUi }
            "save-voice" -> {
                val draft = draft(); val pack = pack(draft.packId)
                settings.addVoice(pack.id, pack.providerId, draft.name, draft.language, draft.kind, draft.remoteId,
                    draft.description, draft.instruction, draft.referencePath)
                drafts.remove(draft.id); PluginOutcome.OpenPluginPage(descriptor.id, "pack/${ttsEncode(pack.id)}")
            }
            "cancel-voice" -> { val draft = draft(); discardDraft(draft.id); PluginOutcome.OpenPluginPage(descriptor.id, "pack/${ttsEncode(draft.packId)}") }
            "select-voice" -> { settings.selectVoice(id()); PluginOutcome.RefreshUi }
            "rename-voice" -> { val voice = settings.voiceList().first { it.id == id() }; PluginOutcome.TextInput(copy("voice.name", "声音名称"), "save-voice-name/${ttsEncode(voice.id)}", voice.name) }
            "save-voice-name" -> { settings.renameVoice(id(), value()); PluginOutcome.RefreshUi }
            "remove-voice" -> { val voice = settings.voiceList().first { it.id == id() }; PluginOutcome.Confirm(copy("action.remove_voice", "移除此声音？"), voice.name, PageAction("remove-voice-confirm/${ttsEncode(voice.id)}", copy("account.remove", "移除"), PluginIcon.CLOSE, symbol = "delete"), cancelLabel = copy("feedback.cancel", "取消")) }
            "remove-voice-confirm" -> { settings.removeVoice(id()); PluginOutcome.RefreshUi }
            else -> PluginOutcome.Message(copy("action.result_gone", "此操作已失效，请重新打开页面"))
        }
    }
    private fun discardDraft(id: String) = settings.references.remove(drafts.remove(id)?.referencePath)
    override suspend fun close() {
        if (::settings.isInitialized) drafts.keys.toList().forEach(::discardDraft)
        if (::engine.isInitialized) engine.close()
    }
    private fun pack(id: String) = settings.packList().firstOrNull { it.id == id } ?: throw CloudSettingIssue("feedback.pack_removed", "此语音包已移除")
    private inline fun outcome(locale: String, block: () -> PluginOutcome): PluginOutcome = try { block() }
        catch (error: CloudSettingIssue) { PluginOutcome.Message(labels(locale)(error.key, requireNotNull(error.message))) }
        catch (error: LocalizedSettingIssue) { PluginOutcome.Message(requireNotNull(error.message)) }
        catch (_: IllegalArgumentException) { PluginOutcome.Message(strings.text("action.account_check", locale, fallback = "请检查账户设置")) }
        catch (_: IllegalStateException) { PluginOutcome.Message(strings.text("action.result_gone", locale, fallback = "此操作已失效，请重新打开页面")) }
        catch (_: NoSuchElementException) { PluginOutcome.Message(strings.text("action.item_gone", locale, fallback = "此条目已移除，请返回重新选择")) }
}
