package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.EstadoDTO
import ar.edu.unsam.algo3.domain.ShipmentStatus
import ar.edu.unsam.algo3.dto.toDTO
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@CrossOrigin(origins = ["http://localhost:5173"])
class ShipmentStatusController {

    @GetMapping("/status")
    fun getStatus(): List<EstadoDTO> = ShipmentStatus.entries.map { it.toDTO() }


}