package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.service.DashboardService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class DashboardController(
    val dasboardService: DashboardService,
) {
    @GetMapping("/dashboard")
    fun dashboard() = dasboardService.summary().toDTO()
}