package ar.edu.unsam.algo3.controller

import ar.edu.unsam.algo3.dto.OrderDTO
import ar.edu.unsam.algo3.dto.OrderInputDTO
import ar.edu.unsam.algo3.dto.toDTO
import ar.edu.unsam.algo3.service.OrderService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.CrossOrigin
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController


@RestController
@CrossOrigin(origins = ["http://localhost:5173", "http://localhost:5174"])
class OrderController(private val orderService: OrderService) {

    @GetMapping("/pedidos")
    fun getOrders(@RequestParam(required = false) searchParam: String?):
            List<OrderDTO> = orderService.orders(searchParam).map { it.toDTO() }

    @GetMapping("/pedidos/{id}")
    fun getOrderById(@PathVariable id: Int): OrderDTO =
        orderService.orderById(id).toDTO()

    @PostMapping("/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    fun createOrder(@RequestBody data: OrderInputDTO): OrderDTO =
        orderService.create(data).toDTO()

    @PatchMapping("/pedidos/{id}/cancelacion")
    fun cancelOrder(@PathVariable id: Int): OrderDTO =
        orderService.cancel(id).toDTO()

    @GetMapping("/usuarios/{userName}/pedidos")
    fun getOrderByUser(@PathVariable userName: String): List<OrderDTO> =
        orderService.ordersOf(userName).map { it.toDTO() }
}