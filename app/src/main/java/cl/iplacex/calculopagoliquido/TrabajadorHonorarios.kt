package cl.iplacex.calculopagoliquido

class TrabajadorHonorarios(nombre: String, sueldoBruto: Double) : Trabajador(nombre, sueldoBruto) {
    override fun calcularPagoLiquido(): Double {
        return sueldoBruto * 0.87 // 13% de retención
    }
}