package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PcmAudio
import java.util.Locale
import org.json.JSONObject

internal val DEEPSEEK_TTS_VOICES = listOf("stella", "tide")

internal suspend fun deepSeekTts(transport: SpeechTransport, account: CloudTtsConfig, voice: CloudVoice, text: String): PcmAudio {
    if (voice.remoteId !in DEEPSEEK_TTS_VOICES)
        throw EngineException(EngineError.NOT_CONFIGURED, "请选择 DeepSeek 的 Stella 或 Tide 音色")
    val body = JSONObject().put("text", text).put("voice_id", voice.remoteId)
        .put("format", "pcm").put("filter_markdown", true)
    val response = transport.http(SpeechHttpRequest(account.endpoint, body.toString().toByteArray(Charsets.UTF_8),
        headers = mapOf("Authorization" to "Bearer ${account.apiKey}", "Accept" to "audio/pcm")))
    if (response.status == 401 || response.status == 403)
        throw EngineException(EngineError.NOT_CONFIGURED, "请检查 DeepSeek API Key 和语音合成权限")
    if (response.status !in 200..299) speechJson(response, listOf(account.apiKey))
    val mime = response.contentType.substringBefore(';').trim().lowercase(Locale.ROOT)
    if (mime != "audio/pcm" || response.body.isEmpty() || response.body.size % 2 != 0)
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "DeepSeek 未返回完整的 PCM 音频")
    return PcmAudio(response.body, 24_000, 1)
}
