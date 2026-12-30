package cl.com.example.pedidosrestaurant.modelo

// Guarda el pedido de la mesa y calcula el total con y sin propina
class CuentaMesa(
    val numeroMesa: Int
) {
    private val pedidos: MutableList<PedidoMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    fun agregarPedido(plato: PlatoCarta, cantidad: Int) {
        val existente = pedidos.find { it.plato.nombrePlato == plato.nombrePlato }
        if (existente != null) {
            existente.cantidadPedida = cantidad
        } else {
            pedidos.add(PedidoMesa(plato = plato, cantidadPedida = cantidad))
        }
    }

    fun agregarPedido(pedido: PedidoMesa) {
        val existente = pedidos.find { it.plato.nombrePlato == pedido.plato.nombrePlato }
        if (existente != null) {
            existente.cantidadPedida = pedido.cantidadPedida
        } else {
            pedidos.add(pedido)
        }
    }

    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (pedido in pedidos) {
            total += pedido.calcularSubtotal()
        }
        return total
    }

    fun calcularPropina(): Int {
        if (!aceptaPropina) return 0
        return (calcularTotalSinPropina() * 0.10).toInt()
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}