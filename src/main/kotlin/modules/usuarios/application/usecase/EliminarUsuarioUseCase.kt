package com.finanzasana.modules.usuarios.application.usecase

import com.finanzasana.modules.usuarios.domain.repository.UsuarioRepository

class EliminarUsuarioUseCase(
    private val usuarioRepository: UsuarioRepository
) {
<<<<<<< HEAD
    suspend fun ejecutar(id: Int): Boolean {
        // Verifica si existe el usuario
        val usuario = usuarioRepository.verPorId(id) ?: return false
        
        // No se permite eliminar al admin principal si es el único? No, por ahora solo asume que si existe, lo elimina.
=======
    suspend operator fun invoke(id: Int): Boolean {
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
        return usuarioRepository.eliminar(id)
    }
}
