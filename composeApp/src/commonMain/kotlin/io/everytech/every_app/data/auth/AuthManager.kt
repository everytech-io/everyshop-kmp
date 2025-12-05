package io.everytech.every_app.data.auth

import dev.gitlive.firebase.auth.FirebaseUser
import kotlinx.coroutines.flow.StateFlow

/**
 * Manages authentication state and operations
 */
interface AuthManager {
    val currentUser: StateFlow<FirebaseUser?>
    val isAuthenticated: StateFlow<Boolean>
    
    suspend fun signUp(email: String, password: String): Result<FirebaseUser>
    suspend fun signIn(email: String, password: String): Result<FirebaseUser>
    suspend fun signInWithGoogle(): Result<FirebaseUser>
    suspend fun signOut(): Result<Unit>
    suspend fun resetPassword(email: String): Result<Unit>
    suspend fun deleteAccount(): Result<Unit>
}
