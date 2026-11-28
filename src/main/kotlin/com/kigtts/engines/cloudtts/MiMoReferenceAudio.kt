package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.EngineError
import com.kigtts.plugin.api.EngineException
import com.kigtts.plugin.api.PluginStorage
import java.io.File
import java.io.IOException
import java.util.Base64
import java.util.UUID

internal class MiMoReferenceAudio(private val storage: PluginStorage) {
    fun inbox(draftId: String) = "imports/mimo-reference/$draftId"

    fun stage(draftId: String, path: String): String {
        val folder = inbox(draftId)
        if (path.substringBeforeLast('/') != folder)
            throw CloudSettingIssue("mimo.reference_missing", "请选择 WAV 或 MP3 参考音频")
        val source = storage.file(path)
        try {
            if (!source.isFile || source.length() !in 1L..MAX_SAMPLE_BYTES.toLong()) invalid()
            val bytes = source.readBytes()
            val format = format(bytes) ?: invalid()
            val reference = "mimo-references/${UUID.randomUUID()}.${format.extension}"
            val dest = storage.file(reference)
            try {
                dest.parentFile?.mkdirs()
                dest.writeBytes(bytes)
            } catch (error: IOException) {
                dest.delete()
                throw error
            }
            return reference
        } catch (_: IOException) {
            invalid()
        } finally {
            source.delete()
            source.parentFile?.delete()
        }
    }

    fun available(path: String?): Boolean = file(path)?.isFile == true
    fun remove(path: String?) { file(path)?.delete() }

    fun dataUrl(path: String?): String {
        val source = file(path)
        if (source == null || !source.isFile || source.length() !in 1L..MAX_SAMPLE_BYTES.toLong())
            throw EngineException(EngineError.NOT_CONFIGURED, "请选择 WAV 或 MP3 参考音频")
        val bytes = try { source.readBytes() } catch (_: IOException) {
            throw EngineException(EngineError.NOT_CONFIGURED, "无法读取参考音频")
        }
        val format = format(bytes)
            ?: throw EngineException(EngineError.UNSUPPORTED_FORMAT, "参考音频必须为 WAV 或 MP3")
        return "data:${format.mime};base64,${Base64.getEncoder().encodeToString(bytes)}"
    }

    private fun file(path: String?): File? = path?.takeIf { it.matches(PATH) }?.let(storage::file)

    private fun invalid(): Nothing =
        throw CloudSettingIssue("mimo.reference_invalid", "请选择不超过 7 MiB 的 WAV 或 MP3 参考音频")

    private enum class Format(val extension: String, val mime: String) {
        WAV("wav", "audio/wav"), MP3("mp3", "audio/mpeg")
    }

    private fun format(bytes: ByteArray): Format? {
        if (bytes.size !in 12..MAX_SAMPLE_BYTES) return null
        if (String(bytes, 0, 4, Charsets.US_ASCII) == "RIFF" &&
            String(bytes, 8, 4, Charsets.US_ASCII) == "WAVE" && bytes.size > 44) return Format.WAV
        if (String(bytes, 0, 3, Charsets.US_ASCII) == "ID3" ||
            (bytes[0].toInt() and 255 == 255 && bytes[1].toInt() and 224 == 224 && bytes[1].toInt() and 6 == 2))
            return Format.MP3
        return null
    }

    private companion object {
        private const val MAX_SAMPLE_BYTES = 7 * 1024 * 1024
        private val PATH = Regex("mimo-references/[0-9a-f-]{36}\\.(wav|mp3)")
    }
}
