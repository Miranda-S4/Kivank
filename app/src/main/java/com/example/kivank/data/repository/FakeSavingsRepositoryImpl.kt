package com.example.kivank.data.repository

import com.example.kivank.R
import com.example.kivank.domain.model.SavingsBox
import com.example.kivank.domain.repository.SavingsRepository

object FakeSavingsRepositoryImpl : SavingsRepository {

    private val userBoxes = mutableMapOf<String, MutableList<SavingsBox>>()

    override fun getBoxes(documentNumber: String, onResult: (Boolean, List<SavingsBox>?, Int) -> Unit) {
        val boxes = userBoxes[documentNumber] ?: mutableListOf()
        onResult(true, boxes, 0)
    }

    override fun createBox(documentNumber: String, box: SavingsBox, onResult: (Boolean, Int) -> Unit) {
        val boxes = userBoxes[documentNumber] ?: mutableListOf()
        boxes.add(box)
        userBoxes[documentNumber] = boxes
        onResult(true, R.string.box_created_success)
    }

    override fun addMoneyToBox(documentNumber: String, boxId: String, amount: Double, onResult: (Boolean, Int) -> Unit) {
        val boxes = userBoxes[documentNumber]
        if (boxes != null) {
            for (i in boxes.indices) {
                if (boxes[i].id == boxId) {
                    val updatedBox = boxes[i].copy(currentAmount = boxes[i].currentAmount + amount)
                    boxes[i] = updatedBox
                    onResult(true, R.string.money_added_to_box_success)
                    return
                }
            }
        }
        onResult(false, R.string.error_login_failed)
    }
}