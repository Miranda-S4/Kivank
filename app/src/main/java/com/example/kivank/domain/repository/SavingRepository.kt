package com.example.kivank.domain.repository

import com.example.kivank.domain.model.SavingsBox

interface SavingsRepository {
    fun getBoxes(documentNumber: String, onResult: (Boolean, List<SavingsBox>?, Int) -> Unit)
    fun createBox(documentNumber: String, box: SavingsBox, onResult: (Boolean, Int) -> Unit)
    fun addMoneyToBox(documentNumber: String, boxId: String, amount: Double, onResult: (Boolean, Int) -> Unit)
}