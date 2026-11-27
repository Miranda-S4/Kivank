package com.example.kivank.domain.model

data class SavingsBox (
    val id: String,
    val name: String,
    val targetAmount: Double,
    val currentAmount: Double
)