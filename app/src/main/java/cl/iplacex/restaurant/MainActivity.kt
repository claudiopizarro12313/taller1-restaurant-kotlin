package cl.iplacex.restaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import cl.iplacex.restaurant.model.CuentaMesa
import cl.iplacex.restaurant.model.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var cuentaMesa: CuentaMesa
    private lateinit var pastelMenu: ItemMenu
    private lateinit var cazuelaMenu: ItemMenu

    private lateinit var etCantPastel: EditText
    private lateinit var etCantCazuela: EditText
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalComida: TextView
    private lateinit var swPropina: Switch
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView

    private val formatoCLP: NumberFormat = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        maximumFractionDigits = 0
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        pastelMenu = ItemMenu("Pastel de Choclo", "12000")
        cazuelaMenu = ItemMenu("Cazuela", "10000")
        cuentaMesa = CuentaMesa(mesa = 1)

        etCantPastel = findViewById(R.id.etCantPastel)
        etCantCazuela = findViewById(R.id.etCantCazuela)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalComida = findViewById(R.id.tvTotalComida)
        swPropina = findViewById(R.id.swPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarCuenta()
            }
            override fun afterTextChanged(s: Editable?) = Unit
        }

        etCantPastel.addTextChangedListener(watcher)
        etCantCazuela.addTextChangedListener(watcher)

        swPropina.setOnCheckedChangeListener { _, isChecked ->
            cuentaMesa.aceptaPropina = isChecked
            actualizarCuenta()
        }

        actualizarCuenta()
    }

    private fun actualizarCuenta() {
        val cantPastel = etCantPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantCazuela.text.toString().toIntOrNull() ?: 0

        cuentaMesa.agregarItem(pastelMenu, cantPastel)
        cuentaMesa.agregarItem(cazuelaMenu, cantCazuela)

        val subtotalPastel = pastelMenu.precioEntero() * cantPastel
        val subtotalCazuela = cazuelaMenu.precioEntero() * cantCazuela

        tvSubtotalPastel.text = formatoCLP.format(subtotalPastel)
        tvSubtotalCazuela.text = formatoCLP.format(subtotalCazuela)
        tvTotalComida.text = formatoCLP.format(cuentaMesa.calcularTotalSinPropina())
        tvMontoPropina.text = formatoCLP.format(cuentaMesa.calcularPropina())
        tvTotalFinal.text = formatoCLP.format(cuentaMesa.calcularTotalConPropina())
    }
}
