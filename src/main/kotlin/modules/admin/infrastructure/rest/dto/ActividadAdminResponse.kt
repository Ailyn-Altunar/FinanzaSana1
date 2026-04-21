package com.finanzasana.modules.admin.infrastructure.rest.dto

import com.finanzasana.modules.admin.domain.model.ActividadAdmin
import kotlinx.serialization.Serializable
import java.time.format.DateTimeFormatter

@Serializable
data class ActividadAdminResponse(
    val usuario: String,
    val accion: String,
    val fecha: String
)

fun ActividadAdmin.toResponse(): ActividadAdminResponse {

<<<<<<< HEAD
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
=======
    val formatter = DateTimeFormatter.ISO_DATE_TIME
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a

    return ActividadAdminResponse(
        usuario = usuario,
        accion = accion,
        fecha = fecha.format(formatter)
    )
}

fun List<ActividadAdmin>.toResponse(): List<ActividadAdminResponse> =
    this.map { it.toResponse() }
