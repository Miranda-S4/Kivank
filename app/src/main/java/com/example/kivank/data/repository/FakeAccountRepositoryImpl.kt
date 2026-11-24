package com.example.kivank.data.repository

import com.example.kivank.R
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.model.Account
import com.example.kivank.domain.model.Transaction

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

    override fun updateBalance(
        documentNumber: String,
        newBalance: Double,
        typeRes: Int,
        amount: Double,
        onResult: (Boolean, Int) -> Unit
    ) {
        var found = false
        var i = 0
        while (i < accounts.size) {
            if (accounts[i].documentNumber == documentNumber) {
                val newTransaction = Transaction(
                    typeRes = typeRes,
                    amount = amount,
                    balanceAfter = newBalance
                )
                val newTransactions = mutableListOf<Transaction>()
                for (t in accounts[i].transactions) {
                    newTransactions.add(t)
                }
                newTransactions.add(newTransaction)

                accounts[i] = Account(
                    documentNumber = accounts[i].documentNumber,
                    balance = newBalance,
                    accountType = accounts[i].accountType,
                    transactions = newTransactions
                )
                found = true
                break
            }
            i = i + 1
        }
        if (found) {
            onResult(true, 0)
        } else {
            onResult(false, R.string.error_login_failed)
        }
    }
}