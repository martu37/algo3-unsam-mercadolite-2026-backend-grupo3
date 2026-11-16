package ar.edu.unsam.algo3.repository

import org.uqbar.biblioteca.domain.NotFoundException

interface Identifiable {
    var id: Int
    fun validate()
}

abstract class BaseRepository<T : Identifiable> {
    protected val entities: MutableList<T> = mutableListOf<T>()
    private var nextID: Int = 1

    open fun add(entity: T){
        if (entity.id == 0) {
        entity.validate()
        entity.id = nextID
        nextID++
        this.entities.add(entity)
        }
    }

    fun update(entity: T) {
        entity.validate()
        val index = this.entities.indexOfFirst { it.id == entity.id }
        if (index >= 0) {
            this.entities[index] = entity
        } else {
            throw NotFoundException("No se encontro el objeto a actualizar")
        }
    }

    fun findById(id: Int): T? {
        return this.entities.find { it.id == id }
    }

    fun delete(id: Int) {
        if (this.findById(id) == null) {
            throw NotFoundException("No se encontro el objeto a eliminar")
        }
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