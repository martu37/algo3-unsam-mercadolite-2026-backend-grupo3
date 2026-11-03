package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.Shipment
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class ShipmentRepository: BaseRepository<Shipment, String>() {
    override fun searchByName(text: String): List<Shipment> {
        val clients = this.entities.filter { it.client.lowercase().contains(text.lowercase()) }

        return clients.ifEmpty {
            searchById(text)
        }
    }

    fun searchById (substring: String): List<Shipment> = this.entities.filter { it.id.lowercase().contains(substring.lowercase()) }
}