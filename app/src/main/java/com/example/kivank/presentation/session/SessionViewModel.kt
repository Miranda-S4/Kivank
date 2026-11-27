package com.example.kivank.presentation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SessionViewModel : ViewModel() {
    var identificationNumber by mutableStateOf("")
    var currentBalance by mutableStateOf(0.0)
}