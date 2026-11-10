package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Order
import ar.edu.unsam.algo3.repository.OrderRepository
import org.springframework.stereotype.Service
import org.uqbar.biblioteca.domain.NotFoundException

@Service
class OrderService(
    val orderRepository: OrderRepository,
) {
    fun orders(search: String?): List<Order> = orderRepository.search(search)
    fun orderById(id: Int): Order =
        orderRepository.findById(id)
            ?: throw NotFoundException("No se encontró el pedido con id: $id")
}