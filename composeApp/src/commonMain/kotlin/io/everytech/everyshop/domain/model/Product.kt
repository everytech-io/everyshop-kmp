package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Product domain model.
 */
@Serializable
data class Product(
    val id: String,
    val title: String,
    val description: String?,
    val handle: String,
    val vendor: String?,
    val productType: String?,
    val images: List<ProductImage>,
    val variants: List<ProductVariant>,
    val priceRange: PriceRange,
    val availableForSale: Boolean,
    val tags: List<String> = emptyList()
) {
    val primaryImage: ProductImage?
        get() = images.firstOrNull()
}

@Serializable
data class PriceRange(
    val minVariantPrice: Money,
    val maxVariantPrice: Money
)

@Serializable
data class ProductImage(
    val id: String,
    val url: String,
    val altText: String?
)

@Serializable
data class ProductVariant(
    val id: String,
    val title: String,
    val price: Money,
    val availableForSale: Boolean,
    val selectedOptions: List<SelectedOption> = emptyList(),
    val image: ProductImage? = null
)

@Serializable
data class SelectedOption(
    val name: String,
    val value: String
)
