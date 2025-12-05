package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Product domain model.
 */
@Serializable
data class Product(
    val id: String,
    val title: String,
    val description: String,
    val vendor: String?,
    val images: List<ProductImage>,
    val variants: List<ProductVariant>,
    val availableForSale: Boolean,
    val tags: List<String> = emptyList()
) {
    val primaryImage: ProductImage?
        get() = images.firstOrNull()
    
    val priceRange: String
        get() {
            if (variants.isEmpty()) return ""
            val prices = variants.map { it.price.toDouble() }
            val min = prices.minOrNull() ?: 0.0
            val max = prices.maxOrNull() ?: 0.0
            return if (min == max) {
                "${variants.first().price.currencyCode} $min"
            } else {
                "${variants.first().price.currencyCode} $min - $max"
            }
        }
}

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
