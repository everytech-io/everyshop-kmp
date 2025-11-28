package io.everytech.every_app.everyui.config

/**
 * Configuration for EveryButton component.
 *
 * Provides minimal configuration options with sensible defaults.
 * Most users should use [Default] and only customize when needed.
 *
 * @param enabled Whether the button is enabled and can be clicked
 * @param style The visual style of the button
 *
 * Example:
 * ```
 * EveryButton(
 *     text = "Submit",
 *     onClick = { },
 *     config = EveryButtonConfig(
 *         enabled = true,
 *         style = EveryButtonStyle.Filled
 *     )
 * )
 * ```
 *
 * @see EveryButtonStyle
 */
data class EveryButtonConfig(
    val enabled: Boolean = true,
    val style: EveryButtonStyle = EveryButtonStyle.Filled
) {
    companion object {
        /**
         * Default button configuration with filled style and enabled state.
         */
        val Default = EveryButtonConfig()
    }
}

/**
 * Visual styles for EveryButton component.
 *
 * - [Filled]: Solid background with high emphasis (default)
 * - [Outlined]: Outlined border with medium emphasis
 * - [Text]: No background or border with low emphasis
 */
enum class EveryButtonStyle {
    /** Solid background button with high emphasis */
    Filled,
    
    /** Outlined button with medium emphasis */
    Outlined,
    
    /** Text-only button with low emphasis */
    Text
}
