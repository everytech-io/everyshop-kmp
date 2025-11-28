package io.everytech.every_app.data.repository

import io.everytech.every_app.data.models.App

/**
 * Repository for accessing mini-app data.
 *
 * Provides access to the list of available mini-apps in the platform.
 */
interface AppRepository {
    /**
     * Get all available mini-apps.
     *
     * @return List of apps
     */
    suspend fun getApps(): Result<List<App>>
    
    /**
     * Get a specific mini-app by ID.
     *
     * @param id The app ID
     * @return The app if found, null otherwise
     */
    suspend fun getAppById(id: String): Result<App?>
}
