package com.example.appdescuentosmvc.model

class DescuentoModel {

    fun calcularDescuento(precio: Double, descuento: Double): Double {
        return precio - (precio * descuento / 100)
    }

    fun valorDescuento(precio: Double, descuento: Double): Double {
        return precio * descuento / 100
    }
}