package ar.edu.unsam.algo3.domain

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

class Shipment(id: String = "", client: String="",destination: String="",status: String="",carrier:Carrier?=null,dateArrived:LocalDate? = null){
    fun validate() {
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
        if (dateArrived == null){
            throw BusinessException("Se debe asignar una fecha de llegada")
        }
    }
}