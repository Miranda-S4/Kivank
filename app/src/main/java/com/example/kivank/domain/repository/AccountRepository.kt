package com.example.kivank.domain.repository

import com.example.kivank.domain.model.Account

interface AccountRepository {
    fun getAccount(documentNumber: String, onResult: (Boolean, Account?, Int) -> Unit)
    fun updateBalance(documentNumber: String, newBalance: Double, typeRes: Int, amount: Double, onResult: (Boolean, Int) -> Unit
    )
}