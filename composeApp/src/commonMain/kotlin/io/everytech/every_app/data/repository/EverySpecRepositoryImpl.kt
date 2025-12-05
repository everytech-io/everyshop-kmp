package io.everytech.every_app.data.repository

import io.everytech.every_app.data.models.EverySpecComponent
import io.everytech.every_app.data.models.EverySpecScreen
import kotlinx.serialization.json.Json
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

/**
 * Implementation of EverySpecRepository that loads screen definitions from JSON files.
 */
class EverySpecRepositoryImpl : EverySpecRepository {
    
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        classDiscriminator = "__type"  // Change from default "type" to avoid conflict
        serializersModule = SerializersModule {
            polymorphic(EverySpecComponent::class) {
                subclass(EverySpecComponent.Text::class)
                subclass(EverySpecComponent.Button::class)
                subclass(EverySpecComponent.Card::class)
                subclass(EverySpecComponent.Image::class)
                subclass(EverySpecComponent.Column::class)
                subclass(EverySpecComponent.Row::class)
                subclass(EverySpecComponent.LazyColumn::class)
                subclass(EverySpecComponent.Spacer::class)
            }
        }
    }
    
    private val screenCache = mutableMapOf<String, EverySpecScreen>()
    
    override suspend fun getScreen(appId: String, screenId: String): Result<EverySpecScreen> {
        return try {
            val cacheKey = "${appId}_$screenId"
            
            if (screenCache.containsKey(cacheKey)) {
                return Result.success(screenCache[cacheKey]!!)
            }
            
            // Map app + screen to file name
            val fileName = getScreenFileName(appId, screenId)
            val jsonString = ResourceLoader.loadTextFile(fileName)
            val screen = json.decodeFromString<EverySpecScreen>(jsonString)
            
            screenCache[cacheKey] = screen
            Result.success(screen)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    private fun getScreenFileName(appId: String, screenId: String): String {
        // Map app + screen combinations to file names
        return when (appId) {
            "shopify_demo" -> when (screenId) {
                "product_list" -> "shopify_product_list.json"
                "product_detail" -> "shopify_product_detail.json"
                else -> throw IllegalArgumentException("Unknown screen: $screenId for app: $appId")
            }
            "todo_app" -> when (screenId) {
                "todo_list" -> "todo_list.json"
                "todo_add" -> "todo_add.json"
                else -> throw IllegalArgumentException("Unknown screen: $screenId for app: $appId")
            }
            "insta_clone" -> when (screenId) {
                "insta_feed" -> "insta_feed.json"
                "insta_detail" -> "insta_detail.json"
                "insta_profile" -> "insta_profile.json"
                "insta_upload" -> "insta_upload.json"
                else -> throw IllegalArgumentException("Unknown screen: $screenId for app: $appId")
            }
            else -> throw IllegalArgumentException("Unknown app: $appId")
        }
    }
}
