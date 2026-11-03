package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import ar.edu.unsam.algo3.dto.CarrierDTO
import ar.edu.unsam.algo3.dto.EstadoDTO
import ar.edu.unsam.algo3.dto.toCarrier
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.CarrierRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException


@RestController
@CrossOrigin(origins = ["http://localhost:5173"])
class CarrierController(private val carrierRepository: CarrierRepository) {

    @GetMapping("/transportistas")
    fun getCarriers(): List<CarrierDTO> {
        return carrierRepository.search().map {it.toDTO()}
    }

    @GetMapping("/transportistas/{id}")
    fun getCarrierById(@PathVariable id: Int): CarrierDTO {
        val carrier = carrierRepository.findById(id)
            ?: throw NotFoundException("El transportista $id no existe")
        return carrier.toDTO()
    }

    @DeleteMapping("/transportistas/{id}")
    fun deleteCarrier(@PathVariable id: Int): ResponseEntity<String> {
        carrierRepository.deleteById(id)
        return ResponseEntity.ok("""{"message":"ok"}""")
    }

    @GetMapping("/transportistas/estados")
    fun getCarrierStatuses(): List<EstadoDTO> =
        CarrierStatus.entries.map { it.toDTO() }

    @PostMapping("/transportistas")
    @ResponseStatus(HttpStatus.CREATED)
    fun createCarrier(@RequestBody carrierDTO: CarrierDTO): CarrierDTO  {
        val carrier = carrierDTO.toCarrier()
        carrier.id = 0
        validateUniqueName(carrier)
        carrierRepository.add(carrier)
        return carrier.toDTO()
    }

    @PutMapping("/transportistas/{id}")
    fun updateCarrier(
        @PathVariable id: String,
        @RequestBody carrierDTO: CarrierDTO
    ): CarrierDTO {
        val existingCarrier = getCarrier(id)
        val carrier = carrierDTO.toCarrier()
        carrier.id = existingCarrier.id
        validateUniqueName(carrier)
        carrierRepository.add(carrier)
        return carrier.toDTO()
    }

    private fun validateUniqueName(carrier: Carrier) {
        if (carrierRepository.existsByName(carrier.name, carrier.id)) {
            throw BusinessException("Ya existe un transportista con el nombre ${carrier.name.trim()}")
        }
    }

    private fun getCarrier(id: String): Carrier {
        val carrier: Carrier?

        try {
            carrier = carrierRepository.findById(id.toInt())
        } catch (e: NumberFormatException) {
            throw BusinessException("El id debe ser un número entero")
        }

        if (carrier == null) {
            throw NotFoundException("No existe el transportista con el identificador $id")
        }

        return carrier
    }
}
