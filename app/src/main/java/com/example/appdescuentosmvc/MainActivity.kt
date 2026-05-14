package com.example.appdescuentosmvc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.appdescuentosmvc.controller.DescuentoController

class MainActivity : AppCompatActivity() {

    private lateinit var etPrecio: EditText
    private lateinit var etDescuento: EditText
    private lateinit var btnCalcular: Button
    private lateinit var tvResultado: TextView

    private lateinit var tvHistorial: TextView

    private val controller = DescuentoController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPrecio = findViewById(R.id.etPrecio)
        etDescuento = findViewById(R.id.etDescuento)
        btnCalcular = findViewById(R.id.btnCalcular)
        tvResultado = findViewById(R.id.tvResultado)
        tvHistorial = findViewById(R.id.tvHistorial)

        btnCalcular.setOnClickListener {

            val precio = etPrecio.text.toString().toDoubleOrNull()
            val descuento = etDescuento.text.toString().toDoubleOrNull()

            if (precio != null && descuento != null) {

                val valorDescuento =
                    controller.obtenerValorDescuento(precio, descuento)

                val precioFinal =
                    controller.obtenerPrecioFinal(precio, descuento)

                // GUARDAR OPERACIÓN EN DAO
                controller.guardarOperacion( precio, descuento, precioFinal
                )
                val historial = controller.obtenerHistorial()

                tvHistorial.text =
                    historial.joinToString("\n")

                tvResultado.text =
                    "Descuento: $valorDescuento\nPrecio Final: $precioFinal"

            } else {

                tvResultado.text = "Ingrese datos válidos"

            }
        }
    }
}
