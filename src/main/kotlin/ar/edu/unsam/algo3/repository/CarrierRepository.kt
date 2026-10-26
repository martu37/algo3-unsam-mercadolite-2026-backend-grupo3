package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier
import org.springframework.stereotype.Repository
import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException

@Repository
class CarrierRepository{
    private val carriers = mutableListOf<Carrier>()
    private var nextId = 1

    fun save(carrier: Carrier): Carrier {
        carrier.validate()
        validateUniqueName(carrier)
        if(carrier.id == 0){
            carrier.id = nextId++
            carriers.add(carrier)
        }else {
            val index = carriers.indexOfFirst { it.id == carrier.id }
            if (index < 0) {
                throw NotFoundException("El transportista ${carrier.id} no existe")
            }
            carriers[index] = carrier
        }
        return carrier
    }

    private fun validateUniqueName(carrier: Carrier) {
        val nameTaken = carriers.any {
            it.id != carrier.id && it.name.trim().equals(carrier.name.trim(), ignoreCase = true)
        }
        if (nameTaken) {
            throw BusinessException("Ya existe un transportista con el nombre ${carrier.name.trim()}")
        }
    }


    fun findById(id: Int): Carrier? = carriers.find {it.id == id}

    fun deleteById(id: Int) {carriers.remove(findById(id) ?: throw NotFoundException("El transportista $id no existe"))}

    fun search(text: String? = null): List <Carrier> =
        if (text.isNullOrBlank()) {
            carriers.toList()
        }
        else {
            carriers.filter {
                it.name.lowercase().contains(text.trim().lowercase())
            }
        }
}