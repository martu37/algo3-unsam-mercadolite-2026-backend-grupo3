package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.repository.Identifiable
import org.uqbar.biblioteca.domain.BusinessException

class Order(override var id: Int = 0) : Identifiable {
    val trackingNumber: String
        get() = "AR-" + (FIRST_TRACKING_NUMBER + id - 1)
    var customer: String = ""
    var destination: String = ""
    var product: String = ""

    override fun validate() {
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
    companion object {
        const val FIRST_TRACKING_NUMBER = 100260
    }
}