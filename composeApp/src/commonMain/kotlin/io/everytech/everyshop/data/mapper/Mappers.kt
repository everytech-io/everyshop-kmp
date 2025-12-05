package io.everytech.everyshop.data.mapper

import io.everytech.everyshop.data.api.dto.*
import io.everytech.everyshop.domain.model.*

fun CollectionNode.toDomain() = Collection(
    id = id,
    title = title,
    description = description,
    handle = handle,
    image = image?.let {
        ProductImage(
            id = id,
            url = it.url,
            altText = it.altText
        )
    }
)

fun ProductNode.toDomain() = Product(
    id = id,
    title = title,
    description = description,
    handle = handle ?: id,
    vendor = vendor,
    productType = productType,
    availableForSale = availableForSale,
    tags = tags,
    priceRange = priceRange?.toDomain() ?: run {
        // Fallback: calculate from variants if priceRange is not provided
        val prices = variants.edges.map { it.node.price }
        PriceRange(
            minVariantPrice = prices.minByOrNull { it.amount.toDoubleOrNull() ?: 0.0 }?.toDomain() ?: Money("0", "USD"),
            maxVariantPrice = prices.maxByOrNull { it.amount.toDoubleOrNull() ?: 0.0 }?.toDomain() ?: Money("0", "USD")
        )
    },
    images = images.edges.map { it.node.toDomain() },
    variants = variants.edges.map { it.node.toDomain() }
)

fun PriceRangeNode.toDomain() = PriceRange(
    minVariantPrice = minVariantPrice.toDomain(),
    maxVariantPrice = maxVariantPrice.toDomain()
)

fun ImageNode.toDomain() = ProductImage(
    id = url, // Use URL as ID since Shopify doesn't provide image IDs
    url = url,
    altText = altText
)

fun VariantNode.toDomain() = ProductVariant(
    id = id,
    title = title,
    availableForSale = availableForSale,
    price = price.toDomain(),
    selectedOptions = selectedOptions.map { it.toDomain() },
    image = image?.toDomain()
)

fun MoneyNode.toDomain() = Money(
    amount = amount,
    currencyCode = currencyCode
)

fun SelectedOptionNode.toDomain() = SelectedOption(
    name = name,
    value = value
)
