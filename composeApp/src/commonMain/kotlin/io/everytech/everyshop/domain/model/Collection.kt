package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Collection domain model.
 */
@Serializable
data class Collection(
    val id: String,
    val title: String,
    val description: String?,
    val image: ProductImage?,
    val handle: String
)
