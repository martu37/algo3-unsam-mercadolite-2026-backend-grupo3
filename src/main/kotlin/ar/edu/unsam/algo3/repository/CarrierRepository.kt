package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier
import org.springframework.stereotype.Repository
import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException

@Repository
class CarrierRepository: BaseRepository<Carrier, Int>() {
    private var nextId = 1

    override fun add(entity: Carrier) {
        if (entity.id == 0) {
            entity.id = nextId++
        }
        super.add(entity)
    }

    fun existsByName(name: String, excludeId: Int): Boolean {
        return entities.any {
            it.id != excludeId && it.name.trim().equals(name.trim(), ignoreCase = true)
        }
    }

    override fun searchByName(text: String): List<Carrier> {
        return entities.filter {
            it.name.lowercase().contains(text.trim().lowercase())
        }
    }
}