package com.learn.payment.payment_app.data.model

@kotlinx.serialization.Serializable
data class PaymentRequest(
    val amount: Long,
    val currency: String,
    val description: String
)