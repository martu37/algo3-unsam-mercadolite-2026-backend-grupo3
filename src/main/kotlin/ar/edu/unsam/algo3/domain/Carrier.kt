package ar.edu.unsam.algo3.domain

enum class CarrierStatus { ACTIVE, INACTIVE }

class Carrier(
    var id: Int = 0,
    var name: String = "",
    var phone: String = "",
    var coverage: String = "",
    var carrierStatus: CarrierStatus = CarrierStatus.ACTIVE
){
    fun validate(){
        if(name.isBlank()) {
            throw BusinessException("El nombre no puede estar vacío")
        }
        if (!PHONE_REGEX.matches(phone)) {
            throw BusinessException("Enter a valid phone number")
        }
        if(coverage.isBlank()) {
            throw BusinessException("La cobertura no puede estar vacía")
        }
    }

    companion object {
        private val PHONE_REGEX = Regex("^\\+?[\\d\\s()-]{6,20}$")
    }
}