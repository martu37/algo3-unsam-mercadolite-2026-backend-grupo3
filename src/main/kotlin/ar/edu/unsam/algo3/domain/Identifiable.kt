package ar.edu.unsam.algo3.domain

abstract class Identifiable {
    var id: Int = 0

    abstract fun validate()

    abstract fun matchesSearchQuery(query: String): Boolean
    abstract fun matchesStatus(status: Enum<*>?): Boolean
}