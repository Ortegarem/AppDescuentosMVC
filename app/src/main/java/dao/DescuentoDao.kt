package com.example.appdescuentosmvc.dao

class DescuentoDao {

    private val historial = mutableListOf<String>()

    fun guardarOperacion(operacion: String) {
        historial.add(operacion)
    }

    fun obtenerHistorial(): List<String> {
        return historial
    }
}