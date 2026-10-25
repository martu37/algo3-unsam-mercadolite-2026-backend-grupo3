package ar.edu.unsam.algo3.dto

import ar.edu.unsam.algo3.domain.EstadoEnvio

data class EstadoDTO(val valor: String, val descripcion: String)

fun EstadoEnvio.toDTO() = EstadoDTO(valor = name, descripcion = descripcion)