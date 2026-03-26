package com.example.alkewallet

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvSaldo: TextView
    private lateinit var etMonto: EditText
    private lateinit var tvHistorial: TextView // Agregamos el historial
    private var saldoActual: Double = 0.0

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlaces con el XML
        tvSaldo = findViewById(R.id.tvSaldo)
        etMonto = findViewById(R.id.etMonto)
        tvHistorial = findViewById(R.id.idHistorial) // Conecta con el ID del XML

        actualizarPantalla()
    }

    fun botonDepositar(view: View) {
        val montoStr = etMonto.text.toString()
        if (montoStr.isNotEmpty()) {
            val monto = montoStr.toDouble()
            saldoActual += monto
            registrarMovimiento("Depósito: +$ $monto")
            actualizarPantalla()
            etMonto.text.clear()
        }
    }

    fun botonRetirar(view: View) {
        val montoStr = etMonto.text.toString()
        if (montoStr.isNotEmpty()) {
            val monto = montoStr.toDouble()
            if (monto <= saldoActual) {
                saldoActual -= monto
                registrarMovimiento("Retiro: -$ $monto")
                actualizarPantalla()
                etMonto.text.clear()
            } else {
                Toast.makeText(this, "Saldo insuficiente", Toast.LENGTH_SHORT).show()
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private fun registrarMovimiento(mensaje: String) {
        val textoAnterior = tvHistorial.text.toString()
        if (textoAnterior.contains("Aún no hay")) {
            tvHistorial.text = mensaje
        } else {
            tvHistorial.text = "$mensaje\n$textoAnterior"
        }
    }

    @SuppressLint("SetTextI18n")
    private fun actualizarPantalla() {
        tvSaldo.text = "$$saldoActual"
    }
}