package io.everytech.every_app.data.repository

import io.everytech.every_app.data.models.UserProfile

/**
 * Repository for user profile operations
 */
interface UserRepository {
    suspend fun getUserProfile(uid: String): Result<UserProfile>
    suspend fun createUserProfile(profile: UserProfile): Result<Unit>
    suspend fun updateUserProfile(profile: UserProfile): Result<Unit>
    suspend fun deleteUserProfile(uid: String): Result<Unit>
    suspend fun uploadProfilePhoto(uid: String, imageData: ByteArray): Result<String>
    suspend fun addFavoriteApp(uid: String, appId: String): Result<Unit>
    suspend fun removeFavoriteApp(uid: String, appId: String): Result<Unit>
}
