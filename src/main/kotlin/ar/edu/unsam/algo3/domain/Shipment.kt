package ar.edu.unsam.algo3.domain

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate

class Shipment(
    val id: String = "", val client: String="", var destination: String="",var status: String="", var carrier:Carrier?=null, var arrivalDate: LocalDate? = null
){
    fun validate() { //refactorizar
        if (id.isBlank()){
            throw BusinessException("El N° de envio no debe ser vacio")
        }
        if (client.isBlank()){
            throw BusinessException("Se necesita un nombre de cleinte")
        }
        if (destination.isBlank()){
            throw BusinessException("Se necesita un destino")
        }
        if (status.isBlank()){
            throw BusinessException("Se necesita un estado de envio")
        }
        if (carrier == null){
            throw BusinessException("Se debe asignar un transportista")
        }
        if (arrivalDate == null){
            throw BusinessException("Se debe asignar una fecha de llegada")
        }
    }
}