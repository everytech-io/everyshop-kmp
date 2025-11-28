package io.everytech.every_app.everyui.config

/**
 * Configuration for EveryCard component.
 *
 * Provides minimal configuration options with sensible defaults.
 * Most users should use [Default] and only customize when needed.
 *
 * @param elevation The card elevation level affecting shadow depth
 *
 * Example:
 * ```
 * EveryCard(
 *     config = EveryCardConfig(
 *         elevation = EveryCardElevation.Medium
 *     )
 * ) {
 *     EveryText("Card content")
 * }
 * ```
 *
 * @see EveryCardElevation
 */
data class EveryCardConfig(
    val elevation: EveryCardElevation = EveryCardElevation.Medium
) {
    companion object {
        /**
         * Default card configuration with medium elevation.
         */
        val Default = EveryCardConfig()
    }
}

/**
 * Elevation levels for EveryCard component.
 *
 * Controls the shadow depth and visual hierarchy of cards.
 *
 * - [None]: No elevation, flat appearance
 * - [Low]: Subtle elevation for slight depth
 * - [Medium]: Standard elevation for most cards (default)
 * - [High]: Prominent elevation for important content
 */
enum class EveryCardElevation {
    /** No elevation, flat appearance */
    None,
    
    /** Subtle elevation for slight depth */
    Low,
    
    /** Standard elevation for most cards */
    Medium,
    
    /** Prominent elevation for important content */
    High
}
