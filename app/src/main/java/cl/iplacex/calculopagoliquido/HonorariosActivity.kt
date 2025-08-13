// app/src/main/java/cl/iplacex/calculopagoliquido/HonorariosActivity.kt
// Pantalla para el cálculo de honorarios usando Jetpack Compose

package cl.iplacex.calculopagoliquido

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight

class HonorariosActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculoHonorariosUI()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculoHonorariosUI() {
    var monto by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }
    val activity = LocalContext.current as? Activity

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Cálculo Pago Líquido - Honorarios",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1976D2)
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Sueldo Bruto") },
            placeholder = { Text("Ej: 1000000") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            val bruto = monto.toDoubleOrNull()
            if (bruto != null && bruto > 0) {
                val trabajador = TrabajadorHonorarios("Empleado", bruto)
                val liquido = trabajador.calcularPagoLiquido()
                resultado = "Pago Líquido: \$${"%,.0f".format(liquido)}"
            } else {
                resultado = "Ingrese un monto válido"
            }
        }) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = resultado,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { activity?.finish() },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
        ) {
            Text("Volver al Menú")
        }
    }
}
