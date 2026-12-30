package cl.com.example.pedidosrestaurant.modelo

// Hace relación a un plato de la carta con la cantidad que se pide en la mesa
class PedidoMesa(
    val plato: PlatoCarta,
    var cantidadPedida: Int
) {
    fun calcularSubtotal(): Int {
        val cantidadValida = if (cantidadPedida < 0) 0 else cantidadPedida
        return plato.obtenerPrecioEntero() * cantidadValida
    }
}