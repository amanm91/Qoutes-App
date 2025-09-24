package com.example.qoutesapp_compose

data class QuoteData(
    val id: Int,
    val qoute: String,
    val author: String = "unknown",
    val category: String?,
)

data class category(var category : String)