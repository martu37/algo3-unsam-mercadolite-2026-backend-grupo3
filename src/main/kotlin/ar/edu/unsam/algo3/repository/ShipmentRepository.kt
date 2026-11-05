package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Shipment
import org.springframework.stereotype.Repository

@Repository
class ShipmentRepository: BaseRepository<Shipment>() {
    private var nextId = 1

    override fun add(entity: Shipment) {
        if (entity.id == 0){
            entity.id = nextId++
        }
        super.add(entity)
    }

    override fun searchByName(text: String): List<Shipment> {
        val clients = this.entities.filter { it.client.lowercase().contains(text.trim().lowercase()) }
        return clients.ifEmpty { searchByTrackingNumber(text)
        }
    }

    fun searchByTrackingNumber(text: String): List<Shipment> =
        this.entities.filter { it.client.lowercase().contains(text.trim().lowercase()) }
}