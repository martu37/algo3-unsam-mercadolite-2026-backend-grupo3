package ar.edu.unsam.algo3.controller

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@SpringBootTest
@AutoConfigureMockMvc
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
}