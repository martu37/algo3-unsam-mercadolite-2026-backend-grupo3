package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.Carrier
import ar.edu.unsam.algo3.domain.CarrierStatus
import org.springframework.http.ResponseEntity.status
import org.uqbar.biblioteca.domain.BusinessException

data class CarrierDTO(
    var id: Int = 0,
    var name: String = "",
    var phone: String = "",
    var coverage: String = "",
    var status: String = CarrierStatus.ACTIVE.name,
    var statusDescription: String = "",
)

fun Carrier.toDTO() = CarrierDTO(
    id = id,
    name = name,
    phone = phone,
    coverage = coverage,
    status = carrierStatus.name,
    statusDescription = carrierStatus.description
)

fun CarrierDTO.toCarrier() = Carrier(
    id = id,
    name = name,
    phone = phone,
    coverage = coverage,
    carrierStatus = toCarrierStatus(status)
)

fun CarrierStatus.toDTO() = EstadoDTO(
    value = name,
    description = description
)

private fun toCarrierStatus(value: String) =
    CarrierStatus.entries.find { it.name == value }
        ?: throw BusinessException("El estado $value no es válido")