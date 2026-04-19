package com.finanzasana.modules.deudas.application.usecase

import com.finanzasana.modules.deudas.domain.repository.DeudaRepository

class EliminarDeudaUseCase(private val deudaRepository: DeudaRepository) {

    suspend fun ejecutar(idDeuda: Int, idUsuario: Int): Boolean {
        return deudaRepository.eliminar(idDeuda, idUsuario)
    }
}
