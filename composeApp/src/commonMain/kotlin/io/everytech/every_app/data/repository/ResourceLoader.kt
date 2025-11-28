package io.everytech.every_app.data.repository

import everyapp.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.ExperimentalResourceApi

/**
 * Utility for loading resource files from composeResources.
 */
object ResourceLoader {
    /**
     * Load a text file from composeResources/files/.
     *
     * @param fileName The file name (e.g., "apps.json")
     * @return The file content as a string
     */
    @OptIn(ExperimentalResourceApi::class)
    suspend fun loadTextFile(fileName: String): String {
        return Res.readBytes("files/$fileName").decodeToString()
    }
}
