package com.example.kivank.presentation.transfer

import androidx.lifecycle.ViewModel
import com.example.kivank.data.repository.FakeAccountRepositoryImpl
import com.example.kivank.domain.repository.AccountRepository
import com.example.kivank.R

class TransferViewModel(
    private val accountRepository: AccountRepository = FakeAccountRepositoryImpl
) : ViewModel() {

    fun transfer(
        fromDocument: String,
        toDocument: String,
        amount: Double,
        onResult: (Boolean, Int) -> Unit
    ) {
        println("Buscando destino: $toDocument")
        if (toDocument.isBlank()) {
            onResult(false, R.string.error_destination_not_found)
            return
        }
        if (fromDocument == toDocument) {
            onResult(false, R.string.error_same_account)
            return
        }
        if (amount <= 0) {
            onResult(false, R.string.error_invalid_amount)
            return
        }
        accountRepository.transfer(fromDocument, toDocument, amount, onResult)
    }
}