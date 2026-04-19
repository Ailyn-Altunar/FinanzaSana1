package com.finanzasana.modules.deudas.application.usecase

import com.finanzasana.modules.deudas.domain.model.Deuda
import com.finanzasana.modules.deudas.domain.repository.DeudaRepository

class ActualizarDeudaUseCase(private val deudaRepository: DeudaRepository) {

    suspend fun ejecutar(deuda: Deuda): Boolean {
        // En este paso se pueden agregar validaciones del dominio si fuera necesario
        return deudaRepository.actualizar(deuda)
    }
}
