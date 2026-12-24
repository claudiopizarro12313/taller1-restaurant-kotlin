package cl.iplacex.restaurant.model

class ItemMenu(
    val nombre: String,
    val precio: String
) {
    fun precioEntero(): Int {
        return precio.filter { it.isDigit() }.toIntOrNull() ?: 0
    }
}
