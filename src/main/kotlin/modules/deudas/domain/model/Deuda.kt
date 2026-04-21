package com.finanzasana.modules.deudas.domain.model

import java.time.LocalDate

data class Deuda(
    val id: Int? = null,
    val concepto: String,
    val montoOriginal: Double,
    val saldoActual: Double = montoOriginal,
    val fechaVencimiento: LocalDate,
    val tasaInteres: Double? = null,
    val idCategoria: Int,
<<<<<<< HEAD
    val idUsuario: Int,
    val fotoBase64: String? = null,
    val latitud: Double? = null,
    val longitud: Double? = null
=======
    val idUsuario: Int
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
) {
    init {
        require(concepto.isNotBlank()) { "El concepto no puede estar vacío" }
        require(montoOriginal > 0) { "El monto original debe ser mayor a 0" }
        require(saldoActual >= 0) { "El saldo actual no puede ser negativo" }
        require(tasaInteres == null || tasaInteres >= 0) { "La tasa de interés no puede ser negativa" }
        require(idCategoria > 0) { "La categoría debe ser válida" }
        require(idUsuario > 0) { "El usuario debe ser válido" }
    }
}

