package io.everytech.every_app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PersonAdd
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
fun SignUpScreen(
    authViewModel: AuthViewModel,
    onSwitchToSignIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    
    val passwordsMatch = password == confirmPassword
    val canSignUp = email.isNotBlank() && 
                    password.isNotBlank() && 
                    confirmPassword.isNotBlank() && 
                    passwordsMatch &&
                    password.length >= 6 &&
                    uiState !is AuthUiState.Loading
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Icon(
            imageVector = Icons.Default.PersonAdd,
            contentDescription = "Sign Up",
            modifier = Modifier.size(64.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        EveryText(
            text = "Create Account",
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
            enabled = uiState !is AuthUiState.Loading,
            supportingText = {
                if (password.isNotBlank() && password.length < 6) {
                    Text("Password must be at least 6 characters")
                }
            },
            isError = password.isNotBlank() && password.length < 6
        )
        
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            label = { Text("Confirm Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            enabled = uiState !is AuthUiState.Loading,
            supportingText = {
                if (confirmPassword.isNotBlank() && !passwordsMatch) {
                    Text("Passwords don't match")
                }
            },
            isError = confirmPassword.isNotBlank() && !passwordsMatch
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
            text = if (uiState is AuthUiState.Loading) "Creating account..." else "Sign Up",
            onClick = { authViewModel.signUp(email, password) },
            config = EveryButtonConfig(
                style = EveryButtonStyle.FILLED,
                enabled = canSignUp
            ),
            modifier = Modifier.fillMaxWidth()
        )
        
        TextButton(onClick = onSwitchToSignIn) {
            Text("Already have an account? Sign In")
        }
    }
}
