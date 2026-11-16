package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import ar.edu.unsam.algo3.dto.CarrierDTO
import ar.edu.unsam.algo3.dto.EstadoDTO
import ar.edu.unsam.algo3.dto.toCarrier
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.CarrierRepository
import ar.edu.unsam.algo3.service.CarrierService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException


@RestController
@CrossOrigin(origins = ["http://localhost:5173"])
class CarrierController(private val carrierService: CarrierService) {
    companion object {
        private const val DEFAULT_PAGE_AMOUNT = "10"
    }

    @GetMapping("/transportistas/{id}")
    fun getCarrierById(@PathVariable id: Int): CarrierDTO {
        return carrierService.getById(id).toDTO()
    }

    @DeleteMapping("/transportistas/{id}")
    fun deleteCarrier(@PathVariable id: Int): ResponseEntity<String> {
        carrierService.delete(id)
        return ResponseEntity.ok("""{"message":"ok"}""")
    }

    @GetMapping("/transportistas/estados")
    fun getCarrierStatuses(): List<EstadoDTO> =
        CarrierStatus.entries.map { it.toDTO() }

    @GetMapping("/transportistas")
    fun getCarriers(
        @RequestParam(required = false) text: String?,
        @RequestParam(defaultValue = "0") offset: Int,
        @RequestParam(defaultValue = DEFAULT_PAGE_AMOUNT) limit: Int
    ): List<CarrierDTO> {
        return carrierService.getCarriers(text, offset, limit).map { it.toDTO() }
    }

    @PostMapping("/transportistas")
    @ResponseStatus(HttpStatus.CREATED)
    fun createCarrier(@RequestBody carrierDTO: CarrierDTO): CarrierDTO  {
        val carrier = carrierDTO.toCarrier()
        val savedCarrier = carrierService.add(carrier)
        return savedCarrier.toDTO()
    }

    @PutMapping("/transportistas/{id}")
    fun updateCarrier(
        @PathVariable id: Int,
        @RequestBody carrierDTO: CarrierDTO
    ): CarrierDTO {
        if (carrierDTO.id != 0 && carrierDTO.id != id) {
            throw BusinessException("Conflicto de datos: El identificador de la URL no coincide con el de la petición")
        }
        val carrier = carrierDTO.toCarrier()
        carrier.id = id
        val updatedCarrier = carrierService.update(carrier)
        return updatedCarrier.toDTO()
    }

}