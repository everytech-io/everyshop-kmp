package io.everytech.every_app.data.models

import kotlinx.serialization.Serializable

/**
 * Represents a screen definition in EverySpec format.
 *
 * A screen contains all the information needed to render a complete view
 * within the EveryAppSandbox, including title, content components, and
 * optional FAB or bottom bar.
 *
 * @param id Unique identifier for the screen
 * @param title Display title shown in the app bar
 * @param content The root component to render as screen content
 */
@Serializable
data class EverySpecScreen(
    val id: String,
    val title: String,
    val content: EverySpecComponent,
    val fab: EverySpecFab? = null
)

/**
 * Floating Action Button configuration for a screen.
 *
 * @param icon Icon name (e.g., "add", "edit", "delete")
 * @param action Action to perform when FAB is clicked
 */
@Serializable
data class EverySpecFab(
    val icon: String,
    val action: EverySpecAction
)

/**
 * Sealed interface representing all EverySpec component types.
 *
 * Each component maps to an EveryUI component and can be rendered
 * by the EverySpec renderer. Components can be nested to create complex layouts.
 *
 * Note: We don't use a "type" property to avoid conflicts with kotlinx.serialization's
 * polymorphic discriminator. The sealed class hierarchy provides type information.
 */
@Serializable
sealed interface EverySpecComponent {
    val id: String
    
    /**
     * Text component for displaying text content.
     */
    @Serializable
    data class Text(
        override val id: String,
        val text: String,
        val textStyle: String = "BODY"
    ) : EverySpecComponent
    
    /**
     * Button component for user interactions.
     */
    @Serializable
    data class Button(
        override val id: String,
        val text: String,
        val action: EverySpecAction? = null,
        val buttonStyle: String = "FILLED"
    ) : EverySpecComponent
    
    /**
     * Card component for grouping content.
     */
    @Serializable
    data class Card(
        override val id: String,
        val children: List<EverySpecComponent>,
        val action: EverySpecAction? = null
    ) : EverySpecComponent
    
    /**
     * Image component for displaying images.
     */
    @Serializable
    data class Image(
        override val id: String,
        val url: String,
        val contentDescription: String? = null,
        val aspectRatio: Float? = null
    ) : EverySpecComponent
    
    /**
     * Column layout for vertical arrangement.
     */
    @Serializable
    data class Column(
        override val id: String,
        val children: List<EverySpecComponent>,
        val spacing: Int = 8
    ) : EverySpecComponent
    
    /**
     * Row layout for horizontal arrangement.
     */
    @Serializable
    data class Row(
        override val id: String,
        val children: List<EverySpecComponent>,
        val spacing: Int = 8
    ) : EverySpecComponent
    
    /**
     * Lazy column for scrollable lists.
     */
    @Serializable
    data class LazyColumn(
        override val id: String,
        val items: List<EverySpecComponent>,
        val spacing: Int = 8
    ) : EverySpecComponent
    
    /**
     * Spacer for adding empty space.
     */
    @Serializable
    data class Spacer(
        override val id: String,
        val height: Int = 16
    ) : EverySpecComponent
}

/**
 * Navigation action triggered by EverySpec components.
 *
 * @param actionType The type of navigation action (PUSH, POP, REPLACE, POP_TO_ROOT, EXIT_APP)
 * @param destination Target screen ID (for PUSH, REPLACE)
 * @param data Optional data to pass to the destination
 */
@Serializable
data class EverySpecAction(
    val actionType: String,
    val destination: String? = null,
    val data: Map<String, String> = emptyMap()
)
