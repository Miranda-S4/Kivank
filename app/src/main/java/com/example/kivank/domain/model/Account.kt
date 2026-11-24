package com.example.kivank.domain.model
data class Account(
    val documentNumber: String,
    val balance: Double,
    val accountType: String,
    val transactions: List<Transaction> = emptyList()
)