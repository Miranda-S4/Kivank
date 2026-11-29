package com.example.kivank.presentation.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kivank.data.datasource.repository.FakeAuthRepositoryImpl
import com.example.kivank.data.repository.FirestoreAccountRepositoryImpl
import com.example.kivank.data.repository.FirestoreAuthRepositoryImpl
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.repository.AuthRepository

class ProfileViewModel(
     val authRepository: AuthRepository = FirestoreAuthRepositoryImpl(),

) : ViewModel() {

    var fullName by mutableStateOf("")
    var identificationNumber by mutableStateOf("")
    var email by mutableStateOf("")
    var phoneNumber by mutableStateOf("")
    var errorMessage by mutableStateOf(0)


    fun loadUser(documentNumber: String) {
        authRepository.getUser(documentNumber) { success, user, msg ->
            if (success && user != null) {
                 fullName = user.fullName
                 identificationNumber = user.identificationNumber
                 email = user.email
                 phoneNumber = user.phoneNumber
            } else {
                errorMessage = msg
            }
        }
    }
}