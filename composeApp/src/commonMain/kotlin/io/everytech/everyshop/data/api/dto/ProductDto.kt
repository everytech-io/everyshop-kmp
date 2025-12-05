package io.everytech.everyshop.data.api.dto

import kotlinx.serialization.Serializable

@Serializable
data class ProductsResponse(
    val data: ProductsData
)

@Serializable
data class ProductsData(
    val collection: CollectionWithProducts
)

@Serializable
data class AllProductsResponse(
    val data: AllProductsData
)

@Serializable
data class AllProductsData(
    val products: ProductConnection
)

@Serializable
data class CollectionWithProducts(
    val products: ProductConnection
)

@Serializable
data class ProductConnection(
    val edges: List<ProductEdge>
)

@Serializable
data class ProductEdge(
    val node: ProductNode
)

@Serializable
data class ProductNode(
    val id: String,
    val title: String,
    val description: String? = null,
    val handle: String? = null,
    val vendor: String? = null,
    val productType: String? = null,
    val availableForSale: Boolean,
    val tags: List<String> = emptyList(),
    val priceRange: PriceRangeNode? = null,
    val images: ImageConnection,
    val variants: VariantConnection
)

@Serializable
data class PriceRangeNode(
    val minVariantPrice: MoneyNode,
    val maxVariantPrice: MoneyNode
)

@Serializable
data class ImageConnection(
    val edges: List<ImageEdge>
)

@Serializable
data class ImageEdge(
    val node: ImageNode
)

@Serializable
data class VariantConnection(
    val edges: List<VariantEdge>
)

@Serializable
data class VariantEdge(
    val node: VariantNode
)

@Serializable
data class VariantNode(
    val id: String,
    val title: String,
    val availableForSale: Boolean,
    val price: MoneyNode,
    val selectedOptions: List<SelectedOptionNode> = emptyList(),
    val image: ImageNode? = null
)

@Serializable
data class MoneyNode(
    val amount: String,
    val currencyCode: String
)

@Serializable
data class SelectedOptionNode(
    val name: String,
    val value: String
)
