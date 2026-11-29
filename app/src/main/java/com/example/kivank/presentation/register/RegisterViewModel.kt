package com.example.kivank.presentation.register

import androidx.lifecycle.ViewModel
import com.example.kivank.R
import com.example.kivank.data.repository.FirestoreAuthRepositoryImpl
import com.example.kivank.domain.model.User
import com.example.kivank.domain.usecase.RegisterUseCase

class RegisterViewModel(
    private val registerUseCase: RegisterUseCase = RegisterUseCase(FirestoreAuthRepositoryImpl())
) : ViewModel() {

    fun register(
        fullName: String,
        identificationNumber: String,
        email: String,
        phoneNumber: String,
        password: String,
        confirmPassword: String,
        onResult: (Boolean, Int) -> Unit
    ) {
        if (fullName.isBlank() || identificationNumber.isBlank() || password.isBlank() || email.isBlank() || phoneNumber.isBlank()) {
            onResult(false, R.string.error_register_failed)
            return
        }

        if (password != confirmPassword) {
            onResult(false, R.string.error_passwords_match)
            return
        }

        val user = User(
            fullName = fullName,
            identificationNumber = identificationNumber,
            email = email,
            phoneNumber = phoneNumber,
            password = password
        )

        registerUseCase(user, onResult)
    }
}