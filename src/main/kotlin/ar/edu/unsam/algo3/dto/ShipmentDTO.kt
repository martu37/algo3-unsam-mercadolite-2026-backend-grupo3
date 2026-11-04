package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.Shipment
import java.time.LocalDate

data class ShipmentDTO(
    val trackingNumber: String,
    val client: String,
    val destination: String,
    val status: String,
    val carrierName: String?,
    val arrivalDate: LocalDate?,
)

fun Shipment.toDTO() = ShipmentDTO(trackingNumber = trackingNumber, client = client, destination = destination, status = currentStatus(LocalDate.now()).description, carrierName = carrier?.name, arrivalDate = arrivalDate)