package ar.edu.unsam.algo3.domain

enum class ShipmentStatus(val description: String) {
    IN_TRANSIT("En camino"),
    DELAYED("Demorado"),
    DELIVERED("Entregado"),
}