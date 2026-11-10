package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.repository.Identifiable
import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Shipment(override var id: Int = 0): Identifiable {
    var trackingNumber: String = ""
    var client: String=""
    var destination: String=""
    var address: String=""
    var product: String=""
    var carrier:Carrier?=null
    var arrivalDate: LocalDate = LocalDate.now()
    var deliveredDate: LocalDate? = null

    fun isDelivered() = deliveredDate != null

    fun isDelayed(today: LocalDate) = !isDelivered() && arrivalDate.isBefore(today)

    fun isInTransit(today: LocalDate) = !isDelivered() && !isDelayed(today)

    fun wasDeliveredOn(date: LocalDate) = deliveredDate == date

    fun daysDelayed(today: LocalDate): Long =
        if (isDelayed(today)) ChronoUnit.DAYS.between(arrivalDate, today) else 0


    fun currentStatus(today: LocalDate) = when {
        isDelivered() -> ShipmentStatus.DELIVERED
        isDelayed(today) -> ShipmentStatus.DELAYED
        else -> ShipmentStatus.IN_TRANSIT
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
        if (trackingNumber.isBlank()) {
            throw BusinessException("Se necesita el numero de pedido")
        }
        if (client.isBlank()){
            throw BusinessException("Se necesita un nombre de cliente")
        }
        if (destination.isBlank()){
            throw BusinessException("Se necesita un destino")
        }
        if (carrier == null){
            throw BusinessException("Se debe asignar un transportista")
        }
        if (address.isBlank()){
            throw BusinessException("Se debe asignar una direccion")
        }
        if (product.isBlank()){
            throw BusinessException("Se necesita un producto")
        }
    }
}