package cl.iplacex.restaurant.model

/**
 * Asocia un platillo del menú con la cantidad solicitada en la mesa.
 */
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val cantidadSegura = if (cantidad < 0) 0 else cantidad
        return itemMenu.precioEntero() * cantidadSegura
    }
}
