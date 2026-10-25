package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.EstadoDTO
import ar.edu.unsam.algo3.domain.EstadoEnvio
import ar.edu.unsam.algo3.dto.toDTO
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class EstadoController {

    @GetMapping("/estados")
    fun estados(): List<EstadoDTO> = EstadoEnvio.entries.map { it.toDTO() }
}