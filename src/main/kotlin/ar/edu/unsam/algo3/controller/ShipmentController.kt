package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.dto.ShipmentDTO
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.uqbar.biblioteca.domain.NotFoundException

@RestController
class ShipmentController(private val shipmentRepository: ShipmentRepository){

    @GetMapping("/envios")
    fun getShipments(@RequestParam(value = "searchParam", required = false) searchParam: String?): List<ShipmentDTO> {
        return this.shipmentRepository.searchShipment(searchParam).map { it.toDTO() }
    }

    @GetMapping("/envios/{id}")
    fun getShipmentById(@PathVariable id:String): ShipmentDTO {
        return getShipment(id).toDTO()
    }

    @PostMapping("/envios")
    fun createShipment(@RequestBody shipment: Shipment): Shipment {
        this.shipmentRepository.setShipment(shipment)
        return shipment
    }

    private fun getShipment(shipmentId: String): Shipment {
        val shipment: Shipment? = this.shipmentRepository.getShipment(shipmentId)
        if (shipment == null) {
            throw NotFoundException("No existe el libro con el identificador $shipmentId")
        }
        return shipment
    }

}
