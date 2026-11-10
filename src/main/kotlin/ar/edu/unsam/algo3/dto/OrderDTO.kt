package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Order

data class OrderDTO(
    val id: Int,
    val trackingNumber: String,
    val customer: String,
    val destination: String,
    val product: String,
    val status: String,
    val statusDescription: String,
)

fun Order.toDTO() = OrderDTO(
    id = id,
    trackingNumber = trackingNumber,
    customer = customer,
    destination = destination,
    product = product,
    status = status.name,
    statusDescription = status.description,
)

data class OrderInputDTO(
    val customer: String = "",
    val destination: String = "",
    val product: String = "",
)

fun OrderInputDTO.toOrder() = Order().also {
    it.customer = customer
    it.destination = destination
    it.product = product
}