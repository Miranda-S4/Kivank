package com.example.kivank.data.datasource

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class FirestoreAccountDataSource(
    private val firestore: FirebaseFirestore = Firebase.firestore
) {
    private val accountsCollection = firestore.collection("accounts")

    fun getAccount(documentNumber: String) =
        accountsCollection.document(documentNumber).get()

    fun saveAccount(documentNumber: String, accountData: Map<String, Any>) =
        accountsCollection.document(documentNumber).set(accountData)

    fun getTransactions(documentNumber: String) =
        accountsCollection.document(documentNumber).collection("transactions").get()

    fun saveTransaction(documentNumber: String, transData: Map<String, Any>) =
        accountsCollection.document(documentNumber).collection("transactions").add(transData)
    fun updateBalance(documentNumber: String, newBalance: Double) =
        accountsCollection.document(documentNumber).update("balance", newBalance)
}