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
}
