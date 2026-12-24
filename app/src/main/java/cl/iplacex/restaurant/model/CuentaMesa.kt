package cl.iplacex.restaurant.model

/**
 * Gestiona los ítems de la mesa y calcula totales sin propina, propina (10%) y total final.
 */
class CuentaMesa(
    private val mesa: Int
) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val cantidadSegura = if (cantidad < 0) 0 else cantidad
        val existente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad = cantidadSegura
        } else {
            _items.add(ItemMesa(itemMenu, cantidadSegura))
        }
    }

    fun agregarItem(itemMesa: ItemMesa) {
        agregarItem(itemMesa.itemMenu, itemMesa.cantidad)
    }

    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }

    fun calcularPropina(): Int {
        if (!aceptaPropina) return 0
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}

