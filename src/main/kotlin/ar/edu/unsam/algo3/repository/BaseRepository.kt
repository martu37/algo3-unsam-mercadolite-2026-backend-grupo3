package ar.edu.unsam.algo3.repository

interface Identifiable<ID> {
    var id: ID
    fun validate()
}

abstract class BaseRepository<T : Identifiable<ID>, ID> {
    protected val entities: MutableList<T> = mutableListOf<T>()

    open fun add(entity: T){
        this.set(entity)
    }

    protected fun set(entity: T) {
        entity.validate()
        val index = this.entities.indexOfFirst { it.id == entity.id }
        if (index >= 0) {
            this.entities[index] = entity
        } else {
            this.entities.add(entity)
        }
    }

    fun findById(id: ID): T? {
        return this.entities.find { it.id == id }
    }

    fun deleteById(id: ID) {
        this.entities.removeIf { it.id == id }
    }

    fun search(text: String? = null): List<T> {
        if (text.isNullOrBlank()) return this.entities.toList()
        return searchByName(text)
    }

    protected abstract fun searchByName(text: String): List<T>
}