package cl.iplacex.calculopagoliquido

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContratoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contrato)

        val etBruto = findViewById<EditText>(R.id.editTextBruto)
        val btnCalcular = findViewById<Button>(R.id.buttonCalcular)
        val tvResultado = findViewById<TextView>(R.id.textViewResultado)
        val btnVolver = findViewById<Button>(R.id.buttonVolver)

        btnCalcular.setOnClickListener {
            val brutoStr = etBruto.text.toString()
            val bruto = brutoStr.toDoubleOrNull()

            if (bruto != null && bruto > 0) {
                val trabajador = TrabajadorContrato("Empleado", bruto)
                val liquido = trabajador.calcularPagoLiquido()
                tvResultado.text = "Pago Líquido: \$${"%,.0f".format(liquido)}"
            } else {
                tvResultado.text = "Ingrese un sueldo válido"
            }
        }

        btnVolver.setOnClickListener {
            finish()
        }
    }
}