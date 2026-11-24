package ar.edu.unsam.algo3.controller

import org.hamcrest.Matchers.nullValue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers
import org.springframework.http.MediaType
import java.time.LocalDate

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DisplayName("Dado un controller de envíos")

class ShipmentControllerTest(@Autowired val mockMvc: MockMvc) {

    private fun shipmentJson(orderId: Int, carrierId: Int, arrivalDate: LocalDate) = """
       {"orderId": $orderId,"carrierId": $carrierId, "arrivalDate": "$arrivalDate"} 
    """

    @Test
    fun `devuelve los tres estados de envio`(){
        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/estados"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(3))
    }

    @Test
    fun `cada estado tiene su valor`(){
        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/estados"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[0].value").value("IN_TRANSIT"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[0].description").value("En camino"))
    }

    @Test
    fun `al entregar un envio se actualizan su estado y fecha de entrega`() {
        val today = LocalDate.now().toString()

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("En camino"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.deliveredDate").value(nullValue()))

        mockMvc
            .perform(MockMvcRequestBuilders.patch("/envios/1/entrega"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("Entregado"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.deliveredDate").value(today))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("Entregado"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.deliveredDate").value(today))
    }

    @Test
    fun `no se puede entregar un envio que ya fue entregado`() {
        val deliveredDate = LocalDate.now().minusDays(2).toString()

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/4"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("Entregado"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.deliveredDate").value(deliveredDate))

        mockMvc
            .perform(MockMvcRequestBuilders.patch("/envios/4/entrega"))
            .andExpect(MockMvcResultMatchers.status().isBadRequest)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/4"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("Entregado"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.deliveredDate").value(deliveredDate))
    }

    @Test
    fun `crear un envío desde un pedido pentiende`() {
        val arrivalDate = LocalDate.now().plusDays(3)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Pendiente"))

        mockMvc
            .perform(MockMvcRequestBuilders.post("/envios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(shipmentJson(1, 1, arrivalDate))
            )
            .andExpect(MockMvcResultMatchers.status().isCreated)
            .andExpect(MockMvcResultMatchers.jsonPath("$.trackingNumber").value("AR-000001"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Enviado"))
    }

    @Test
    fun `no se puede crear un envio que ya fue enviado`() {
        val arrivalDate = LocalDate.now().plusDays(3)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/7"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Enviado"))

        mockMvc
            .perform(MockMvcRequestBuilders.post("/envios")
                .contentType(MediaType.APPLICATION_JSON)
                .content(shipmentJson(7, 1, arrivalDate))
            )
            .andExpect(MockMvcResultMatchers.status().isBadRequest)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/7"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Enviado"))
    }
}
