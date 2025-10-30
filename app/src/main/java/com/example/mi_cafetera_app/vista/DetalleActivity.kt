package com.example.mi_cafetera_app.vista

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mi_cafetera_app.R
import com.example.mi_cafetera_app.contrato.DetalleContrato
import com.example.mi_cafetera_app.presentador.DetallePresentador

class DetalleActivity : AppCompatActivity(), DetalleContrato.Vista {

    private lateinit var txtNombre: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtStock: TextView
    private lateinit var txtTotal: TextView
    private lateinit var txtError: TextView
    private lateinit var editCantidad: EditText
    private lateinit var presentador: DetallePresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)

        txtNombre = findViewById(R.id.txtNombre)
        txtDescripcion = findViewById(R.id.txtDescripcion)
        txtPrecio = findViewById(R.id.txtPrecio)
        txtStock = findViewById(R.id.txtStock)
        txtTotal = findViewById(R.id.txtTotal)
        txtError = findViewById(R.id.txtError)
        editCantidad = findViewById(R.id.editCantidad)
        presentador = DetallePresentador(this)

        val idCafe = intent.getIntExtra("ID_CAFE", -1)
        presentador.cargarCafe(idCafe)

        editCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presentador.calcularTotal(cantidad)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun mostrarInformacionCafe(nombre: String, descripcion: String, precio: Double, stock: Int) {
        txtNombre.text = nombre
        txtDescripcion.text = descripcion
        txtPrecio.text = "Precio: $${precio}"
        txtStock.text = "Stock: ${stock}"
    }

    override fun mostrarError(mensaje: String) {
        txtError.text = mensaje
        txtError.visibility = android.view.View.VISIBLE
    }

    override fun ocultarError() {
        txtError.visibility = android.view.View.GONE
    }

    override fun mostrarTotal(total: String, error: Boolean) {
        txtTotal.text = "Total: $total"
        txtTotal.setTextColor(if (error) android.graphics.Color.RED else android.graphics.Color.BLACK)
    }
}