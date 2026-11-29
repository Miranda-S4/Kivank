package com.example.kivank.presentation.utils

fun formatMoney(amount: Double): String {
    val entero = amount.toInt()
    val decimales = ((amount - entero) * 100).toInt()

    var enteroTexto = entero.toString()

    var resultado = ""
    var contador = 0

    var i = enteroTexto.length - 1
    while (i >= 0) {
        resultado = enteroTexto[i] + resultado
        contador = contador + 1
        if (contador == 3 && i > 0) {
            resultado = "." + resultado
            contador = 0
        }
        i = i - 1
    }
    var decimalTexto = decimales.toString()
    if (decimalTexto.length == 1) {
        decimalTexto = "0" + decimalTexto
    }
    return resultado + "," + decimalTexto
}