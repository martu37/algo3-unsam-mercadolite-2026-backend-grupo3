package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Carrier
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

    fun update(carrier: Carrier): Carrier{
        carrier.validate()
        carrierRepository.update(carrier)
        return carrier
    }

    fun add(carrier: Carrier): Carrier{
        carrier.validate()
        carrierRepository.add(carrier)
        return carrier
    }

    fun getById(id: Int): Carrier {
        return carrierRepository.findById(id)
            ?: throw NotFoundException("No se encontro al transportista $id")
    }
}