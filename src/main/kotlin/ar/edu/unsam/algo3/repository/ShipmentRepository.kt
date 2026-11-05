package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Shipment
import org.springframework.stereotype.Repository

@Repository
class ShipmentRepository: BaseRepository<Shipment>() {
    override fun filterMatches(text: String): List<Shipment> {
        val clients = this.entities.filter { it.client.lowercase().contains(text.lowercase()) }
        return clients.ifEmpty { searchById(text)
        }
    }

    fun searchById (substring: String): List<Shipment> =
        this.entities.filter { it.trackingNumber.lowercase().contains(substring.lowercase()) }
}