package cl.iplacex.calculopagoliquido

class TrabajadorContrato(nombre: String, sueldoBruto: Double) : Trabajador(nombre, sueldoBruto) {
    override fun calcularPagoLiquido(): Double {
        return sueldoBruto * 0.80 // 20% de retención
    }
}