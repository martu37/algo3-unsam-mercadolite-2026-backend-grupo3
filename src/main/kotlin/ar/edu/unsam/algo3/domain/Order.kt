package ar.edu.unsam.algo3.domain

import org.uqbar.biblioteca.domain.BusinessException
import java.time.LocalDate

class Order : Identifiable() {
    val trackingNumber: String
        get() = "AR-" + id.toString().padStart(6, '0')
    var customer: String = ""
    var destination: String = ""
    var address: String = ""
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
            throw BusinessException("Se necesita una localidad")
        }
        if (address.isBlank()) {
            throw BusinessException("Se necesita la dirección")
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

    fun currentStatus(): OrderStatus =
        status

    override fun matchesSearchQuery(query: String): Boolean =
        customer.lowercase().contains(query.trim().lowercase()) || trackingNumber.lowercase().contains(query.trim().lowercase())

    override fun matchesStatus(status: Enum<*>?): Boolean =
        status == currentStatus() || status == null
}