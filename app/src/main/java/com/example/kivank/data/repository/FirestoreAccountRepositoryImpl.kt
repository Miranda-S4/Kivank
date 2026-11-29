package com.example.kivank.data.repository

import com.example.kivank.R
import com.example.kivank.data.datasource.FirestoreAccountDataSource
import com.example.kivank.domain.model.Account
import com.example.kivank.domain.model.Transaction
import com.example.kivank.domain.repository.AccountRepository
import com.google.firebase.firestore.FirebaseFirestore
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class FirestoreAccountRepositoryImpl(
    private val dataSource: FirestoreAccountDataSource = FirestoreAccountDataSource()
) : AccountRepository {

    private fun getCurrentDate(): String {
        val formato = SimpleDateFormat("dd MMM, HH:mm", Locale.forLanguageTag("es-CO"))
        formato.timeZone = TimeZone.getTimeZone("America/Bogota")
        return formato.format(Date())
    }

    override fun getAccount(documentNumber: String, onResult: (Boolean, Account?, Int) -> Unit) {
        dataSource.getAccount(documentNumber)
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    dataSource.getTransactions(documentNumber).addOnSuccessListener { querySnapshot ->
                        val transList = mutableListOf<Transaction>()
                        for (tDoc in querySnapshot) {
                            transList.add(
                                Transaction(
                                    typeRes = tDoc.getLong("typeRes")?.toInt() ?: 0,
                                    amount = tDoc.getDouble("amount") ?: 0.0,
                                    balanceAfter = tDoc.getDouble("balanceAfter") ?: 0.0,
                                    date = tDoc.getString("date") ?: ""
                                )
                            )
                        }
                        val account = Account(
                            documentNumber = documentNumber,
                            balance = doc.getDouble("balance") ?: 0.0,
                            accountType = doc.getString("accountType") ?: "Ahorros",
                            transactions = transList
                        )
                        onResult(true, account, 0)
                    }
                } else {
                    // Si no existe, la creamos
                    val newAcc = mapOf("balance" to 0.0, "accountType" to "Ahorros")
                    dataSource.saveAccount(documentNumber, newAcc).addOnSuccessListener {
                        onResult(true, Account(documentNumber, 0.0, "Ahorros", emptyList()), 0)
                    }
                }
            }
            .addOnFailureListener { onResult(false, null, R.string.error_login_failed) }
    }

    override fun updateBalance(documentNumber: String, newBalance: Double, typeRes: Int, amount: Double, onResult: (Boolean, Int) -> Unit) {
        dataSource.saveAccount(documentNumber, mapOf("balance" to newBalance, "accountType" to "Ahorros"))
            .addOnSuccessListener {
                val transData = mapOf(
                    "typeRes" to typeRes,
                    "amount" to amount,
                    "balanceAfter" to newBalance,
                    "date" to getCurrentDate()
                )
                dataSource.saveTransaction(documentNumber, transData)
                    .addOnSuccessListener { onResult(true, 0) }
                    .addOnFailureListener { onResult(false, R.string.error_login_failed) }
            }
            .addOnFailureListener { onResult(false, R.string.error_login_failed) }
    }

    override fun transfer(fromDocument: String, toDocument: String, amount: Double, onResult: (Boolean, Int) -> Unit) {
        val db = FirebaseFirestore.getInstance()
        db.runTransaction { transaction ->
            val fromRef = db.collection("accounts").document(fromDocument)
            val toRef = db.collection("accounts").document(toDocument)
            val fromSnap = transaction.get(fromRef)
            val toSnap = transaction.get(toRef)

            if (!fromSnap.exists() || !toSnap.exists()) throw Exception("No existe")

            val fromBal = fromSnap.getDouble("balance") ?: 0.0
            val toBal = toSnap.getDouble("balance") ?: 0.0

            if (amount <= 0 || amount > fromBal) throw Exception("Fondos")

            transaction.update(fromRef, "balance", fromBal - amount)
            transaction.update(toRef, "balance", toBal + amount)

            val date = getCurrentDate()
            fromRef.collection("transactions").add(mapOf("typeRes" to R.string.transfer_send, "amount" to amount, "balanceAfter" to (fromBal - amount), "date" to date))
            toRef.collection("transactions").add(mapOf("typeRes" to R.string.type_transfer_received, "amount" to amount, "balanceAfter" to (toBal + amount), "date" to date))
            null
        }.addOnSuccessListener { onResult(true, R.string.transfer_success) }
            .addOnFailureListener { onResult(false, R.string.not_enough_funds_transfer) }
    }
}