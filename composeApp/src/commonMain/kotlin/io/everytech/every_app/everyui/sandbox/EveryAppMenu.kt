package io.everytech.every_app.everyui.sandbox

import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

/**
 * Host-controlled menu for mini-apps.
 *
 * This menu is always visible in the app bar and cannot be hidden by mini-apps.
 * It provides essential actions like closing the mini-app, reloading, and viewing info.
 *
 * @param onClose Callback when user wants to close the mini-app
 * @param onReload Callback when user wants to reload the mini-app
 * @param onAbout Callback when user wants to see mini-app info
 * @param modifier Optional modifier
 *
 * Example:
 * ```
 * EveryAppMenuButton(
 *     onClose = { navController.navigate("home") },
 *     onReload = { /* reload mini-app */ },
 *     onAbout = { /* show about dialog */ }
 * )
 * ```
 */
@Composable
fun EveryAppMenuButton(
    onClose: () -> Unit,
    onReload: () -> Unit,
    onAbout: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }
    
    Box(modifier = modifier) {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = "More options"
            )
        }
        
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text("Close") },
                onClick = {
                    expanded = false
                    onClose()
                },
                leadingIcon = {
                    Icon(Icons.Default.Close, contentDescription = null)
                }
            )
            
            DropdownMenuItem(
                text = { Text("Reload") },
                onClick = {
                    expanded = false
                    onReload()
                },
                leadingIcon = {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                }
            )
            
            DropdownMenuItem(
                text = { Text("About") },
                onClick = {
                    expanded = false
                    onAbout()
                },
                leadingIcon = {
                    Icon(Icons.Default.Info, contentDescription = null)
                }
            )
        }
    }
}
