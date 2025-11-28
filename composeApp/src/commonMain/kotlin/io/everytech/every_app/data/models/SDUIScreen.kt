package io.everytech.every_app.data.models

/**
 * Represents a screen definition in SDUI format.
 *
 * A screen contains all the information needed to render a complete view
 * within the EveryAppSandbox, including title, content components, and
 * optional FAB or bottom bar.
 *
 * @param id Unique identifier for the screen
 * @param title Display title shown in the app bar
 * @param content The root component to render as screen content
 *
 * Example:
 * ```
 * val productListScreen = SDUIScreen(
 *     id = "product_list",
 *     title = "Products",
 *     content = SDUIComponent.LazyColumn(
 *         id = "products",
 *         items = listOf(...)
 *     )
 * )
 * ```
 */
data class SDUIScreen(
    val id: String,
    val title: String,
    val content: SDUIComponent
)

/**
 * Sealed interface representing all SDUI component types.
 *
 * Each component maps to an EveryUI component and can be rendered
 * by the SDUI renderer. Components can be nested to create complex layouts.
 */
sealed interface SDUIComponent {
    val id: String
    
    /**
     * Text component for displaying text content.
     *
     * @param id Unique identifier
     * @param text The text content to display
     * @param style Text style (DISPLAY, HEADLINE, TITLE, BODY, LABEL)
     */
    data class Text(
        override val id: String,
        val text: String,
        val style: TextStyle = TextStyle.BODY
    ) : SDUIComponent
    
    /**
     * Button component for user interactions.
     *
     * @param id Unique identifier
     * @param text Button label
     * @param action Navigation action when clicked
     * @param style Button style (FILLED, OUTLINED, TEXT)
     */
    data class Button(
        override val id: String,
        val text: String,
        val action: SDUIAction? = null,
        val style: ButtonStyle = ButtonStyle.FILLED
    ) : SDUIComponent
    
    /**
     * Card component for grouping content.
     *
     * @param id Unique identifier
     * @param children Components inside the card
     * @param action Navigation action when card is clicked
     */
    data class Card(
        override val id: String,
        val children: List<SDUIComponent>,
        val action: SDUIAction? = null
    ) : SDUIComponent
    
    /**
     * Image component for displaying images.
     *
     * @param id Unique identifier
     * @param url Image URL or asset path
     * @param contentDescription Accessibility description
     * @param aspectRatio Optional aspect ratio (width/height)
     */
    data class Image(
        override val id: String,
        val url: String,
        val contentDescription: String? = null,
        val aspectRatio: Float? = null
    ) : SDUIComponent
    
    /**
     * Column layout for vertical arrangement.
     *
     * @param id Unique identifier
     * @param children Components arranged vertically
     * @param spacing Space between children in dp
     */
    data class Column(
        override val id: String,
        val children: List<SDUIComponent>,
        val spacing: Int = 8
    ) : SDUIComponent
    
    /**
     * Row layout for horizontal arrangement.
     *
     * @param id Unique identifier
     * @param children Components arranged horizontally
     * @param spacing Space between children in dp
     */
    data class Row(
        override val id: String,
        val children: List<SDUIComponent>,
        val spacing: Int = 8
    ) : SDUIComponent
    
    /**
     * Lazy column for scrollable lists.
     *
     * @param id Unique identifier
     * @param items Components to display in the list
     * @param spacing Space between items in dp
     */
    data class LazyColumn(
        override val id: String,
        val items: List<SDUIComponent>,
        val spacing: Int = 8
    ) : SDUIComponent
    
    /**
     * Spacer for adding empty space.
     *
     * @param id Unique identifier
     * @param height Height of the spacer in dp
     */
    data class Spacer(
        override val id: String,
        val height: Int = 16
    ) : SDUIComponent
}

/**
 * Text style options for SDUIComponent.Text.
 */
enum class TextStyle {
    DISPLAY, HEADLINE, TITLE, BODY, LABEL
}

/**
 * Button style options for SDUIComponent.Button.
 */
enum class ButtonStyle {
    FILLED, OUTLINED, TEXT
}

/**
 * Navigation action triggered by SDUI components.
 *
 * @param type The type of navigation action
 * @param destination Target screen ID (for PUSH, REPLACE)
 * @param data Optional data to pass to the destination
 */
data class SDUIAction(
    val type: ActionType,
    val destination: String? = null,
    val data: Map<String, String> = emptyMap()
)

/**
 * Types of navigation actions.
 */
enum class ActionType {
    /** Push a new screen onto the stack */
    PUSH,
    /** Pop the current screen */
    POP,
    /** Replace the current screen */
    REPLACE,
    /** Pop all screens to root */
    POP_TO_ROOT,
    /** Exit the mini-app */
    EXIT_APP
}
