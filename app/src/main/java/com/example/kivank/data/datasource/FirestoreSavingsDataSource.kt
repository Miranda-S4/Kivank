package com.example.kivank.data.datasource

import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class FirestoreSavingsDataSource(
    private val firestore: FirebaseFirestore = Firebase.firestore
) {
    private val savingsCollection = firestore.collection("savings_boxes")

    fun getBoxes(documentNumber: String) =
        savingsCollection.whereEqualTo("documentNumber", documentNumber).get()

    fun saveBox(boxId: String, boxData: Map<String, Any>) =
        savingsCollection.document(boxId).set(boxData)

    fun getBox(boxId: String) =
        savingsCollection.document(boxId).get()

    fun updateBoxAmount(boxId: String, newAmount: Double) =
        savingsCollection.document(boxId).update("currentAmount", newAmount)
}