package com.finanzasana.modules.deudas.domain.repository

import com.finanzasana.modules.deudas.domain.model.Deuda

interface DeudaRepository {

    suspend fun registrar(deuda: Deuda): Deuda

    suspend fun obtenerPorId(idDeuda: Int, idUsuario: Int): Deuda?

    suspend fun listarPorUsuario(idUsuario: Int): List<Deuda>

    suspend fun actualizarSaldo(idDeuda: Int, nuevoSaldo: Double)

    suspend fun liquidar(idDeuda: Int)
<<<<<<< HEAD
    suspend fun actualizar(deuda: Deuda): Boolean

    suspend fun eliminar(idDeuda: Int, idUsuario: Int): Boolean
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
}
