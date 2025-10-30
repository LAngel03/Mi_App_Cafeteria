package com.example.mi_cafetera_app

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.mi_cafetera_app.contrato.MainContrato
import com.example.mi_cafetera_app.presentador.MainPresentador
import com.example.mi_cafetera_app.vista.DetalleActivity

class MainActivity : AppCompatActivity(), MainContrato.Vista {

    private lateinit var spinner: Spinner
    private lateinit var botonVerDetalles: Button
    private lateinit var presentador: MainPresentador

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        spinner = findViewById(R.id.spinnerCafe)
        botonVerDetalles = findViewById(R.id.botonVerDetalles)
        presentador = MainPresentador(this)

        presentador.cargarVariedades()

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: android.view.View, position: Int, id: Long) {
                presentador.seleccionarCafe(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        botonVerDetalles.setOnClickListener {
            presentador.verDetalles()
        }
    }

    override fun mostrarVariedades(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, nombres)
        spinner.adapter = adapter

        if (nombres.isNotEmpty()) {
            spinner.setSelection(0)
        }
    }

    override fun navegarADetalle(idCafe: Int) {
        val intent = Intent(this, DetalleActivity::class.java)
        intent.putExtra("ID_CAFE", idCafe)
        startActivity(intent)
    }
}