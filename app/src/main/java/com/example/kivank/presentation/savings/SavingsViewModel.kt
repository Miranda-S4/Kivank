package com.example.kivank.presentation.savings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kivank.R
import com.example.kivank.data.repository.FirestoreAccountRepositoryImpl
import com.example.kivank.data.repository.FirestoreSavingsRepositoryImpl
import com.example.kivank.domain.model.SavingsBox
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.domain.repository.SavingsRepository
import com.example.kivank.presentation.SessionViewModel
import java.util.UUID

class SavingsViewModel(
    private val savingsRepository: SavingsRepository = FirestoreSavingsRepositoryImpl(),
    private val accountRepository: AccountRepository = FirestoreAccountRepositoryImpl()
) : ViewModel() {

    var boxes by mutableStateOf<List<SavingsBox>>(emptyList())
    var balance by mutableStateOf(0.0)

    fun loadData(documentNumber: String) {
        savingsRepository.getBoxes(documentNumber) { success, list, _ ->
            if (success && list != null) boxes = list
        }
        accountRepository.getAccount(documentNumber) { success, account, _ ->
            if (success && account != null) balance = account.balance
        }
    }

    fun createBox(documentNumber: String, name: String, targetAmount: Double, onResult: (Boolean, Int) -> Unit) {
        if (name.isBlank() || targetAmount <= 0) {
            onResult(false, R.string.error_invalid_amount)
            return
        }

        val nuevoId = UUID.randomUUID().toString()
        val newBox = SavingsBox(id = nuevoId, name = name, targetAmount = targetAmount, currentAmount = 0.0)

        savingsRepository.createBox(documentNumber, newBox) { success, msg ->
            if (success) loadData(documentNumber)
            onResult(success, msg)
        }
    }

    fun depositToBox(documentNumber: String, boxId: String, amount: Double, sessionViewModel: SessionViewModel, onResult: (Boolean, Int) -> Unit) {
        if (amount <= 0 || amount > balance) {
            onResult(false, R.string.error_invalid_amount)
            return
        }

        val newBalance = balance - amount
        accountRepository.updateBalance(documentNumber, newBalance, R.string.type_savings_deposit, amount) { success, msg ->
            if (success) {
                savingsRepository.addMoneyToBox(documentNumber, boxId, amount) { success2, msg2 ->
                    if (success2) {
                        balance = newBalance
                        sessionViewModel.currentBalance = newBalance
                        loadData(documentNumber)
                    }
                    onResult(success2, msg2)
                }
            } else {
                onResult(false, msg)
            }
        }
    }
}