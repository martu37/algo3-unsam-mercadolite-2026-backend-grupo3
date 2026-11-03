package ar.edu.unsam.algo3.bootstrap

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.repository.CarrierRepository
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.beans.factory.InitializingBean
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class MercadoLiteBootstrap(
    val carrierRepository: CarrierRepository,
    val shipmentRepository: ShipmentRepository,
) : InitializingBean {

    private lateinit var andreani: Carrier
    private lateinit var oca: Carrier
    private lateinit var correoArgentino: Carrier
    private lateinit var urbano: Carrier

    fun createCarriers(){
        andreani = Carrier(id = 0, name = "Andreani", phone = "0810-122-1112", coverage = "Nacional")
        oca = Carrier(id = 0, name = "OCA", phone = "0810-999-6222", coverage = "Nacional")
        correoArgentino = Carrier(id = 0, name = "Correo Argentino", phone = "0800-267-7287", coverage = "Nacional")
        urbano = Carrier(id = 0, name = "Urbano", phone = "011-4000-1000", coverage = "AMBA y Litoral")

        listOf(
            andreani,
            oca,
            correoArgentino,
            urbano,
            Carrier(
                id = 0,
                name = "Cruz del Sur",
                phone = "0810-222-2789",
                coverage = "Patagonia",
                carrierStatus = CarrierStatus.INACTIVE,
            ),
        ).forEach { carrierRepository.add(it) }
    }

    fun createShipments() {
        val today = LocalDate.now()

        listOf(
            shipment("AR-100234", "Martín Gutiérrez", "Palermo, CABA", andreani, today.plusDays(2)),
            shipment("AR-100235", "Lucía Fernández", "Rosario, Santa Fe", oca, today.plusDays(1)),
            shipment("AR-100236", "Diego Sosa", "Córdoba, Córdoba", correoArgentino, today.minusDays(3)),
            delivered("AR-100237", "Sofía Ramírez", "La Plata, Bs. As.", andreani, today.minusDays(2)),
            delivered("AR-100238", "Julián Torres", "Mar del Plata, Bs. As.", oca, today),
            shipment("AR-100239", "Valentina Díaz", "Mendoza, Mendoza", andreani, today.plusDays(3)),
            shipment("AR-100240", "Nicolás Herrera", "S. M. de Tucumán, Tucumán", correoArgentino, today.minusDays(5)),
            shipment("AR-100241", "Camila Acosta", "Neuquén, Neuquén", urbano, today.plusDays(4)),
            delivered("AR-100242", "Tomás Medina", "Salta, Salta", oca, today.minusDays(1)),
            shipment("AR-100243", "Agustina Rojas", "Bahía Blanca, Bs. As.", urbano, today.plusDays(1)),
            shipment("AR-100244", "Julián Pereyra", "Santa Fe, Santa Fe", andreani, today.minusDays(1)),
            delivered("AR-100245", "Paula Giménez", "Corrientes, Corrientes", correoArgentino, today.minusDays(3)),
            shipment("AR-100246", "Sofía Ledesma", "San Juan, San Juan", oca, today.minusDays(1)),
            shipment("AR-100247", "Lautaro Vega", "Resistencia, Chaco", urbano, today.plusDays(6)),
        ).forEach { shipmentRepository.add(it) }
    }

    override fun afterPropertiesSet() {
        createCarriers()
        createShipments()
    }

    private fun shipment(
        id: String,
        client: String,
        destination: String,
        carrier: Carrier,
        arrivalDate: LocalDate,
    ) = Shipment().apply {
        this.id = id
        this.client = client
        this.destination = destination
        this.carrier = carrier
        this.arrivalDate = arrivalDate
    }

    private fun delivered(
        id: String,
        client: String,
        destination: String,
        carrier: Carrier,
        deliveredDate: LocalDate,
    ) = shipment(id, client, destination, carrier, deliveredDate).apply {
        this.deliveredDate = deliveredDate
    }
}