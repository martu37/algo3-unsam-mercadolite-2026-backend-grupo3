package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.Order
import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.domain.ShipmentStatus
import ar.edu.unsam.algo3.dto.ShipmentInputDTO
import ar.edu.unsam.algo3.dto.toShipment
import ar.edu.unsam.algo3.repository.CarrierRepository
import ar.edu.unsam.algo3.repository.OrderRepository
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.stereotype.Service
import org.uqbar.biblioteca.domain.NotFoundException
import java.time.LocalDate

@Service
class ShipmentService(
    val shipmentRepository: ShipmentRepository,
    val carrierRepository: CarrierRepository,
    val orderRepository: OrderRepository
) {
    fun shipmentById(id: Int): Shipment =
        shipmentRepository.findById(id)
            ?: throw NotFoundException("No se encontró el envío con id: $id")

    fun shipments(searchParam: String?): List<Shipment> =
        shipmentRepository.search(searchParam)

    fun create(data: ShipmentInputDTO): Shipment {
        val shipment = data.toShipment(orderById(data.orderId),carrierByID(data.carrierId))
        shipment.validate()
        shipment.validateFutureArrivalDate(LocalDate.now())
        shipment.order.ship()
        shipmentRepository.add(shipment)
        orderRepository.update(shipment.order)
        return shipment
    }

    private fun carrierByID(id: Int): Carrier =
        carrierRepository.findById(id)
            ?: throw NotFoundException("No se encontró el transportista de id: $id")

    fun deliver(id: Int): Shipment {
        val shipment = shipmentById(id)
        shipment.deliver(LocalDate.now())
        shipmentRepository.update(shipment)
        return shipment
    }

    fun update(id: Int, data: ShipmentInputDTO): Shipment {
        val shipment = shipmentById(id)
        val dateChanged = data.arrivalDate != shipment.arrivalDate
        shipment.carrier = carrierByID(data.carrierId)
        shipment.arrivalDate = data.arrivalDate
        if (dateChanged) {                                             
            shipment.validateFutureArrivalDate(LocalDate.now())         
        }                                                               
        shipmentRepository.update(shipment)
        return shipment
    }

    fun page(search: String?, status: ShipmentStatus?, page: Int, size: Int):
            List<Shipment> =
            shipmentRepository.findPage(search, status, LocalDate.now(), offset = (page - 1) * size, limit = size)

    fun totalPages(search: String?, status: ShipmentStatus?, size: Int): Int =
        maxOf(1, (shipmentRepository.count(search, status, LocalDate.now()) + size -1) / size)

    private fun orderById(id: Int): Order =
            orderRepository.findById(id)
                ?: throw NotFoundException("No se encontró el pedido de id: $id")


}