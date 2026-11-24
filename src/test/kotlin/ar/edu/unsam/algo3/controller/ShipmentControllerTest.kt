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
import java.time.LocalDate

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DisplayName("Dado un controller de envíos")

class ShipmentControllerTest(@Autowired val mockMvc: MockMvc) {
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
}
