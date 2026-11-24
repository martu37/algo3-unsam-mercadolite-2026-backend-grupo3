package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.dto.CarrierDTO
import ar.edu.unsam.algo3.dto.toCarrier
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.repository.CarrierRepository
import ar.edu.unsam.algo3.repository.ShipmentRepository
import org.springframework.stereotype.Service
import org.uqbar.biblioteca.domain.NotFoundException
import org.uqbar.biblioteca.domain.BusinessException


@Service
class CarrierService (
    val carrierRepository: CarrierRepository,
    val shipmentRepository: ShipmentRepository,
){
    fun getCarriers(text: String?,offset: Int, limit: Int): List<Carrier> =
        carrierRepository.getPaginated(text,offset = offset, limit = limit)

    fun search(text: String = ""): List<Carrier> {
        val searchedList = this.carrierRepository.search(text)
        if (searchedList.isEmpty()) {
            throw NotFoundException("No se encontraron transportistas con el nombre ingresado")
        } else {
            return searchedList
        }
    }

    fun delete(id: Int) {
        getById(id)
        if (shipmentRepository.existsByCarrier(id)) {
            throw BusinessException("No se puede eliminar un transportista con envíos asignados")
        }
        carrierRepository.delete(id)
    }

    fun update(carrierDTO: CarrierDTO, id: Int): CarrierDTO{
        if (carrierDTO.id != 0 && carrierDTO.id != id) {
            throw BusinessException("Conflicto de datos: El identificador de la URL no coincide con el de la petición")
        }
        val carrier = getById(id)
        val proposedCarrier = carrierDTO.toCarrier()
        proposedCarrier.validate()
        carrier.name = proposedCarrier.name
        carrier.phone = proposedCarrier.phone
        carrier.coverage = proposedCarrier.coverage
        carrier.carrierStatus = proposedCarrier.carrierStatus
        carrierRepository.update(carrier)
        return carrier.toDTO()
    }

    fun add(carrierDTO: CarrierDTO): CarrierDTO{
        val carrier = carrierDTO.toCarrier()
        carrierRepository.add(carrier)
        return carrier.toDTO()
    }

    fun getById(id: Int): Carrier {
        return carrierRepository.findById(id)
            ?: throw NotFoundException("No se encontro al transportista $id")
    }
}
