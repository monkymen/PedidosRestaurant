package cl.com.example.pedidosrestaurant.modelo

// Representa al plato que contiene la carta
class PlatoCarta(
    val nombrePlato: String,
    val precioTexto: String
) {
    fun obtenerPrecioEntero(): Int {
        val digitos = precioTexto.filter { it.isDigit() }
        return digitos.toIntOrNull() ?: 0
    }
}