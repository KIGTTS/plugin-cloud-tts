package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PcmAudio
import com.kigtts.plugin.api.TtsRequest
import org.json.JSONArray
import org.json.JSONObject
import java.util.Base64

internal suspend fun mimoTts(transport: SpeechTransport, account: CloudTtsConfig, voice: CloudVoice,
    request: TtsRequest, referenceAudio: String?): PcmAudio {
    val messages = JSONArray()
    if (voice.instruction.isNotBlank() || voice.kind == CloudVoiceKind.DESIGN)
        messages.put(JSONObject().put("role", "user").put("content", voice.instruction))
    messages.put(JSONObject().put("role", "assistant").put("content", request.text))
    val audio = JSONObject().put("format", "wav")
    val model = when (voice.kind) {
        CloudVoiceKind.PRESET -> {
            audio.put("voice", voice.remoteId)
            "mimo-v2.5-tts"
        }
        CloudVoiceKind.DESIGN -> {
            if (voice.instruction.isBlank()) throw EngineException(EngineError.NOT_CONFIGURED, "请填写音色描述")
            "mimo-v2.5-tts-voicedesign"
        }
        CloudVoiceKind.CLONE -> {
            if (referenceAudio.isNullOrBlank()) throw EngineException(EngineError.NOT_CONFIGURED, "请选择参考音频")
            audio.put("voice", referenceAudio)
            "mimo-v2.5-tts-voiceclone"
        }
    }
    val body = JSONObject().put("model", model).put("messages", messages)
        .put("audio", audio)
        .put("stream", false)
    val call = SpeechHttpRequest(account.endpoint, body.toString().toByteArray(Charsets.UTF_8),
        headers = mapOf("api-key" to account.apiKey, "Accept" to "application/json"))
    val reply = transport.http(call)
    if (reply.status == 401 || reply.status == 403)
        throw EngineException(EngineError.NOT_CONFIGURED, "请检查 MiMo API Key 和语音模型权限")
    if (voice.kind == CloudVoiceKind.CLONE && reply.status !in 200..299)
        throw EngineException(EngineError.INFERENCE, "MiMo 音色克隆请求失败（HTTP ${reply.status}）")
    val response = speechJson(reply, listOf(account.apiKey))
    val choice = response.optJSONArray("choices")?.optJSONObject(0)
    val reason = choice?.optString("finish_reason").orEmpty()
    if (reason.isNotBlank() && reason != "stop")
        throw EngineException(EngineError.INFERENCE, "MiMo 未完成本段合成")
    val data = choice?.optJSONObject("message")?.optJSONObject("audio")?.opt("data") as? String
        ?: throw EngineException(EngineError.INFERENCE, "MiMo 未返回合成音频")
    val wav = try { Base64.getDecoder().decode(data) } catch (_: IllegalArgumentException) {
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "云端音频编码无效")
    }
    if (wav.size < 12 || String(wav, 0, 4, Charsets.US_ASCII) != "RIFF")
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "云端 WAV 音频格式不受支持")
    return SpeechPcm.output(wav)
}
