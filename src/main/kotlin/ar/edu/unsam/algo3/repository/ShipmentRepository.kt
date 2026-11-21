package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.domain.ShipmentStatus
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class ShipmentRepository: BaseRepository<Shipment>() {
    fun countByStatus(status: ShipmentStatus, today: LocalDate): Int =
        entities.count { it.currentStatus() == status }

    fun countDeliveredOn(date: LocalDate): Int =
        entities.count { it.wasDeliveredOn(date) }

    fun count(search: String?, status: ShipmentStatus?, today: LocalDate): Int =
        matching(search, status, today).size

    private fun matching(search: String?, status: ShipmentStatus?, today: LocalDate): List<Shipment> =
        search(search).filter {status == null || it.currentStatus() == status }

    fun existsByCarrier(carrierId: Int): Boolean =
        entities.any { it.carrier?.id == carrierId }

    override fun search(text: String?, status: Enum<*>?): List<Shipment> {
        return super.search(text, status).sortedBy { it.arrivalDate }
    }
}