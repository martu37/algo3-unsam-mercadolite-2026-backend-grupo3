package ar.edu.unsam.algo3.domain

enum class EstadoEnvio(val descripcion: String) {
    EN_CAMINO("En camino"),
    DEMORADO("Demorado"),
    ENTREGADO("Entregado"),
}