package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.service.DashboardSummary
import java.time.LocalDate

class DashboardDTO{
    var counters: Map<String, Int> = mapOf()
    var delayedShipments: List<DelayedShipmentDTO> = listOf()
    var upcomingDeliveries: List<UpcomingDeliveryDTO> = listOf()
}

fun DashboardSummary.toDTO(): DashboardDTO = DashboardDTO().also { dto ->
    dto.counters = this.counters
    dto.delayedShipments = this.delayedShipments.map { it.toDelayedDTO(this.date) }
    dto.upcomingDeliveries = this.upcomingDeliveries.map { it.toUpcomingDTO() }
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
    it.customer = this.customer
    it.city = this.destination
    it.daysDelayed = this.daysDelayed(today)
}

fun Shipment.toUpcomingDTO(): UpcomingDeliveryDTO = UpcomingDeliveryDTO().also {
    it.trackingNumber = this.trackingNumber
    it.customer = this.customer
    it.city = this.destination
    it.estimatedDate = this.arrivalDate
}

