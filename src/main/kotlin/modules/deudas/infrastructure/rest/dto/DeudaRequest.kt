package com.finanzasana.modules.deudas.infrastructure.rest.dto

import com.finanzasana.modules.deudas.domain.model.Deuda
import kotlinx.serialization.Serializable
import java.time.LocalDate

@Serializable
data class DeudaRequest(
    val concepto: String,
    val montoOriginal: Double,
    val tasaInteres: Double? = null,
    val idCategoria: Int,
<<<<<<< HEAD
    val fechaVencimiento: String,
    val fotoBase64: String? = null,
    val latitud: Double? = null,
    val longitud: Double? = null
=======
    val fechaVencimiento: String
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
) {
    fun toDomain(idUsuario: Int) = Deuda(
        concepto = concepto,
        montoOriginal = montoOriginal,
        tasaInteres = tasaInteres,
        idCategoria = idCategoria,
        idUsuario = idUsuario,
<<<<<<< HEAD
        fechaVencimiento = LocalDate.parse(fechaVencimiento),
        fotoBase64 = fotoBase64,
        latitud = latitud,
        longitud = longitud
=======
        fechaVencimiento = LocalDate.parse(fechaVencimiento)
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    )
}
