package com.example.kivank.presentation.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kivank.data.datasource.repository.FakeAccountRepositoryImpl
import com.example.kivank.data.datasource.repository.FakeAuthRepositoryImpl
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.repository.AuthRepository
import com.example.kivank.R
import com.example.kivank.domain.model.Transaction
import com.example.kivank.presentation.SessionViewModel

class HomeViewModel(
    private val authRepository: AuthRepository = FakeAuthRepositoryImpl,
    private val accountRepository: AccountRepository = FakeAccountRepositoryImpl
) : ViewModel() {
    var fullName by mutableStateOf("")
    var identificationNumber by mutableStateOf("")
    var email by mutableStateOf("")
    var phoneNumber by mutableStateOf("")
    var balance by mutableStateOf(0.0)
    var accountType by mutableStateOf("")
    var isLoading by mutableStateOf(false)
    var isLoadingAccount by mutableStateOf(false)
    var errorMessage by mutableStateOf(0)
    var transactions by mutableStateOf<List<Transaction>>(emptyList())

    fun loadUser(documentNumber: String) {
        isLoading = true
        authRepository.getUser(documentNumber) { success, user, msg ->
            isLoading = false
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

    fun loadAccount(documentNumber: String, sessionViewModel: SessionViewModel) {
        isLoadingAccount = true
        accountRepository.getAccount(documentNumber) { success, account, msg ->
            isLoadingAccount = false
            if (success && account != null) {
                balance = account.balance
                accountType = account.accountType
                transactions = account.transactions
                sessionViewModel.currentBalance = account.balance
            } else {
                errorMessage = msg
            }
        }
    }

    fun deposit(documentNumber: String, amount: Double, sessionViewModel: SessionViewModel, onResult: (Boolean, Int) -> Unit) {
        if (amount <= 0) {
            onResult(false, R.string.invalid_amount_deposit)
            return
        }
        val newBalance = balance + amount
        accountRepository.updateBalance(documentNumber, newBalance, R.string.type_deposit, amount) { success, msg ->
            if (success) {
                balance = newBalance
                sessionViewModel.currentBalance = newBalance
                loadAccount(documentNumber, sessionViewModel)
                onResult(true, R.string.deposit_succesful)
            } else {
                onResult(false, msg)
            }
        }
    }

    fun withdraw(documentNumber: String, amount: Double, sessionViewModel: SessionViewModel, onResult: (Boolean, Int) -> Unit){
        if (amount <= 0){
            onResult(false, R.string.less_than_zero_withdraw)
            return
        }
        if(amount > balance){
            onResult(false, R.string.amount_bigger_than_balance)
            return
        }
        val newBalance = balance - amount
        accountRepository.updateBalance(documentNumber, newBalance, R.string.type_withdraw, amount) { success, msg ->
            if (success){
                balance = newBalance
                sessionViewModel.currentBalance = newBalance
                loadAccount(documentNumber, sessionViewModel)
                onResult(true, R.string.successful_withdraw)
            }
            else{
                onResult(false, msg)
            }
        }

    }
}