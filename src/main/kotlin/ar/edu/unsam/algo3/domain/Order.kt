package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.repository.Identifiable
import org.uqbar.biblioteca.domain.BusinessException

class Order(override var id: Int = 0) : Identifiable {
    var trackingNumber: String = ""
    var customer: String = ""
    var destination: String = ""
    var product: String = ""

    override fun validate() {
        if (trackingNumber.isBlank()) {
            throw BusinessException("Se necesita el numero de seguimiento")
        }
        if (customer.isBlank()) {
            throw BusinessException("Se necesita un nombre de cliente")
        }
        if (destination.isBlank()) {
            throw BusinessException("Se necesita un destino")
        }
        if (product.isBlank()) {
            throw BusinessException("Se necesita un producto")
        }

    }
}