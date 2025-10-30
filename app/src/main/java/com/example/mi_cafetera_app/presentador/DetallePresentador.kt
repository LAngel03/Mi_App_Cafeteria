package com.example.mi_cafetera_app.presentador

import com.example.mi_cafetera_app.contrato.DetalleContrato
import com.example.mi_cafetera_app.modelo.RepositorioCafe
import com.example.mi_cafetera_app.modelo.VariedadCafe


class DetallePresentador(private val vista: DetalleContrato.Vista) : DetalleContrato.Presentador {

    private val repositorio = RepositorioCafe()
    private lateinit var cafeSeleccionado: VariedadCafe

    override fun cargarCafe(id: Int) {
        cafeSeleccionado = repositorio.obtenerCafePorId(id)
        vista.mostrarInformacionCafe(
            cafeSeleccionado.nombre,
            cafeSeleccionado.descripcion,
            cafeSeleccionado.precio,
            cafeSeleccionado.stock
        )
    }

    override fun calcularTotal(cantidad: Int) {
        if (cantidad > cafeSeleccionado.stock) {
            vista.mostrarError("Stock insuficiente. Máximo: ${cafeSeleccionado.stock}")
            vista.mostrarTotal("$0.00", true)
        } else {
            val total = cafeSeleccionado.precio * cantidad
            vista.ocultarError()
            vista.mostrarTotal("$${String.format("%.2f", total)}", false)
        }
    }
}