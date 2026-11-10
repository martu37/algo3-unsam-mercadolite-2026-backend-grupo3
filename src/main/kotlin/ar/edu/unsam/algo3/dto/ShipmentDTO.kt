package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.Shipment
import java.time.LocalDate

data class ShipmentDTO(
    val id: Int,
    val trackingNumber: String,
    val client: String,
    val destination: String,
    val status: String,
    val carrierName: String?,
    val arrivalDate: LocalDate?,
    val address: String,
    val product: String,
    val carrierId: Int?,
    val deliveredDate: LocalDate?,
)

fun Shipment.toDTO() = ShipmentDTO(
    id= id,
    trackingNumber = trackingNumber,
    client = client,
    destination = destination,
    status = currentStatus(LocalDate.now()).description,
    carrierName = carrier?.name,
    arrivalDate = arrivalDate,
    address = address,
    product = product,
    carrierId = carrier?.id,
    deliveredDate = deliveredDate,
)

data class ShipmentInputDTO(
    val client: String = "",
    val destination: String = "",
    val carrierId: Int = 0,
    val arrivalDate: LocalDate = LocalDate.now(),
    val orderId: Int = 0,
    val address: String = "",
    val product: String = "",
)

fun ShipmentInputDTO.toShipment(carrier: Carrier)= Shipment().also {
    it.client = this.client
    it.destination = this.destination
    it.carrier = carrier
    it.arrivalDate = this.arrivalDate
    it.address = this.address
    it.product = this.product
}

class ShipmentPageDTO(
    val items: List<ShipmentDTO>,
    val page: Int,
    val totalPages: Int,
)