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
    vendor = vendor,
    availableForSale = availableForSale,
    tags = tags,
    images = images.edges.map { it.node.toDomain() },
    variants = variants.edges.map { it.node.toDomain() }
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
