package io.everytech.every_app.data.auth

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.auth.FirebaseUser
import dev.gitlive.firebase.auth.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FirebaseAuthManager : AuthManager {
    
    private val auth = Firebase.auth
    
    private val _currentUser = MutableStateFlow<FirebaseUser?>(null)
    override val currentUser: StateFlow<FirebaseUser?> = _currentUser.asStateFlow()
    
    private val _isAuthenticated = MutableStateFlow(false)
    override val isAuthenticated: StateFlow<Boolean> = _isAuthenticated.asStateFlow()
    
    init {
        // Initialize with current session
        _currentUser.value = auth.currentUser
        _isAuthenticated.value = auth.currentUser != null
    }
    
    override suspend fun signUp(email: String, password: String): Result<FirebaseUser> {
        return try {
            val result = auth.createUserWithEmailAndPassword(email, password)
            val user = result.user
            if (user != null) {
                _currentUser.value = user
                _isAuthenticated.value = true
                Result.success(user)
            } else {
                Result.failure(Exception("Sign up succeeded but user is null"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun signIn(email: String, password: String): Result<FirebaseUser> {
        return try {
            val result = auth.signInWithEmailAndPassword(email, password)
            val user = result.user
            if (user != null) {
                _currentUser.value = user
                _isAuthenticated.value = true
                Result.success(user)
            } else {
                Result.failure(Exception("Sign in succeeded but user is null"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun signInWithGoogle(): Result<FirebaseUser> {
        return try {
            // Platform-specific implementation needed
            // Will be implemented in androidMain/iosMain
            Result.failure(Exception("Google Sign-In not implemented yet"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun signOut(): Result<Unit> {
        return try {
            auth.signOut()
            _currentUser.value = null
            _isAuthenticated.value = false
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun resetPassword(email: String): Result<Unit> {
        return try {
            auth.sendPasswordResetEmail(email)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deleteAccount(): Result<Unit> {
        return try {
            auth.currentUser?.delete()
            _currentUser.value = null
            _isAuthenticated.value = false
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
