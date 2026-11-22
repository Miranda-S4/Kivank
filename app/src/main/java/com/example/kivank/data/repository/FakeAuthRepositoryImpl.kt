package com.example.kivank.data.repository

import android.os.Handler
import android.os.Looper
import com.example.kivank.R
import com.example.kivank.domain.model.User
import com.example.kivank.domain.repository.AuthRepository

class FakeAuthRepositoryImpl : AuthRepository {

    private val users = mutableMapOf<String, User>(
        "12345678" to User(
            fullName = "Natsumi kawanago",
            identificationNumber = "12345678",
            email = "demo@test.com",
            phoneNumber = "3000000000",
            password = "123456"
        )
    )

    private fun respond(delayMs: Long = 600, block: () -> Unit) {
        Handler(Looper.getMainLooper()).postDelayed(block, delayMs)
    }

    override fun login(documentNumber: String, password: String, onResult: (Boolean, Int) -> Unit) {
        respond {
            val user = users[documentNumber]
            if (user != null && user.password == password) {
                onResult(true, 0)
            } else {
                onResult(false, R.string.error_login_failed)
            }
        }
    }

    override fun register(user: User, onResult: (Boolean, Int) -> Unit) {
        respond {
            if (users.containsKey(user.identificationNumber)) {
                onResult(false, R.string.error_register_failed)
            } else {
                users[user.identificationNumber] = user
                onResult(true, R.string.register_success_message)
            }
        }
    }

    override fun getUser(documentNumber: String, onResult: (Boolean, User?, Int) -> Unit) {
        respond{
            val user = users[documentNumber]
            if (user != null){
                onResult(true,user,0)

            }else {
                onResult(false, null, R.string.error_login_failed)
            }
        }
    }
}