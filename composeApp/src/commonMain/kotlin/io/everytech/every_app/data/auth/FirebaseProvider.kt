package io.everytech.every_app.data.auth

/**
 * Firebase Auth singleton provider
 */
object FirebaseProvider {
    val authManager: AuthManager by lazy {
        FirebaseAuthManager()
    }
}
