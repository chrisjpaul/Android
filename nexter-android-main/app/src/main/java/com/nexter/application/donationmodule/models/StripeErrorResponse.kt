package com.nexter.application.donationmodule.models

data class StripeErrorResponse(
    val error: StripeError
)

data class StripeError(
    val code: String,
    val doc_url: String,
    val message: String,
    val param: String,
    val request_log_url: String,
    val type: String
)