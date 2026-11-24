package ar.edu.unsam.algo3.controller

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.http.MediaType
import org.springframework.test.annotation.DirtiesContext
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@DisplayName("Dado un controller de transportistas")
class CarrierControllerTest(@Autowired val mockMvc: MockMvc) {

    private fun carrierJson(
        name: String,
        status: String = "ACTIVE",
        phone: String = "011-5555-1234",
        coverage: String = "Nacional",
    ) = """
        {"name":"$name","phone":"$phone","coverage":"$coverage","status":"$status"}
    """

    @Test
    fun `devuelve los transportistas iniciales`() {
        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.length()").value(5))
            .andExpect(MockMvcResultMatchers.jsonPath("$[4].name").value("Cruz del Sur"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[4].status").value("INACTIVE"))
            .andExpect(MockMvcResultMatchers.jsonPath("$[4].statusDescription").value("Inactivo"))
    }

    @Test
    fun `un transportista inexistente devuelve not found`() {
        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas/99"))
            .andExpect(MockMvcResultMatchers.status().isNotFound)
    }

    @Test
    fun `crea un transportista con un nuevo id`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/transportistas")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("Vía Cargo"))
            )
            .andExpect(MockMvcResultMatchers.status().isCreated)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(6))
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Vía Cargo"))
    }

    @Test
    fun `no permite dos transportistas con el mismo nombre`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/transportistas")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("oca"))
            )
            .andExpect(MockMvcResultMatchers.status().isBadRequest)
    }

    @Test
    fun `no permite un estado inexistente`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.post("/transportistas")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("Vía Cargo", status = "PAUSED"))
            )
            .andExpect(MockMvcResultMatchers.status().isBadRequest)
    }

    @Test
    fun `al actualizar devuelve el transportista modificado`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.put("/transportistas/2")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("OCA", status = "INACTIVE"))
            )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(2))
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("INACTIVE"))
    }

    @Test
    fun `al editar un transportista sus envios muestran el nombre actualizado`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.put("/transportistas/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("Andreani actualizado", status = "INACTIVE", coverage = "AMBA"))
            )
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.id").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Andreani actualizado"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Andreani actualizado"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.phone").value("011-5555-1234"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.coverage").value("AMBA"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("INACTIVE"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.carrierId").value(1))
            .andExpect(MockMvcResultMatchers.jsonPath("$.carrierName").value("Andreani actualizado"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/4"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.carrierName").value("Andreani actualizado"))
    }

    @Test
    fun `una edicion rechazada no modifica el transportista ni sus envios`() {
        mockMvc
            .perform(
                MockMvcRequestBuilders.put("/transportistas/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(carrierJson("Nombre rechazado", status = "INACTIVE", phone = "abc", coverage = "AMBA"))
            )
            .andExpect(MockMvcResultMatchers.status().isBadRequest)

        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.name").value("Andreani"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.phone").value("0810-122-1112"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.coverage").value("Nacional"))
            .andExpect(MockMvcResultMatchers.jsonPath("$.status").value("ACTIVE"))

        mockMvc
            .perform(MockMvcRequestBuilders.get("/envios/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.jsonPath("$.carrierName").value("Andreani"))
    }

    @Test
    fun `al eliminar un transportista ya no se encuentra`() {
        mockMvc
            .perform(MockMvcRequestBuilders.delete("/transportistas/5"))
            .andExpect(MockMvcResultMatchers.status().isOk)
        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas/5"))
            .andExpect(MockMvcResultMatchers.status().isNotFound)
    }


    @Test
    fun `no se puede eliminar un transportista con envios asignados`() {
        mockMvc
            .perform(MockMvcRequestBuilders.delete("/transportistas/1"))
            .andExpect(MockMvcResultMatchers.status().isBadRequest)
        mockMvc
            .perform(MockMvcRequestBuilders.get("/transportistas/1"))
            .andExpect(MockMvcResultMatchers.status().isOk)
    }

    @Test
    fun `eliminar un transportista inexistente devuelve not found`() {
        mockMvc
            .perform(MockMvcRequestBuilders.delete("/transportistas/99"))
            .andExpect(MockMvcResultMatchers.status().isNotFound)
    }
}
