package ar.edu.unsam.algo3.service

import ar.edu.unsam.algo3.domain.Order
import ar.edu.unsam.algo3.dto.OrderInputDTO
import ar.edu.unsam.algo3.dto.toOrder
import ar.edu.unsam.algo3.repository.OrderRepository
import org.springframework.stereotype.Service
import org.uqbar.biblioteca.domain.NotFoundException

@Service
class OrderService(
    val orderRepository: OrderRepository,
) {
    fun orders(search: String?): List<Order> = orderRepository.search(search).filter { it.isPending() }
    fun orderById(id: Int): Order =
        orderRepository.findById(id)
            ?: throw NotFoundException("No se encontró el pedido con id: $id")

    fun create(data: OrderInputDTO): Order {
        val order = data.toOrder()
        orderRepository.add(order)
        return order
    }

    fun cancel(id: Int): Order {
        val order = orderById(id)
        order.cancel()
        orderRepository.update(order)
        return order
    }

    fun ordersOf(userName: String): List<Order> =
        orderRepository.findByUser(userName)
}