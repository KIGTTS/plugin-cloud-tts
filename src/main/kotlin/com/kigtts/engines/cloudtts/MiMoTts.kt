package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PcmAudio
import com.kigtts.plugin.api.TtsRequest
import org.json.JSONArray
import org.json.JSONObject
import java.util.Base64

internal suspend fun mimoTts(transport: SpeechTransport, account: CloudTtsConfig, voice: CloudVoice, request: TtsRequest): PcmAudio {
    val message = JSONObject().put("role", "assistant").put("content", request.text)
    val body = JSONObject().put("model", "mimo-v2.5-tts").put("messages", JSONArray().put(message))
        .put("audio", JSONObject().put("format", "wav").put("voice", voice.remoteId))
        .put("stream", false)
    val call = SpeechHttpRequest(account.endpoint, body.toString().toByteArray(Charsets.UTF_8),
        headers = mapOf("api-key" to account.apiKey, "Accept" to "application/json"))
    val response = speechJson(transport.http(call), listOf(account.apiKey))
    val data = response.optJSONArray("choices")?.optJSONObject(0)?.optJSONObject("message")
        ?.optJSONObject("audio")?.opt("data") as? String
        ?: throw EngineException(EngineError.INFERENCE, "MiMo 未返回合成音频")
    val wav = try { Base64.getDecoder().decode(data) } catch (_: IllegalArgumentException) {
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "云端音频编码无效")
    }
    if (wav.size < 12 || String(wav, 0, 4, Charsets.US_ASCII) != "RIFF")
        throw EngineException(EngineError.UNSUPPORTED_FORMAT, "云端 WAV 音频格式不受支持")
    return SpeechPcm.output(wav)
}
