package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import io.everytech.every_app.everyui.components.EveryButton
import io.everytech.every_app.everyui.components.EveryText
import io.everytech.every_app.everyui.config.EveryButtonConfig
import io.everytech.every_app.everyui.config.EveryButtonStyle
import io.everytech.every_app.everyui.config.EveryTextStyle
import io.everytech.every_app.ui.viewmodel.AuthUiState
import io.everytech.every_app.ui.viewmodel.AuthViewModel

@Composable
fun SignInScreen(
    authViewModel: AuthViewModel,
    onSwitchToSignUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Icon(
            imageVector = Icons.Default.Lock,
            contentDescription = "Sign In",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        EveryText(
            text = "Sign In",
            style = EveryTextStyle.DISPLAY
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            enabled = uiState !is AuthUiState.Loading
        )
        
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            enabled = uiState !is AuthUiState.Loading
        )
        
        if (uiState is AuthUiState.Error) {
            Text(
                text = (uiState as AuthUiState.Error).message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        EveryButton(
            text = if (uiState is AuthUiState.Loading) "Signing in..." else "Sign In",
            onClick = { authViewModel.signIn(email, password) },
            config = EveryButtonConfig(
                style = EveryButtonStyle.FILLED,
                enabled = email.isNotBlank() && password.isNotBlank() && uiState !is AuthUiState.Loading
            ),
            modifier = Modifier.fillMaxWidth()
        )
        
        TextButton(onClick = onSwitchToSignUp) {
            Text("Don't have an account? Sign Up")
        }
    }
}
