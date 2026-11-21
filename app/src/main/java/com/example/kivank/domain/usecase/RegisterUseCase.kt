package com.example.kivank.domain.usecase

import com.example.kivank.domain.model.User
import com.example.kivank.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    operator fun invoke(user: User, onResult: (Boolean, Int) -> Unit) {
        repository.register(user, onResult)
    }
}