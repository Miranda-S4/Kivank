package com.example.kivank.domain.repository
import com.example.kivank.domain.model.Account
interface AccountRepository {
    fun getAccount(documentNumber: String, onResult: (Boolean, Account?, Int) -> Unit)
}
