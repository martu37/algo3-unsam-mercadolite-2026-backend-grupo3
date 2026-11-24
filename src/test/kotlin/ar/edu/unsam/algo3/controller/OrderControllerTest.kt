package ar.edu.unsam.algo3.controller

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DisplayName("Dado un controller de pedidos")
class OrderControllerTest(@Autowired val mockMvc: MockMvc) {

    @Test
    fun `al cancelar un pedido pendiente queda cancelado`() {
        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Pendiente"))

        mockMvc
            .perform(MockMvcRequestBuilders.patch("/pedidos/1/cancelacion"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Cancelado"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Cancelado"))
    }

    @Test
    fun `no se puede cancelar un pedido que ya fue enviado`() {
        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Pendiente"))

        mockMvc
            .perform(MockMvcRequestBuilders.patch("/pedidos/7/cancelacion"))
            .andExpect(MockMvcResultMatchers.status().isBadRequest)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/pedidos/7"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.statusDescription").value("Enviado"))

    }

    @Test
    fun `cancelar un pedido inexistente devuelve not found`() {
        mockMvc
            .perform(MockMvcRequestBuilders.patch("/pedidos/99/cancelacion"))
            .andExpect(MockMvcResultMatchers.status().isNotFound)
    }
}