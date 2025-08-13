package cl.iplacex.calculopagoliquido

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import kotlin.system.exitProcess

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnHonorarios = findViewById<Button>(R.id.btnHonorarios)
        val btnContrato = findViewById<Button>(R.id.btnContrato)
        val btnSalir = findViewById<Button>(R.id.btnSalir) // ← Botón de salir

        btnHonorarios.setOnClickListener {
            val intent = Intent(this, HonorariosActivity::class.java)
            startActivity(intent)
        }

        btnContrato.setOnClickListener {
            val intent = Intent(this, ContratoActivity::class.java)
            startActivity(intent)
        }

        btnSalir.setOnClickListener {
            finish()
            exitProcess(0)
        }
    }
}