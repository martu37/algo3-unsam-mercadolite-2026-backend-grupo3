package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Shipment
import org.springframework.stereotype.Repository

@Repository
class ShipmentRepository: BaseRepository<Shipment>() {
    override fun filterMatches(text: String): List<Shipment> {
        val clients = this.entities.filter { it.client.lowercase().contains(text.trim().lowercase()) }
        return clients.ifEmpty { searchByTrackingNumber(text)
        }
    }

    fun searchByTrackingNumber(text: String): List<Shipment> =
        this.entities.filter { it.trackingNumber.lowercase().contains(text.trim().lowercase()) }
}