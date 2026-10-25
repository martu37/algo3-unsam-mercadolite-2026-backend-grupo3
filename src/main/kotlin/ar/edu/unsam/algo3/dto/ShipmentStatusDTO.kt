package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.ShipmentStatus

data class EstadoDTO(val value: String, val description: String)

fun ShipmentStatus.toDTO() = EstadoDTO(value = name, description = description)