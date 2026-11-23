package com.example.kivank.data.repository

import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.model.Account

class FakeAccountRepositoryImpl : AccountRepository {
    private val accounts = mutableListOf(
        Account(
            documentNumber = "12345678",
            balance = 150000.0,
            accountType = "Ahorros"
        )
    )

    override fun getAccount(documentNumber: String, onResult: (Boolean, Account?, Int) -> Unit) {
        var found: Account? = null
        for (a in accounts) {
            if (a.documentNumber == documentNumber) {
                found = a
                break
            }
        }
        if (found != null) {
            onResult(true, found, 0)
        } else {
            val newAccount = Account(
                documentNumber = documentNumber,
                balance = 0.0,
                accountType = "Ahorros"
            )
            accounts.add(newAccount)
            onResult(true, newAccount, 0)
        }
    }
}