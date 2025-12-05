package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Cart domain model.
 */
@Serializable
data class Cart(
    val id: String,
    val lines: List<CartLine>,
    val cost: CartCost,
    val checkoutUrl: String
) {
    val itemCount: Int
        get() = lines.sumOf { it.quantity }
}

@Serializable
data class CartLine(
    val id: String,
    val quantity: Int,
    val merchandise: ProductVariant,
    val cost: CartLineCost
)

@Serializable
data class CartCost(
    val subtotalAmount: Money,
    val totalAmount: Money,
    val totalTaxAmount: Money?
)

@Serializable
data class CartLineCost(
    val totalAmount: Money
)
