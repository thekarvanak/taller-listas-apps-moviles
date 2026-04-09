package com.example.tallerlistas

import androidx.annotation.DrawableRes

data class Producto(
    val nombre: String,
    val precio: String,
    val tipo: String
)

object ProductoRepository {
    val listaProductos: MutableList<Producto> = mutableListOf()

    fun agregarProducto(nombre: String, precio: String, tipo: String) {
        listaProductos.add(
            Producto(
                nombre = nombre.trim(),
                precio = precio.trim(),
                tipo = tipo
            )
        )
    }
}

@DrawableRes
fun iconoPorTipo(tipo: String): Int {
    return when (tipo) {
        "Tecnología" -> R.drawable.ic_tipo_tecnologia
        "Ropa" -> R.drawable.ic_tipo_ropa
        "Alimentos" -> R.drawable.ic_tipo_alimentos
        "Hogar" -> R.drawable.ic_tipo_hogar
        else -> R.drawable.ic_tipo_hogar
    }
}

