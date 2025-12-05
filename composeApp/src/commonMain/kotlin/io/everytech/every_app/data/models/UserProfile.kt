package io.everytech.every_app.data.models

import kotlinx.serialization.Serializable

@Serializable
data class UserProfile(
    val uid: String,
    val email: String,
    val displayName: String? = null,
    val photoUrl: String? = null,
    val bio: String? = null,
    val subscriptionTier: SubscriptionTier = SubscriptionTier.FREE,
    val subscriptionExpiresAt: Long? = null,
    val createdAt: Long,
    val updatedAt: Long,
    val favoriteApps: List<String> = emptyList(),
    val usageStats: UsageStats = UsageStats()
)

@Serializable
enum class SubscriptionTier {
    FREE,
    PREMIUM,
    LIFETIME
}

@Serializable
data class UsageStats(
    val totalAppsUsed: Int = 0,
    val totalSessions: Int = 0,
    val lastActiveAt: Long? = null
)
