package cl.iplacex.calculopagoliquido

abstract class Trabajador(val nombre: String, val sueldoBruto: Double) {
    abstract fun calcularPagoLiquido(): Double
}