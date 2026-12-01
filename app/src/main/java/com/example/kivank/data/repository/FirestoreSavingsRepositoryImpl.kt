package com.example.kivank.data.repository

import com.example.kivank.R
import com.example.kivank.data.datasource.FirestoreSavingsDataSource
import com.example.kivank.domain.model.SavingsBox
import com.example.kivank.domain.repository.SavingsRepository
import com.google.firebase.firestore.FirebaseFirestore
class FirestoreSavingsRepositoryImpl(
    private val dataSource: FirestoreSavingsDataSource = FirestoreSavingsDataSource()
) : SavingsRepository {

    override fun getBoxes(documentNumber: String, onResult: (Boolean, List<SavingsBox>?, Int) -> Unit) {
        dataSource.getBoxes(documentNumber)
            .addOnSuccessListener { querySnapshot ->
                val list = mutableListOf<SavingsBox>()
                for (doc in querySnapshot) {
                    list.add(
                        SavingsBox(
                            id = doc.id,
                            name = doc.getString("name") ?: "",
                            targetAmount = doc.getDouble("targetAmount") ?: 0.0,
                            currentAmount = doc.getDouble("currentAmount") ?: 0.0
                        )
                    )
                }
                onResult(true, list, 0)
            }
            .addOnFailureListener { onResult(false, null, R.string.boxes_error) }
    }

    override fun createBox(documentNumber: String, box: SavingsBox, onResult: (Boolean, Int) -> Unit) {
        val newBoxId = FirebaseFirestore.getInstance().collection("savings_boxes").document().id
        val boxData = mapOf(
            "documentNumber" to documentNumber,
            "name" to box.name,
            "targetAmount" to box.targetAmount,
            "currentAmount" to box.currentAmount
        )
        dataSource.saveBox(newBoxId, boxData)
            .addOnSuccessListener { onResult(true, R.string.box_created_success) }
            .addOnFailureListener { onResult(false, R.string.error_login_failed) }
    }

    override fun addMoneyToBox(documentNumber: String, boxId: String, amount: Double, onResult: (Boolean, Int) -> Unit) {
        dataSource.getBox(boxId)
            .addOnSuccessListener { doc ->
                if (doc.exists()) {
                    val current = doc.getDouble("currentAmount") ?: 0.0
                    dataSource.updateBoxAmount(boxId, current + amount)
                        .addOnSuccessListener { onResult(true, R.string.money_added_to_box_success) }
                        .addOnFailureListener { onResult(false, R.string.error_put_money_boxes) }
                } else {
                    onResult(false, R.string.error_login_failed)
                }
            }
            .addOnFailureListener { onResult(false, R.string.error_login_failed) }
    }
}