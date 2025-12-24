package com.nexter.application.donationmodule.models

data class postPaymentModel(
    val `data`: PaymentData,
    val message: String,
    val status: String,
    val statusCode: Int
)

data class PaymentData(
    val `0`: String,
    val amount: String,
    val campaign_id: String,
    val message: String,
    val status: String,
    val txt_id: String,
    val user_id: Int
)