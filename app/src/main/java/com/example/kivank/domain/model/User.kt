package com.example.kivank.domain.model

data class User(
    val fullName: String = "",
    val identificationNumber: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val password: String = ""
)