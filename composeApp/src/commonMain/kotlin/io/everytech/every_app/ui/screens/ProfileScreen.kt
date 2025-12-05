package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.everytech.every_app.everyui.components.EveryButton
import io.everytech.every_app.everyui.components.EveryCard
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryButtonConfig
import io.everytech.every_app.everyui.config.EveryButtonStyle
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.ui.viewmodel.AuthViewModel

@Composable
fun ProfileScreen(
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val isAuthenticated by authViewModel.isAuthenticated.collectAsStateWithLifecycle()
    val currentUser by authViewModel.currentUser.collectAsStateWithLifecycle()
    
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (isAuthenticated && currentUser != null) {
            AuthenticatedProfile(
                user = currentUser!!,
                onSignOut = { authViewModel.signOut() }
            )
        } else {
            UnauthenticatedProfile(
                authViewModel = authViewModel
            )
        }
    }
}

@Composable
private fun AuthenticatedProfile(
    user: dev.gitlive.firebase.auth.FirebaseUser,
    onSignOut: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Profile",
            modifier = Modifier.size(80.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        EveryText(
            text = "Welcome!",
            style = EveryTextStyle.DISPLAY
        )
        
        EveryCard {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    EveryText(
                        text = user.email ?: "No email",
                        style = EveryTextStyle.BODY
                    )
                }
                
                EveryText(
                    text = "User ID: ${user.id}",
                    style = EveryTextStyle.LABEL
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        EveryButton(
            text = "Sign Out",
            onClick = onSignOut,
            config = EveryButtonConfig(style = EveryButtonStyle.OUTLINED)
        )
    }
}

@Composable
private fun UnauthenticatedProfile(
    authViewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    var showSignIn by remember { mutableStateOf(true) }
    
    if (showSignIn) {
        SignInScreen(
            authViewModel = authViewModel,
            onSwitchToSignUp = { showSignIn = false },
            modifier = modifier
        )
    } else {
        SignUpScreen(
            authViewModel = authViewModel,
            onSwitchToSignIn = { showSignIn = true },
            modifier = modifier
        )
    }
}
