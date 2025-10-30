package com.example.mi_cafetera_app.contrato

interface DetalleContrato {
    interface Vista {
        fun mostrarInformacionCafe(nombre: String, descripcion: String, precio: Double, stock: Int)
        fun mostrarError(mensaje: String)
        fun ocultarError()
        fun mostrarTotal(total: String, error: Boolean)
    }

    interface Presentador {
        fun cargarCafe(id: Int)
        fun calcularTotal(cantidad: Int)
    }
}