package com.example.restaurant.model

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        if (cantidad <= 0) {
            return 0
        }
        return itemMenu.precio * cantidad
    }
}