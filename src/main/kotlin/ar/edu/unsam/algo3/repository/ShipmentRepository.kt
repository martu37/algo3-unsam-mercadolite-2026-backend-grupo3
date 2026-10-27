package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.Shipment
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
class ShipmentRepository {
    private val shipments = mutableListOf<Shipment>()

    fun addShipment(id: String, client: String, destination: String, status: String, carrier: Carrier, dateArrived: LocalDate) {
        this.setShipment(Shipment(id, client, destination, status, carrier, dateArrived))
    }

    fun setShipment(shipment: Shipment) {
        shipment.validate()
        val index = this.shipments.indexOfFirst { shipment.id == it.id }
        if (index >= 0) {
            this.shipments[index] = shipment
        } else {
            this.shipments.add(shipment)
        }
    }

    fun getShipment(id: String): Shipment? {
        return this.shipments.find { it.id == id }
    }

    fun deleteShipment(id: String) {
        this.shipments.removeIf { it.id == id }
    }

    fun searchShipment (substring: String?): List<Shipment> {
        if (substring === null) return this.shipments

        val resultsById = searchById(substring)

        return resultsById.ifEmpty { 
            searchByClient(substring) 
        }
    }

    fun searchById (substring: String): List<Shipment> = this.shipments.filter { it.id.lowercase().contains(substring.lowercase()) }

    fun searchByClient (substring: String): List<Shipment> = this.shipments.filter { it.client.lowercase().contains(substring.lowercase()) }
}