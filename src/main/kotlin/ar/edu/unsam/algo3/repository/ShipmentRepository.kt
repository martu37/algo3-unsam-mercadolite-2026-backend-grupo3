package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.domain.ShipmentStatus
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class ShipmentRepository: BaseRepository<Shipment>() {
    override fun filterMatches(text: String): List<Shipment> {
        val clients = this.entities.filter { it.client.lowercase().contains(text.trim().lowercase()) }
        return clients.ifEmpty { searchByTrackingNumber(text)
        }
    }

    fun searchByTrackingNumber(text: String): List<Shipment> =
        this.entities.filter { it.trackingNumber.lowercase().contains(text.trim().lowercase()) }

    fun findByStatus(
        status: ShipmentStatus,
        today: LocalDate,
        offset: Int = 0,
        limit: Int = Int.MAX_VALUE,
    ): List<Shipment> =
        entities
            .filter { it.currentStatus(today) == status }
            .sortedBy { it.arrivalDate }
            .drop(offset)
            .take(limit)

    fun countByStatus(status: ShipmentStatus, today: LocalDate): Int =
        entities.count { it.currentStatus(today) == status }

    fun countDeliveredOn(date: LocalDate): Int =
        entities.count { it.wasDeliveredOn(date) }

}