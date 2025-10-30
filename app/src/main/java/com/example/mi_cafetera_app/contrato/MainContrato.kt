package com.example.mi_cafetera_app.contrato

interface MainContrato {
    interface Vista {
        fun mostrarVariedades(nombres: List<String>)
        fun navegarADetalle(idCafe: Int)
    }

    interface Presentador {
        fun cargarVariedades()
        fun seleccionarCafe(posicion: Int)
        fun verDetalles()
    }
}