package io.everytech.every_app.data.repository

import io.everytech.every_app.data.models.EverySpecScreen

/**
 * Repository for accessing EverySpec screen definitions.
 *
 * Provides access to screen definitions for mini-apps, loading them
 * from JSON files or remote APIs.
 */
interface EverySpecRepository {
    /**
     * Get a screen definition by app ID and screen ID.
     *
     * @param appId The mini-app ID
     * @param screenId The screen ID within the app
     * @return The screen definition if found
     */
    suspend fun getScreen(appId: String, screenId: String): Result<EverySpecScreen>
}
