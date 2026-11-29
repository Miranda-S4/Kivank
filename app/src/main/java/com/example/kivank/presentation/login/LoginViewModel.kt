package com.example.kivank.presentation.login

import androidx.lifecycle.ViewModel
import com.example.kivank.R
import com.example.kivank.data.repository.FirestoreAuthRepositoryImpl
import com.example.kivank.domain.usecase.LoginUseCase

class LoginViewModel(
    private val loginUseCase: LoginUseCase = LoginUseCase(FirestoreAuthRepositoryImpl())
) : ViewModel() {

    fun login(documentNumber: String, password: String, onResult: (Boolean, Int) -> Unit) {
        if (documentNumber.isBlank() || password.isBlank()) {
            onResult(false, R.string.error_login_failed)
            return
        }
        loginUseCase(documentNumber, password, onResult)
    }
}