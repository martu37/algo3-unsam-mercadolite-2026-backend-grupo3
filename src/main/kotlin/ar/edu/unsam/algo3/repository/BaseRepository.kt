package ar.edu.unsam.algo3.repository

import org.uqbar.biblioteca.domain.BusinessException
import org.uqbar.biblioteca.domain.NotFoundException

interface Identifiable{
    var id: Int
    fun validate()
}

abstract class BaseRepository<T : Identifiable> {
    protected val entities: MutableList<T> = mutableListOf<T>()
    private var nextID: Int = 1

    open fun add(entity: T){
        if (entity.id != 0) {
            throw BusinessException("Ya existe una entidad con el id ${entity.id}")
        }
        entity.validate()
        entity.id = nextID
        this.entities.add(entity)
        nextID++
    }

    fun update(entity: T) {
        entity.validate()
        this.existsById(entity.id)
        val index = this.entities.indexOfFirst { it.id == entity.id }
        this.entities[index] = entity
    }

    fun findById(id: Int): T? {
        return this.entities.find { it.id == id }
    }

    fun existsById(id: Int) {
        if (this.findById(id) == null) {
            throw NotFoundException("No se encontro el objeto a eliminar")
        }
    }

    fun delete(id: Int) {
        this.entities.removeIf { it.id == id }
    }

    fun search(text: String? = null, status: Enum<*>? = null): List<T> {
        var filteredList: List<T>
        if (text.isNullOrBlank()) {
            filteredList = this.entities.toList()
        } else {
            filteredList = filterMatches(text)
        }
        return this.statusFilter(filteredList,status)
    }

    protected abstract fun filterMatches(text: String): List<T>

    fun getPaginated(text: String? = null,status: Enum<*>? = null,offset: Int, limit: Int): List<T> {
        return this.search(text, status)
            .drop(offset)
            .take(limit)
    }

    abstract fun statusFilter(list: List<T>,status: Enum<*>?): List<T>
}