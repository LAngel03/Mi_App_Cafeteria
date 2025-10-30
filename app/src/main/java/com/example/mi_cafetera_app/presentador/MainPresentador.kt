package com.example.mi_cafetera_app.presentador

import com.example.mi_cafetera_app.contrato.MainContrato
import com.example.mi_cafetera_app.modelo.RepositorioCafe

class MainPresentador(private val vista: MainContrato.Vista) : MainContrato.Presentador {

    private val repositorio = RepositorioCafe()
    private var cafeSeleccionadoId: Int = -1

    override fun cargarVariedades() {
        val cafes = repositorio.obtenerVariedadesDeCafe()
        val nombres = cafes.map { it.nombre }
        vista.mostrarVariedades(nombres)

        if (cafes.isNotEmpty()) {
            cafeSeleccionadoId = cafes[0].id
        }
    }

    override fun seleccionarCafe(posicion: Int) {
        val cafes = repositorio.obtenerVariedadesDeCafe()
        cafeSeleccionadoId = cafes[posicion].id
    }

    override fun verDetalles() {
        if (cafeSeleccionadoId != -1) {
            vista.navegarADetalle(cafeSeleccionadoId)
        }
    }
}