package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.repository.CarrierRepository
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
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
class CarrierController(private val carrierRepository: CarrierRepository) {

    @GetMapping("/transportistas")
    fun getCarriers(): List<Carrier> {
        return this.carrierRepository.search()
    }

    @GetMapping("/transportistas/{id}")
    fun getCarrierById(@PathVariable id: Int): Carrier {
        return carrierRepository.findById(id)
            ?: throw NotFoundException("El transportista $id no existe")
    }

    @DeleteMapping("/transportistas/{id}")
    fun deleteCarrier(@PathVariable id: Int): ResponseEntity<String> {
        carrierRepository.deleteById(id)
        return ResponseEntity.ok("""{"message":"ok"}""")
    }

    @PostMapping("/transportistas")
    @ResponseStatus(HttpStatus.CREATED)
    fun createCarrier(@RequestBody carrier: Carrier): Carrier  {
        carrier.id = 0
        return carrierRepository.save(carrier)
    }

    @PutMapping("/transportistas/{id}")
    fun updateCarrier(
        @PathVariable id: String,
        @RequestBody carrier: Carrier
    ): ResponseEntity<String> {
        val existingCarrier = getCarrier(id)
        carrier.id = existingCarrier.id
        carrierRepository.save(carrier)
        return ResponseEntity.ok("""{"message":"ok"}""")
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
