package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Shipment
import java.time.LocalDate

class DashboardDTO{
    var pendingOrders = 0
    var inTransit = 0
    var deliveredToday = 0
    var delayed = 0
    var delayedShipments: List<DelayedShipmentDTO> = listOf()
    var upcomingDeliveries: List<UpcomingDeliveryDTO> = listOf()
}

class DelayedShipmentDTO {
    var trackingNumber = ""
    var customer = ""
    var city = ""
    var daysDelayed = 0L
}

class UpcomingDeliveryDTO{
    var trackingNumber = ""
    var customer = ""
    var city = ""
    var estimatedDate: LocalDate = LocalDate.now()
}

fun Shipment.toDelayedDTO(today: LocalDate): DelayedShipmentDTO = DelayedShipmentDTO().also {
    it.trackingNumber = this.trackingNumber
    it.customer = this.client
    it.city = this.destination
    it.daysDelayed = this.daysDelayed(today)
}

fun Shipment.toUpcomingDTO(): UpcomingDeliveryDTO = UpcomingDeliveryDTO().also {
    it.trackingNumber = this.trackingNumber
    it.customer = this.client
    it.city = this.destination
    it.estimatedDate = this.arrivalDate
}

