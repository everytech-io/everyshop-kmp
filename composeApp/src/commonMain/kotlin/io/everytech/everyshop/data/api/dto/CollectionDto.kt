package io.everytech.everyshop.data.api.dto

import kotlinx.serialization.Serializable

@Serializable
data class CollectionsResponse(
    val data: CollectionsData
)

@Serializable
data class CollectionsData(
    val collections: CollectionConnection
)

@Serializable
data class CollectionConnection(
    val edges: List<CollectionEdge>
)

@Serializable
data class CollectionEdge(
    val node: CollectionNode
)

@Serializable
data class CollectionNode(
    val id: String,
    val title: String,
    val description: String? = null,
    val handle: String,
    val image: ImageNode? = null
)

@Serializable
data class ImageNode(
    val url: String,
    val altText: String? = null
)
