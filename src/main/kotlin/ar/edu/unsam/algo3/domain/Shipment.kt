package ar.edu.unsam.algo3.domain

import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Shipment(val order: Order): Identifiable() {
    val trackingNumber: String
        get() = order.trackingNumber
    val customer: String
        get() = order.customer
    val destination: String
        get() = order.destination
    val address: String
        get() = order.address
    val product: String
        get() = order.product
    var carrier: Carrier? = null
    var arrivalDate: LocalDate = LocalDate.now()
    var deliveredDate: LocalDate? = null

    fun isDelivered() = deliveredDate != null

    fun isDelayed(today: LocalDate) = !isDelivered() && arrivalDate.isBefore(today)

    fun isInTransit(today: LocalDate) = !isDelivered() && !isDelayed(today)

    fun wasDeliveredOn(date: LocalDate) = deliveredDate == date

    fun daysDelayed(today: LocalDate): Long =
        if (isDelayed(today)) ChronoUnit.DAYS.between(arrivalDate, today) else 0


    fun currentStatus(): ShipmentStatus {
        val today = LocalDate.now()
        return when {
            isDelivered() -> ShipmentStatus.DELIVERED
            isDelayed(today) -> ShipmentStatus.DELAYED
            else -> ShipmentStatus.IN_TRANSIT
        }
    }

    fun deliver(date: LocalDate) {
        if(isDelivered()) {
            throw BusinessException("El envío ya fue entregado")
        }
        deliveredDate = date
    }

    fun validateFutureArrivalDate(today: LocalDate) {
        if (!arrivalDate.isAfter(today)) {
            throw BusinessException("La fecha estimada de entrega debe ser futura")
        }
    }

    override fun validate() {
        if (carrier == null){
            throw BusinessException("Se debe asignar un transportista")
        }
    }

    override fun matchesSearchQuery(query: String): Boolean =
        customer.lowercase().contains(query.trim().lowercase()) || trackingNumber.lowercase().contains(query.trim().lowercase())

    override fun matchesStatus(status: Enum<*>?): Boolean =
        currentStatus() == status || status == null
}