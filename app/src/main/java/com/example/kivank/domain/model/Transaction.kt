package com.example.kivank.domain.model

data class Transaction(
    val typeRes: Int,
    val amount: Double,
    val balanceAfter: Double,
    val date: String
)