package com.example.kivank.data.datasource

import com.example.kivank.domain.model.User
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

class FirestoreUserDataSource(
    private val firestore: FirebaseFirestore = Firebase.firestore
) {
    private val usersCollection = firestore.collection("users")

    fun getUser(documentNumber: String) =
        usersCollection.document(documentNumber).get()

    fun saveUser(documentNumber: String, user: User) =
        usersCollection.document(documentNumber).set(user)
}