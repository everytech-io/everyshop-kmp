package io.everytech.every_app.everyui.config

import androidx.compose.ui.graphics.Color

/**
 * Configuration for EveryText component.
 *
 * Provides minimal configuration options with sensible defaults.
 * Most users should use [Default] and only customize when needed.
 *
 * @param style The typography style preset
 * @param color Optional text color override. When null, uses theme's onSurface color
 *
 * Example:
 * ```
 * EveryText(
 *     text = "Hello World",
 *     config = EveryTextConfig(
 *         style = EveryTextStyle.Headline,
 *         color = Color.Blue
 *     )
 * )
 * ```
 *
 * @see EveryTextStyle
 */
data class EveryTextConfig(
    val style: EveryTextStyle = EveryTextStyle.Body,
    val color: Color? = null
) {
    companion object {
        /**
         * Default text configuration with body style and theme color.
         */
        val Default = EveryTextConfig()
    }
}

/**
 * Typography style presets for EveryText component.
 *
 * Based on Material 3 typography scale with simplified naming.
 *
 * - [Display]: Largest text for hero content
 * - [Headline]: Large text for section headers
 * - [Title]: Medium text for card titles
 * - [Body]: Standard text for content (default)
 * - [Label]: Small text for labels and captions
 */
enum class EveryTextStyle {
    /** Largest text for hero content and major headings */
    Display,
    
    /** Large text for section headers */
    Headline,
    
    /** Medium text for card titles and subsections */
    Title,
    
    /** Standard text for body content */
    Body,
    
    /** Small text for labels, captions, and metadata */
    Label
}
