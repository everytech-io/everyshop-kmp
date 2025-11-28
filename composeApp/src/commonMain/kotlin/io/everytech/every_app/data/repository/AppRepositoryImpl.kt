package io.everytech.every_app.data.repository

import io.everytech.every_app.data.models.App
import io.everytech.every_app.data.models.AppsResponse
import kotlinx.serialization.json.Json

/**
 * Implementation of AppRepository that loads data from JSON files.
 */
class AppRepositoryImpl : AppRepository {
    
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }
    
    private var cachedApps: List<App>? = null
    
    override suspend fun getApps(): Result<List<App>> {
        return try {
            if (cachedApps != null) {
                return Result.success(cachedApps!!)
            }
            
            val jsonString = ResourceLoader.loadTextFile("apps.json")
            val response = json.decodeFromString<AppsResponse>(jsonString)
            cachedApps = response.apps
            Result.success(response.apps)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun getAppById(id: String): Result<App?> {
        return try {
            val apps = getApps().getOrThrow()
            val app = apps.find { it.id == id }
            Result.success(app)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
