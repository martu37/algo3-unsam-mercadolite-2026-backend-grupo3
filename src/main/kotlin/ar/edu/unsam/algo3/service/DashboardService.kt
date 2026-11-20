package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.domain.ShipmentStatus
import ar.edu.unsam.algo3.dto.DashboardDTO
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.stereotype.Service
import java.time.LocalDate
import ar.edu.unsam.algo3.dto.toDelayedDTO
import ar.edu.unsam.algo3.dto.toUpcomingDTO
import ar.edu.unsam.algo3.repository.OrderRepository

class DashboardSummary(
    val date: LocalDate,
    val counters: Map<String, Int>,
    val delayedShipments: List<Shipment>,
    val upcomingDeliveries: List<Shipment>,
)

@Service
class DashboardService(
    val shipmentRepository: ShipmentRepository,
    val orderRepository: OrderRepository,
    ) {
    fun summary() : DashboardSummary {
        val today = LocalDate.now()

        return DashboardSummary(
            date = today,
            counters = mapOf(
                "pendingOrders" to orderRepository.search().count{ it.isPending() },
                "inTransit" to shipmentRepository.countByStatus(ShipmentStatus.IN_TRANSIT, today),
                "deliveredToday" to shipmentRepository.countDeliveredOn(today),
                "delayed" to shipmentRepository.countByStatus(ShipmentStatus.DELAYED, today)
            ),
            delayedShipments = shipmentRepository.findPage(status = ShipmentStatus.DELAYED, page = 1, size = MAX_LIST_ITEMS).content,
            upcomingDeliveries = shipmentRepository.findPage(status = ShipmentStatus.IN_TRANSIT, page = 1 , size = MAX_LIST_ITEMS).content
            )
        }

        companion object {
            const val MAX_LIST_ITEMS = 4
        }
    }