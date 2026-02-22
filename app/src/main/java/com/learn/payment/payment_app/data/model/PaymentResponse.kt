package com.learn.payment.payment_app.data.model

@kotlinx.serialization.Serializable
data class PaymentResponse(
    val id: String,
    val status: String,
    val amount: Long,
    val currency: String
)
