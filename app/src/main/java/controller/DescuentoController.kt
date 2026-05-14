package com.example.appdescuentosmvc.controller

import com.example.appdescuentosmvc.dao.DescuentoDao
import com.example.appdescuentosmvc.model.DescuentoModel

class DescuentoController {

    private val model = DescuentoModel()
    private val dao = DescuentoDao()

    fun obtenerPrecioFinal(precio: Double, descuento: Double): Double {
        return model.calcularDescuento(precio, descuento)
    }

    fun obtenerValorDescuento(precio: Double, descuento: Double): Double {
        return model.valorDescuento(precio, descuento)
    }

    fun guardarOperacion(
        precio: Double,
        descuento: Double,
        total: Double
    ) {

        val operacion =
            "Precio: $precio | Descuento: $descuento% | Total: $total"

        dao.guardarOperacion(operacion)
    }

    fun obtenerHistorial(): List<String> {
        return dao.obtenerHistorial()
    }
}
