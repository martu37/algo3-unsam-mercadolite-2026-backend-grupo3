package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.EstadoDTO
import ar.edu.unsam.algo3.domain.ShipmentStatus
import ar.edu.unsam.algo3.dto.toDTO
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class ShipmentStatusController {

    @GetMapping("/status")
    fun getStatus(): List<EstadoDTO> = ShipmentStatus.entries.map { it.toDTO() }


}