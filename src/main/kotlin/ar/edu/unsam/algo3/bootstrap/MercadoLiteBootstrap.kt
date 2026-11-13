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

    override fun afterPropertiesSet() {
        createCarriers()
        createOrders()
        createShipments()
    }

    fun createOrders() {
        listOf(
            order("Rocío Benítez", "Villa Crespo, CABA", "Av. Corrientes 5120", "Auriculares inalámbricos", "rocio", 1, 45000.0, 1),
            order("Emiliano Cabrera", "Godoy Cruz, Mendoza", "Av. San Martín 1340", "Cafetera express", "rocio", 2, 43000.0, 1),
            order("Florencia Ibáñez", "San Isidro, Bs. As.", "Av. Centenario 210", "Zapatillas running", "rocio", 3, 23000.0, 2),
            order("Gonzalo Ríos", "Rafaela, Santa Fe", "Bv. Santa Fe 455", "Monitor 27\"", "alma", 4, 12000.0, 1),
            order("Malena Ferreyra", "Posadas, Misiones", "Av. Mitre 1870", "Set de mate", "alma", 5, 4500.0, 3),
            order("Ignacio Peralta", "Río Cuarto, Córdoba", "Constitución 640", "Teclado mecánico", "pepe", 6, 50000.0, 1),
        ).forEach { orderRepository.add(it) }
    }

    fun createShipments() {
        val today = LocalDate.now()

        listOf(
            shipment(order("Martín Gutiérrez", "Palermo, CABA", "Av. Santa Fe 3200", "Notebook", "rocio", 7, 950000.0, 1), andreani, today.plusDays(2)),
            shipment(order("Lucía Fernández", "Rosario, Santa Fe", "Bv. Oroño 1450", "Smart TV 50\"", "alma", 8, 620000.0, 1), oca, today.plusDays(1)),
            shipment(order("Diego Sosa", "Córdoba, Córdoba", "Av. Colón 820", "Bicicleta rodado 29", "pepe", 9, 480000.0, 1), correoArgentino, today.minusDays(3)),
            delivered(order("Sofía Ramírez", "La Plata, Bs. As.", "Calle 7 1234", "Auriculares", "rocio", 10, 38000.0, 1), andreani, today.minusDays(2)),
            delivered(order("Julián Torres", "Mar del Plata, Bs. As.", "Av. Colón 2650", "Cafetera express", "alma", 11, 43000.0, 1), oca, today),
            shipment(order("Valentina Díaz", "Mendoza, Mendoza", "San Martín 1020", "Licuadora", "pepe", 12, 65000.0, 1), andreani, today.plusDays(3)),
            shipment(order("Nicolás Herrera", "S. M. de Tucumán, Tucumán", "24 de Septiembre 560", "Celular", "rocio", 13, 540000.0, 1), correoArgentino, today.minusDays(5)),
            shipment(order("Camila Acosta", "Neuquén, Neuquén", "Av. Argentina 340", "Campera de abrigo", "alma", 14, 120000.0, 1), urbano, today.plusDays(4)),
            delivered(order("Tomás Medina", "Salta, Salta", "Caseros 780", "Mochila", "pepe", 15, 55000.0, 1), oca, today.minusDays(1)),
            shipment(order("Agustina Rojas", "Bahía Blanca, Bs. As.", "Alsina 215", "Zapatillas", "rocio", 16, 98000.0, 1), urbano, today.plusDays(1)),
            shipment(order("Julián Pereyra", "Santa Fe, Santa Fe", "Bv. Gálvez 1830", "Monitor 24\"", "alma", 17, 210000.0, 1), andreani, today.minusDays(1)),
            delivered(order("Paula Giménez", "Corrientes, Corrientes", "Junín 1150", "Set de ollas", "pepe", 18, 87000.0, 1), correoArgentino, today.minusDays(3)),
            shipment(order("Sofía Ledesma", "San Juan, San Juan", "Av. Libertador 950", "Teclado", "rocio", 19, 35000.0, 1), oca, today.minusDays(1)),
            shipment(order("Lautaro Vega", "Resistencia, Chaco", "Av. Sarmiento 600", "Parlante bluetooth", "alma", 20, 75000.0, 1), urbano, today.plusDays(6)),
        ).forEach { shipmentRepository.add(it) }
    }

    private fun shipment(order: Order, carrier: Carrier, arrivalDate: LocalDate): Shipment {
        order.date = arrivalDate.minusDays(5)
        orderRepository.add(order)
        order.ship()
        return Shipment(order).apply {
            this.carrier = carrier
            this.arrivalDate = arrivalDate
        }
    }

    private fun delivered(order: Order, carrier: Carrier, deliveredDate: LocalDate) =
        shipment(order, carrier, deliveredDate).apply {
            this.deliveredDate = deliveredDate
        }

    private fun order(
        customer: String,
        destination: String,
        address: String,
        product: String,
        userName: String,
        productId: Int,
        unitPrice: Double,
        quantity: Int,
    ) = Order().apply {
        this.customer = customer
        this.destination = destination
        this.address = address
        this.product = product
        this.userName = userName
        this.productId = productId
        this.unitPrice = unitPrice
        this.quantity = quantity
        this.email = "${userName}@mail.com"
        this.deliveryType = "Envío a domicilio"
    }
}
