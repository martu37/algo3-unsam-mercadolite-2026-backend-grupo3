package ar.edu.unsam.algo3.repository

import ar.edu.unsam.algo3.domain.Order
import org.springframework.stereotype.Repository

@Repository
class OrderRepository: BaseRepository<Order>() {
    fun findByUser(userName: String): List<Order> =
        entities.filter { it.userName.equals(userName, ignoreCase = true) }
}