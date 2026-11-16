package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.ShipmentStatus
import ar.edu.unsam.algo3.dto.ShipmentDTO
import ar.edu.unsam.algo3.dto.ShipmentInputDTO
import ar.edu.unsam.algo3.dto.ShipmentPageDTO
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.service.ShipmentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@CrossOrigin(origins= ["http://localhost:5173"])
class ShipmentController(private val shipmentService: ShipmentService) {
    companion object {
        private const val DEFAULT_PAGE_AMOUNT = "10"
    }

    @GetMapping("/envios")
    fun getShipments(
        @RequestParam(defaultValue = "1") page: Int,
        @RequestParam(defaultValue = DEFAULT_PAGE_AMOUNT) size: Int,
        @RequestParam(required = false) searchParam: String?,
        @RequestParam(required = false) status: ShipmentStatus?,
    ) = ShipmentPageDTO(
        items = shipmentService.page(searchParam, status, page, size).map { it.toDTO() },
        page = page,
        totalPages = shipmentService.totalPages(searchParam, status, size),
    )

    @GetMapping("/envios/{id}")
    fun getShipmentById(@PathVariable id:Int): ShipmentDTO =
         shipmentService.shipmentById(id).toDTO()


    @PostMapping("/envios")
    @ResponseStatus(HttpStatus.CREATED)
    fun createShipment(@RequestBody data: ShipmentInputDTO): ShipmentDTO =
        shipmentService.create(data).toDTO()

    @PatchMapping("envios/{id}/entrega")
    fun deliverShipment(@PathVariable id:Int): ShipmentDTO =
        shipmentService.deliver(id).toDTO()

    @PutMapping("envios/{id}")
    fun updateShipment(@PathVariable id: Int, @RequestBody data: ShipmentInputDTO): ShipmentDTO =
        shipmentService.update(id, data).toDTO()
}

