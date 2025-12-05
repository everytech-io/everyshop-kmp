package io.everytech.everyshop.domain.model

import kotlinx.serialization.Serializable

/**
 * Money value with currency.
 */
@Serializable
data class Money(
    val amount: String,
    val currencyCode: String
) {
    fun formatted(): String = "$currencyCode $amount"
    
    fun toDouble(): Double = amount.toDoubleOrNull() ?: 0.0
}
