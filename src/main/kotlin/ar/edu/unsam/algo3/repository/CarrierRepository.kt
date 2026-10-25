package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier

class CarrierRepository{
    private val carriers = mutableListOf<Carrier>()
    private var nextId = 1

    fun save(carrier: Carrier): Carrier {
        carrier.validate()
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