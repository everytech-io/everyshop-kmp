package io.everytech.every_app.everyui.sandbox

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

/**
 * Navigation controller for mini-apps within EveryAppSandbox.
 *
 * Manages the navigation stack for a mini-app, providing push/pop operations
 * and smart back handling. When at the root screen, back navigation triggers
 * exit to the host app.
 *
 * @see EveryAppSandbox
 * @see EveryNavAction
 */
interface EveryNavController {
    /**
     * The current screen ID at the top of the navigation stack.
     */
    val currentScreen: String
    
    /**
     * Whether the navigation stack has screens to pop (not at root).
     */
    val canPop: Boolean
    
    /**
     * The complete navigation stack (read-only).
     */
    val backStack: List<EveryNavEntry>
    
    /**
     * Navigate to a new screen, pushing it onto the stack.
     *
     * @param screen The screen ID to navigate to
     * @param data Optional data to pass to the screen
     */
    fun push(screen: String, data: Map<String, Any> = emptyMap())
    
    /**
     * Pop the current screen from the stack.
     *
     * @return true if popped successfully, false if at root (triggers exit)
     */
    fun pop(): Boolean
    
    /**
     * Replace the current screen with a new one.
     *
     * @param screen The screen ID to replace with
     * @param data Optional data to pass to the screen
     */
    fun replace(screen: String, data: Map<String, Any> = emptyMap())
    
    /**
     * Pop all screens and return to the root screen.
     */
    fun popToRoot()
}

/**
 * Entry in the navigation stack.
 *
 * @param screenId The screen identifier
 * @param data Data passed to this screen
 */
data class EveryNavEntry(
    val screenId: String,
    val data: Map<String, Any> = emptyMap()
)

/**
 * Navigation actions that can be triggered from SDUI components.
 */
sealed class EveryNavAction {
    /**
     * Push a new screen onto the navigation stack.
     */
    data class Push(
        val destination: String,
        val data: Map<String, Any> = emptyMap()
    ) : EveryNavAction()
    
    /**
     * Pop the current screen (go back).
     */
    data object Pop : EveryNavAction()
    
    /**
     * Replace the current screen.
     */
    data class Replace(
        val destination: String,
        val data: Map<String, Any> = emptyMap()
    ) : EveryNavAction()
    
    /**
     * Pop all screens to root.
     */
    data object PopToRoot : EveryNavAction()
    
    /**
     * Exit the mini-app and return to host.
     */
    data object ExitApp : EveryNavAction()
}

/**
 * Default implementation of EveryNavController.
 */
internal class EveryNavControllerImpl(
    startScreen: String,
    private val onExitApp: () -> Unit
) : EveryNavController {
    
    private val _backStack: SnapshotStateList<EveryNavEntry> = mutableStateListOf(
        EveryNavEntry(startScreen)
    )
    
    override val currentScreen: String
        get() = _backStack.lastOrNull()?.screenId ?: ""
    
    override val canPop: Boolean
        get() = _backStack.size > 1
    
    override val backStack: List<EveryNavEntry>
        get() = _backStack.toList()
    
    override fun push(screen: String, data: Map<String, Any>) {
        _backStack.add(EveryNavEntry(screen, data))
    }
    
    override fun pop(): Boolean {
        return if (canPop) {
            _backStack.removeLastOrNull()
            true
        } else {
            onExitApp()
            false
        }
    }
    
    override fun replace(screen: String, data: Map<String, Any>) {
        if (_backStack.isNotEmpty()) {
            _backStack.removeLastOrNull()
        }
        _backStack.add(EveryNavEntry(screen, data))
    }
    
    override fun popToRoot() {
        while (_backStack.size > 1) {
            _backStack.removeLastOrNull()
        }
    }
}

/**
 * Remember an EveryNavController for use in composition.
 *
 * @param startScreen The initial screen to display
 * @param onExitApp Callback when user exits the mini-app
 */
@Composable
fun rememberEveryNavController(
    startScreen: String,
    onExitApp: () -> Unit
): EveryNavController {
    return remember(startScreen) {
        EveryNavControllerImpl(startScreen, onExitApp)
    }
}
