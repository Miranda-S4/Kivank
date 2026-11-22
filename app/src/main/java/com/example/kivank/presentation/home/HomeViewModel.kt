package com.example.kivank.presentation.home
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kivank.domain.repository.AuthRepository
import com.example.kivank.data.repository.FakeAuthRepositoryImpl

class HomeViewModel (
    private val authRepository: AuthRepository = FakeAuthRepositoryImpl()
    ): ViewModel(){

    var fullName by mutableStateOf("")
    var identificationNumber by mutableStateOf("")
    var email by mutableStateOf("")
    var phoneNumber by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var errorMessage by mutableStateOf(0)

    fun loadUser(documentNumber: String){
        isLoading = true
        authRepository.getUser(documentNumber){ success, user, msg ->
            isLoading = false
            if (success && user != null){
                fullName = user.fullName
                identificationNumber = user.identificationNumber
                phoneNumber = user.phoneNumber
                email = user.email
            }else{
                errorMessage = msg
            }
        }
    }

}
