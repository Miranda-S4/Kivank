package com.example.kivank.data.repository

import com.example.kivank.R
import com.example.kivank.data.datasource.FirestoreUserDataSource
import com.example.kivank.domain.model.User
import com.example.kivank.domain.repository.AuthRepository

class FirestoreAuthRepositoryImpl(
    private val dataSource: FirestoreUserDataSource = FirestoreUserDataSource()
) : AuthRepository {

    override fun login(documentNumber: String, password: String, onResult: (Boolean, Int) -> Unit) {
        dataSource.getUser(documentNumber)
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    val dbPassword = doc.getString("password")
                    if (dbPassword == password) {
                        onResult(true, 0)
                    } else {
                        onResult(false, R.string.error_login_failed)
                    }
                } else {
                    onResult(false, R.string.error_login_failed)
                }
            }
            .addOnFailureListener {
                onResult(false, R.string.error_login_failed)
            }
    }

    override fun register(user: User, onResult: (Boolean, Int) -> Unit) {
        dataSource.getUser(user.identificationNumber)
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    onResult(false, R.string.account_exists_already)
                } else {
                    dataSource.saveUser(user.identificationNumber, user)
                        .addOnSuccessListener {
                            val accountData = hashMapOf<String, Any>(
                                "documentNumber" to user.identificationNumber,
                                "balance" to 0.0,
                                "accountType" to "Ahorros",
                                "transactions" to listOf<Any>()
                            )
                            val accountDataSource = com.example.kivank.data.datasource.FirestoreAccountDataSource()
                            accountDataSource.saveAccount(user.identificationNumber, accountData)
                                .addOnSuccessListener {
                                    onResult(true, R.string.register_success_message)
                                }
                                .addOnFailureListener {
                                    onResult(false, R.string.error_register_failed)
                                }
                        }
                        .addOnFailureListener { onResult(false, R.string.error_register_failed) }
                }
            }
            .addOnFailureListener { onResult(false, R.string.error_register_failed) }
    }

    override fun getUser(documentNumber: String, onResult: (Boolean, User?, Int) -> Unit) {
        dataSource.getUser(documentNumber)
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    val user = User(
                        fullName = doc.getString("fullName") ?: "",
                        identificationNumber = doc.id,
                        email = doc.getString("email") ?: "",
                        phoneNumber = doc.getString("phoneNumber") ?: "",
                        password = ""
                    )
                    onResult(true, user, 0)
                } else {
                    onResult(false, null, R.string.error_login_failed)
                }
            }
            .addOnFailureListener {
                onResult(false, null, R.string.error_login_failed)
            }
    }
}