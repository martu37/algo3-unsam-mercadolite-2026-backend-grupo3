package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Order
import org.springframework.stereotype.Repository

@Repository
class OrderRepository: BaseRepository<Order>() {
    override fun filterMatches(text: String): List<Order> {
        val term = text.trim().lowercase()
        return entities.filter {
            it.customer.lowercase().contains(term) || it.trackingNumber.lowercase().contains(term)
        }
    }
    fun findByUser(userName: String): List<Order> =
        entities.filter { it.userName.equals(userName, ignoreCase = true) }

    override fun statusFilter(list: List<Order>, status: Enum<*>?): List<Order> =
        list.filter { it.status == status || status == null }
}