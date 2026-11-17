package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Carrier
import org.springframework.stereotype.Repository
import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException

@Repository
class CarrierRepository: BaseRepository<Carrier>() {
    override fun add(entity: Carrier) {
        if (existsByName(entity.name)) {
            throw BusinessException("Ya existe un transportista con el nombre ${entity.name}")
        }
        super.add(entity)
    }

    fun existsByName(name: String): Boolean {
        return entities.any {
            it.name.trim().equals(name.trim(), ignoreCase = true)
        }
    }

    override fun filterMatches(text: String): List<Carrier> {
        return entities.filter {
            it.name.lowercase().contains(text.trim().lowercase())
        }
    }

    override fun statusFilter(list: List<Carrier>, status: Enum<*>?): List<Carrier> =
        list.filter { it.currentStatus() == status || status == null }
}