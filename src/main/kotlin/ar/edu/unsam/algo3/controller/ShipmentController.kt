package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Shipment
import ar.edu.unsam.algo3.dto.ShipmentDTO
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.uqbar.biblioteca.domain.NotFoundException

@RestController
@CrossOrigin(origins= ["http://localhost:5173"])
class ShipmentController(private val shipmentRepository: ShipmentRepository){

    @GetMapping("/envios")
    @ResponseStatus(HttpStatus.CREATED)
    fun getShipments(@RequestParam(value = "searchParam", required = false) searchParam: String?): List<ShipmentDTO> {
        return this.shipmentRepository.search(searchParam).map { it.toDTO() }
    }

    @GetMapping("/envios/{id}")
    fun getShipmentById(@PathVariable id:Int): ShipmentDTO {
        return getShipment(id).toDTO()
    }

    @PostMapping("/envios")
    fun createShipment(@RequestBody shipment: Shipment): Shipment {
        this.shipmentRepository.add(shipment)
        return shipment
    }

    private fun getShipment(shipmentId: Int): Shipment {

        val shipment: Shipment? = this.shipmentRepository.findById(shipmentId)
        if (shipment == null) {
            throw NotFoundException("No existe el libro con el identificador $shipmentId")
        }
        return shipment
    }

}
