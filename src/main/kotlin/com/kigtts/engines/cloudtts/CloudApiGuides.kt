package com.kigtts.engines.cloudtts

import com.kigtts.plugin.api.*
import java.io.File
import java.util.Locale

internal class CloudApiGuides(environment: PluginEnvironment) {
    private val root = File(environment.assets, "api-guides")
    private val guides = CloudTtsProvider.entries.associateWith { provider ->
        listOf("zh-CN", "zh-TW", "en", "ja", "ko").mapNotNull { locale ->
            val file = File(root, "${provider.key}.$locale.md")
            file.takeIf { it.isFile && it.length() in 1..32_000 }?.readText(Charsets.UTF_8)?.let { locale to it }
        }.toMap()
    }
    private val diagram = File(root, "steps.svg").takeIf { it.isFile }?.let { source ->
        val path = "api-guides/steps.svg"
        val copy = environment.storage.file(path)
        copy.parentFile?.mkdirs()
        source.copyTo(copy, overwrite = true)
        PluginResource(path)
    }

    fun page(pageId: String, locale: String, copy: SpeechCopy): PluginPage? {
        val title = copy("guide.title", "API 接入指南")
        if (pageId == "guides") {
            val entries = CloudTtsProvider.entries.map { provider ->
                ManagementItem(provider.key, provider.displayName(copy), icon = PluginIcon.SPEAKER,
                    primaryAction = "guide/${provider.key}", symbol = "menu_book")
            }
            return PluginPage(pageId, title, emptyList(), management = ManagementList("api-guides", entries))
        }
        if (!pageId.startsWith("guide/")) return null
        val provider = CloudTtsProvider.entries.firstOrNull { it.key == pageId.substringAfter('/') } ?: return null
        val variants = guides.getValue(provider)
        val language = Locale.forLanguageTag(locale.replace('_', '-'))
        val guideLocale = if (language.language == "zh") {
            if (language.script == "Hant" || language.country in setOf("TW", "HK", "MO")) "zh-TW" else "zh-CN"
        } else {
            language.language
        }
        val markdown = variants[guideLocale] ?: variants["zh-CN"]
        val block = if (markdown == null) PageBlock.Text(copy("guide.missing", "暂无接入说明"))
            else PageBlock.Markdown(markdown, diagram?.let { mapOf("setup-flow" to it) }.orEmpty())
        return PluginPage(pageId, provider.displayName(copy), listOf(block))
    }
}

internal fun cloudApiGuideAction(copy: SpeechCopy, provider: CloudTtsProvider? = null) =
    PageBlock.Actions(listOf(PageAction(provider?.let { "guide/${it.key}" } ?: "guides",
        copy("guide.title", "API 接入指南"), PluginIcon.INFO, symbol = "menu_book")))
