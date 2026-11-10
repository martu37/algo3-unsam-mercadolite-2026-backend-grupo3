package ar.edu.unsam.algo3.domain

import ar.edu.unsam.algo3.repository.Identifiable
import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate

class Order(override var id: Int = 0) : Identifiable {
    val trackingNumber: String
        get() = "AR-" + (FIRST_TRACKING_NUMBER + id - 1)
    var customer: String = ""
    var destination: String = ""
    var product: String = ""
    var userName: String = ""
    var productId: Int = 0
    var unitPrice: Double = 0.0
    var quantity: Int = 0
    var date: LocalDate = LocalDate.now()
    var thumbnail: String = ""
    var email: String = ""
    var phone: String = ""
    var deliveryType: String = ""
    var status: OrderStatus = OrderStatus.PENDING
        private set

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
        if (userName.isBlank()) {
            throw BusinessException("Se necesita un usuario")
        }
        if (quantity <= 0) {
            throw BusinessException("La cantidad tiene que ser mayor a 0")
        }
        if (unitPrice <= 0) {
            throw BusinessException("Se necesita el precio por unidad")
        }
        if (email.isBlank()) {
            throw BusinessException("Se necesita un email de contacto")
        }
    }

    fun isPending() = status == OrderStatus.PENDING

    fun total() = unitPrice * quantity

    fun ship(){
        if(!isPending()){
            throw BusinessException("Solo se puede enviar un pedido pendiente")
        }
        status = OrderStatus.SHIPPED
    }

    fun cancel() {
        if (!isPending()) {
            throw BusinessException("Solo se puede cancelar un pedido pendiente")
        }
        status = OrderStatus.CANCELED
    }

    companion object {
        const val FIRST_TRACKING_NUMBER = 100260
    }

}