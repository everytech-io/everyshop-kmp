package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Money domain model for price handling.
 */
@Serializable
data class Money(
    val amount: String,
    val currencyCode: String
) {
    fun toDouble(): Double = amount.toDoubleOrNull() ?: 0.0
    
    fun formatted(): String = "$currencyCode $amount"
    
    fun formattedAmount(): String {
        val amountDouble = toDouble()
        return when (currencyCode) {
            "USD" -> "$${String.format("%.2f", amountDouble)}"
            "EUR" -> "€${String.format("%.2f", amountDouble)}"
            "GBP" -> "£${String.format("%.2f", amountDouble)}"
            else -> "$currencyCode ${String.format("%.2f", amountDouble)}"
        }
    }
}
