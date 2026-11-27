package com.example.kivank.data.datasource.repository

import com.example.kivank.R
import com.example.kivank.domain.model.User
import com.example.kivank.domain.repository.AuthRepository


object FakeAuthRepositoryImpl : AuthRepository {

    private val users = mutableListOf(
        User(
            fullName = "Natsumi kawanago",
            identificationNumber = "12345678",
            email = "demo@test.com",
            phoneNumber = "3000000000",
            password = "123456"
        )
    )

    override fun login(documentNumber: String, password: String, onResult: (Boolean, Int) -> Unit) {
        var user: User? = null
        for (u in users) {
            if (u.identificationNumber == documentNumber) {
                user = u
                break
            }
        }
        if (user != null && user.password == password) {
            onResult(true, 0)
        } else {
            onResult(false, R.string.error_login_failed)
        }
    }

    override fun register(user: User, onResult: (Boolean, Int) -> Unit) {
        var existing: User? = null
        for (u in users) {
            if (u.identificationNumber == user.identificationNumber) {
                existing = u
                break
            }
        }
        if (existing != null) {
            onResult(false, R.string.error_register_failed)
        } else {
            users.add(user)
            onResult(true, R.string.register_success_message)
        }
    }
    override fun getUser(documentNumber: String, onResult: (Boolean, User?, Int) -> Unit) {
        var found: User? = null
        for (u in users) {
            if (u.identificationNumber == documentNumber) {
                found = u
                break
            }
        }
        if (found != null) {
            onResult(true, found, 0)
        } else {
            onResult(false, null, R.string.error_login_failed)
        }
    }
}