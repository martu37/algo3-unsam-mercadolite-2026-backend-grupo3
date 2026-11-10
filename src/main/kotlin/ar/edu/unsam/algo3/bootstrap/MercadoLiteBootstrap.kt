package ar.edu.unsam.algo3.bootstrap

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import ar.edu.unsam.algo3.domain.Order
import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.repository.CarrierRepository
import ar.edu.unsam.algo3.repository.OrderRepository
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.beans.factory.InitializingBean
import org.springframework.stereotype.Component
import java.time.LocalDate

@Component
class MercadoLiteBootstrap(
    val carrierRepository: CarrierRepository,
    val shipmentRepository: ShipmentRepository,
    val orderRepository: OrderRepository,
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
            shipment("Martín Gutiérrez", "Palermo, CABA", andreani, today.plusDays(2)),
            shipment("Lucía Fernández", "Rosario, Santa Fe", oca, today.plusDays(1)),
            shipment("Diego Sosa", "Córdoba, Córdoba", correoArgentino, today.minusDays(3)),
            delivered("Sofía Ramírez", "La Plata, Bs. As.", andreani, today.minusDays(2)),
            delivered("Julián Torres", "Mar del Plata, Bs. As.", oca, today),
            shipment("Valentina Díaz", "Mendoza, Mendoza", andreani, today.plusDays(3)),
            shipment("Nicolás Herrera", "S. M. de Tucumán, Tucumán", correoArgentino, today.minusDays(5)),
            shipment("Camila Acosta", "Neuquén, Neuquén", urbano, today.plusDays(4)),
            delivered("Tomás Medina", "Salta, Salta", oca, today.minusDays(1)),
            shipment("Agustina Rojas", "Bahía Blanca, Bs. As.", urbano, today.plusDays(1)),
            shipment("Julián Pereyra", "Santa Fe, Santa Fe", andreani, today.minusDays(1)),
            delivered("Paula Giménez", "Corrientes, Corrientes", correoArgentino, today.minusDays(3)),
            shipment("Sofía Ledesma", "San Juan, San Juan", oca, today.minusDays(1)),
            shipment( "Lautaro Vega", "Resistencia, Chaco", urbano, today.plusDays(6)),
        ).forEach { shipmentRepository.add(it) }
    }

    override fun afterPropertiesSet() {
        createCarriers()
        createShipments()
        createOrders()
    }

    private fun shipment(
        client: String,
        destination: String,
        carrier: Carrier,
        arrivalDate: LocalDate,
    ) = Shipment().apply {
        this.client = client
        this.destination = destination
        this.carrier = carrier
        this.arrivalDate = arrivalDate
    }

    private fun delivered(
        client: String,
        destination: String,
        carrier: Carrier,
        deliveredDate: LocalDate,
    ) = shipment(client, destination, carrier, deliveredDate).apply {
        this.deliveredDate = deliveredDate
    }

    fun createOrders() {
        listOf(
            order("Rocío Benítez", "Villa Crespo, CABA", "Auriculares inalámbricos", "rocio", 1, 45000.0, 1),
            order("Emiliano Cabrera", "Godoy Cruz, Mendoza", "Cafetera express", "rocio", 2, 43000.0, 1),
            order("Florencia Ibáñez", "San Isidro, Bs. As.", "Zapatillas running", "rocio", 3, 23000.0, 2),
            order( "Gonzalo Ríos", "Rafaela, Santa Fe", "Monitor 27\"", "alma", 4, 12000.0, 1),
            order( "Malena Ferreyra", "Posadas, Misiones", "Set de mate", "alma", 5, 4500.0,3),
            order( "Ignacio Peralta", "Río Cuarto, Córdoba", "Teclado mecánico", "pepe", 6, 50000.0, 1),

        ).forEach { orderRepository.add(it) }
    }

    private fun order(
        customer: String,
        destination: String,
        product: String,
        userName: String,
        productId: Int,
        unitPrice: Double,
        quantity: Int,
    ) = Order().apply {
        this.customer = customer
        this.destination = destination
        this.product = product
        this.userName = userName
        this.productId = productId
        this.unitPrice = unitPrice
        this.quantity = quantity
        this.email = "${userName}@mail.com"
        this.deliveryType = "Envío a domicilio"
    }
}