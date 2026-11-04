package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.repository.Identifiable
import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class Shipment(override var id: Int): Identifiable {
    var trackingNumber: String = ""
    var client: String=""
    var destination: String=""
    var carrier:Carrier?=null
    var arrivalDate: LocalDate = LocalDate.now()
    var deliveredDate: LocalDate? = null
    var status: ShipmentStatus? = null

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

    override fun validate() {
        if (trackingNumber.isBlank()){
            throw BusinessException("El N° de envío no debe ser vacio")
        }
        if (client.isBlank()){
            throw BusinessException("Se necesita un nombre de cleinte")
        }
        if (destination.isBlank()){
            throw BusinessException("Se necesita un destino")
        }
        if (carrier == null){
            throw BusinessException("Se debe asignar un transportista")
        }
    }
}