package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.dto.DashboardDTO
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.stereotype.Service
import java.time.LocalDate
import ar.edu.unsam.algo3.dto.toDelayedDTO
import ar.edu.unsam.algo3.dto.toUpcomingDTO

@Service
class DashboardService(
    val shipmentRepository: ShipmentRepository,
    ) {
    fun summary() : DashboardDTO {
        val today = LocalDate.now()
        val shipments = shipmentRepository.search()
        val inTransit = shipments.filter { it.isInTransit(today) }
        val delayed = shipments.filter { it.isDelayed(today) }

        return DashboardDTO().also { dto ->
            dto.pendingOrders = 0
            dto.inTransit = inTransit.size
            dto.deliveredToday = shipments.count { it.wasDeliveredOn(today) }
            dto.delayed = delayed.size
            dto.delayedShipments = delayed
                .sortedByDescending { it.daysDelayed(today) }
                .map { it.toDelayedDTO(today) }
            dto.upcomingDeliveries = inTransit
                .sortedBy { it.arrivalDate }
                .map { it.toUpcomingDTO() }
        }
    }
}