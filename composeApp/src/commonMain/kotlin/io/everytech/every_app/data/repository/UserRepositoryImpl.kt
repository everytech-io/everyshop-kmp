package io.everytech.every_app.data.repository

import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.storage.storage
import io.everytech.every_app.data.models.UserProfile

class UserRepositoryImpl : UserRepository {
    
    private val firestore = Firebase.firestore
    private val storage = Firebase.storage
    private val usersCollection = firestore.collection("users")
    
    override suspend fun getUserProfile(uid: String): Result<UserProfile> {
        return try {
            val doc = usersCollection.document(uid).get()
            val profile = doc.data<UserProfile>()
            Result.success(profile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun createUserProfile(profile: UserProfile): Result<Unit> {
        return try {
            usersCollection.document(profile.uid).set(profile)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun updateUserProfile(profile: UserProfile): Result<Unit> {
        return try {
            val updatedProfile = profile.copy(updatedAt = System.currentTimeMillis())
            usersCollection.document(profile.uid).set(updatedProfile)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun deleteUserProfile(uid: String): Result<Unit> {
        return try {
            usersCollection.document(uid).delete()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun uploadProfilePhoto(uid: String, imageData: ByteArray): Result<String> {
        return try {
            val ref = storage.reference.child("profile_photos/$uid.jpg")
            ref.putData(imageData)
            val downloadUrl = ref.getDownloadUrl()
            Result.success(downloadUrl)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun addFavoriteApp(uid: String, appId: String): Result<Unit> {
        return try {
            val profile = getUserProfile(uid).getOrThrow()
            val updatedFavorites = profile.favoriteApps + appId
            val updatedProfile = profile.copy(favoriteApps = updatedFavorites.distinct())
            updateUserProfile(updatedProfile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun removeFavoriteApp(uid: String, appId: String): Result<Unit> {
        return try {
            val profile = getUserProfile(uid).getOrThrow()
            val updatedFavorites = profile.favoriteApps - appId
            val updatedProfile = profile.copy(favoriteApps = updatedFavorites)
            updateUserProfile(updatedProfile)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
