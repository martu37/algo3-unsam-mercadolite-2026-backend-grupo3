package ar.edu.unsam.algo3.domain

import org.uqbar.biblioteca.domain.BusinessException

class Carrier(
    var name: String = "",
    var phone: String = "",
    var coverage: String = "",
    var carrierStatus: CarrierStatus = CarrierStatus.ACTIVE,
): Identifiable () {
    override fun validate(){
        if(name.isBlank()) {
            throw BusinessException("El nombre no puede estar vacío")
        }
        if (!PHONE_REGEX.matches(phone)) {
            throw BusinessException("Ingrese un número de teléfono válido")
        }
        if(coverage.isBlank()) {
            throw BusinessException("La cobertura no puede estar vacía")
        }
    }

    companion object {
        private val PHONE_REGEX = Regex("^\\+?[\\d\\s()-]{6,20}$")
    }

    fun currentStatus(): CarrierStatus = carrierStatus

    override fun matchesSearchQuery(query: String): Boolean =
        name.lowercase().contains(query.trim().lowercase())

    override fun matchesStatus(status: Enum<*>?): Boolean =
        status == carrierStatus || status == null

}