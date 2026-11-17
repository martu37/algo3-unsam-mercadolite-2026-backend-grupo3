package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Order
import java.time.LocalDate

data class OrderDTO(
    val id: Int,
    val trackingNumber: String,
    val customer: String,
    val destination: String,
    val address: String,
    val product: String,
    val status: String,
    val statusDescription: String,
    val userName: String,
    val productId: Int,
    val unitPrice: Double,
    val quantity: Int,
    val date: LocalDate,
    val total: Double,
    val thumbnail: String,
    val email: String,
    val phone: String,
    val deliveryType: String,
)

fun Order.toDTO() = OrderDTO(
    id = id,
    trackingNumber = trackingNumber,
    customer = customer,
    destination = destination,
    address = address,
    product = product,
    status = status.name,
    statusDescription = status.description,
    userName = userName,
    productId = productId,
    unitPrice = unitPrice,
    quantity = quantity,
    date = date,
    total = total(),
    thumbnail = thumbnail,
    email = email,
    phone = phone,
    deliveryType = deliveryType,
)

data class OrderInputDTO(
    val customer: String = "",
    val destination: String = "",
    val address: String = "",
    val product: String = "",
    val userName: String = "",
    val productId: Int = 0,
    val unitPrice: Double = 0.0,
    val quantity: Int = 0,
    val thumbnail: String = "",
    val email: String = "",
    val phone: String = "",
    val deliveryType: String = "",
)

fun OrderInputDTO.toOrder() = Order().also {
    it.customer = customer
    it.destination = destination
    it.address = address
    it.product = product
    it.userName = userName
    it.productId = productId
    it.unitPrice = unitPrice
    it.quantity = quantity
    it.thumbnail = thumbnail
    it.email = email
    it.phone = phone
    it.deliveryType = deliveryType
}