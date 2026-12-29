package com.example.restaurant.model

class CuentaMesa(
    val mesa: Int
) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        agregarItem(ItemMesa(itemMenu, cantidad))
    }

    fun agregarItem(itemMesa: ItemMesa) {
        var encontrado = false
        for (i in 0 until _items.size) {
            if (_items[i].itemMenu.nombre == itemMesa.itemMenu.nombre) {
                _items[i].cantidad = itemMesa.cantidad
                encontrado = true
            }
        }
        if (!encontrado) {
            _items.add(itemMesa)
        }
    }

    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total += item.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int {
        if (!aceptaPropina) {
            return 0
        }
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}