package com.example.kivank.domain.repository
import com.example.kivank.domain.model.User


interface AuthRepository {
    fun login(documentNumber: String, password: String, onResult: (Boolean, Int) -> Unit)
    fun register(user: User, onResult: (Boolean, Int) -> Unit)
    fun getUser(documentNumber: String, onResult: (Boolean, User?, Int) -> Unit)
}
