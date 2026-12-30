package cl.com.example.pedidosrestaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import cl.com.example.pedidosrestaurant.modelo.CuentaMesa
import cl.com.example.pedidosrestaurant.modelo.PedidoMesa
import cl.com.example.pedidosrestaurant.modelo.PlatoCarta
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvMontoComida: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvMontoTotal: TextView
    private lateinit var switchPropina: Switch

    private val pastelDeChoclo = PlatoCarta(nombrePlato = "Pastel de Choclo", precioTexto = "12000")
    private val cazuela = PlatoCarta(nombrePlato = "Cazuela", precioTexto = "10000")
    private val cuentaMesa = CuentaMesa(numeroMesa = 1)

    private val formatoPesosChilenos: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvMontoComida = findViewById(R.id.tvMontoComida)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvMontoTotal = findViewById(R.id.tvMontoTotal)
        switchPropina = findViewById(R.id.switchPropina)

        cuentaMesa.agregarPedido(PedidoMesa(pastelDeChoclo, 0))
        cuentaMesa.agregarPedido(PedidoMesa(cazuela, 0))
        cuentaMesa.aceptaPropina = switchPropina.isChecked

        configurarEventos()
        actualizarCuentaYPantalla()
    }

    private fun configurarEventos() {
        val watcherCantidades = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCuentaYPantalla()
            }

            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantidadPastel.addTextChangedListener(watcherCantidades)
        etCantidadCazuela.addTextChangedListener(watcherCantidades)

        switchPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarCuentaYPantalla()
        }
    }

    private fun actualizarCuentaYPantalla() {
        val cantidadPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantidadCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

        val pedidoPastel = PedidoMesa(pastelDeChoclo, cantidadPastel)
        val pedidoCazuela = PedidoMesa(cazuela, cantidadCazuela)

        cuentaMesa.agregarPedido(pedidoPastel)
        cuentaMesa.agregarPedido(pedidoCazuela)

        tvSubtotalPastel.text = formatoPesosChilenos.format(pedidoPastel.calcularSubtotal())
        tvSubtotalCazuela.text = formatoPesosChilenos.format(pedidoCazuela.calcularSubtotal())

        tvMontoComida.text = formatoPesosChilenos.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoPesosChilenos.format(cuentaMesa.calcularPropina())
        tvMontoTotal.text = formatoPesosChilenos.format(cuentaMesa.calcularTotalConPropina())
    }
}
