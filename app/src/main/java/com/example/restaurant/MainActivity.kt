package com.example.restaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurant.model.CuentaMesa
import com.example.restaurant.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val menuPastel = ItemMenu("Pastel de Choclo", 12000)
    private val menuCazuela = ItemMenu("Cazuela", 10000)
    private val cuentaMesa = CuentaMesa(mesa = 1)

    private val formatoClp: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etCantidadPastel = findViewById<EditText>(R.id.etCantidadPastel)
        val etCantidadCazuela = findViewById<EditText>(R.id.etCantidadCazuela)
        val switchPropina = findViewById<Switch>(R.id.switchPropina)

        val tvSubtotalPastel = findViewById<TextView>(R.id.tvSubtotalPastel)
        val tvSubtotalCazuela = findViewById<TextView>(R.id.tvSubtotalCazuela)
        val tvTotalComida = findViewById<TextView>(R.id.tvTotalComida)
        val tvMontoPropina = findViewById<TextView>(R.id.tvMontoPropina)
        val tvTotalFinal = findViewById<TextView>(R.id.tvTotalFinal)

        fun actualizarPantalla() {
            val cantPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

            cuentaMesa.agregarItem(menuPastel, cantPastel)
            cuentaMesa.agregarItem(menuCazuela, cantCazuela)
            cuentaMesa.aceptaPropina = switchPropina.isChecked

            tvSubtotalPastel.text = formatoClp.format(menuPastel.precio * cantPastel)
            tvSubtotalCazuela.text = formatoClp.format(menuCazuela.precio * cantCazuela)
            tvTotalComida.text = formatoClp.format(cuentaMesa.calcularTotalSinPropina())
            tvMontoPropina.text = formatoClp.format(cuentaMesa.calcularPropina())
            tvTotalFinal.text = formatoClp.format(cuentaMesa.calcularTotalConPropina())
        }

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarPantalla()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantidadPastel.addTextChangedListener(watcher)
        etCantidadCazuela.addTextChangedListener(watcher)
        switchPropina.setOnCheckedChangeListener { _, _ -> actualizarPantalla() }

        actualizarPantalla()
    }
}