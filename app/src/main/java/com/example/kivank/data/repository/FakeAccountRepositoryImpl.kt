package com.example.kivank.data.datasource.repository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import com.example.kivank.R
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.model.Account
import com.example.kivank.domain.model.Transaction

object FakeAccountRepositoryImpl : AccountRepository {
    private val accounts = mutableListOf(
        Account(
            documentNumber = "12345678",
            balance = 150000.0,
            accountType = "Ahorros"
        )
    )
    private fun getCurrentDate(): String {
        val formato = SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("es-CO"))
        formato.timeZone = TimeZone.getTimeZone("America/Bogota")
        return formato.format(Date())
    }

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

    override fun transfer(
        fromDocument: String,
        toDocument: String,
        amount: Double,
        onResult: (Boolean, Int) -> Unit
    ) {
        var cuentaOrigen: Account? = null
        for (a in accounts) {
            if (a.documentNumber == fromDocument) {
                cuentaOrigen = a
                break
            }
        }

        var cuentaDestino: Account? = null
        for (a in accounts) {
            if (a.documentNumber == toDocument) {
                cuentaDestino = a
                break
            }
        }

        if (cuentaOrigen == null) {
            onResult(false, R.string.account_not_found)
            return
        }
        if (cuentaDestino == null) {
            onResult(false, R.string.account_destination_not_found)
            return
        }
        if (amount <= 0) {
            onResult(false, R.string.invalid_ammount_send)
            return
        }
        if (amount > cuentaOrigen.balance) {
            onResult(false, R.string.not_enough_funds_transfer)
            return
        }

        val nuevoSaldoOrigen = cuentaOrigen.balance - amount
        val nuevoSaldoDestino = cuentaDestino.balance + amount

        var i = 0
        while (i < accounts.size) {
            if (accounts[i].documentNumber == fromDocument) {
                val nuevaTransaccion = Transaction(
                    typeRes = R.string.transfer_send,
                    amount = amount,
                    balanceAfter = nuevoSaldoOrigen,
                    date = getCurrentDate()
                )
                val nuevasTransacciones = mutableListOf<Transaction>()
                for (t in accounts[i].transactions) nuevasTransacciones.add(t)
                nuevasTransacciones.add(nuevaTransaccion)

                accounts[i] = Account(
                    documentNumber = accounts[i].documentNumber,
                    balance = nuevoSaldoOrigen,
                    accountType = accounts[i].accountType,
                    transactions = nuevasTransacciones
                )
                break
            }
            i = i + 1
        }

        i = 0
        while (i < accounts.size) {
            if (accounts[i].documentNumber == toDocument) {
                val nuevaTransaccion = Transaction(
                    typeRes = R.string.type_transfer_received,
                    amount = amount,
                    balanceAfter = nuevoSaldoDestino,
                    date = getCurrentDate()
                )
                val nuevasTransacciones = mutableListOf<Transaction>()
                for (t in accounts[i].transactions) nuevasTransacciones.add(t)
                nuevasTransacciones.add(nuevaTransaccion)

                accounts[i] = Account(
                    documentNumber = accounts[i].documentNumber,
                    balance = nuevoSaldoDestino,
                    accountType = accounts[i].accountType,
                    transactions = nuevasTransacciones
                )
                break
            }
            i = i + 1
        }

        onResult(true, R.string.transfer_success)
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
                    balanceAfter = newBalance,
                    date = getCurrentDate()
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