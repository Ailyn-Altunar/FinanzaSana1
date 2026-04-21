package com.finanzasana.modules.usuarios.application.usecase

import com.finanzasana.modules.usuarios.domain.model.Usuario
import com.finanzasana.modules.usuarios.domain.repository.UsuarioRepository
import org.mindrot.jbcrypt.BCrypt

class RegistrarUsuarioUseCase(
    private val usuarioRepository: UsuarioRepository
) {

    suspend fun ejecutar(
        nombre: String,
        email: String,
        contrasena: String,
        idRol: Int,
        telefono: String
    ): Usuario? {

        if (nombre.isBlank()) return null
        if (email.isBlank()) return null
        if (contrasena.isBlank()) return null
        if (telefono.isBlank()) return null

<<<<<<< HEAD
        // Solo 2 roles válidos: 1 = admin, 2 = cliente
        if (idRol != 1 && idRol != 2) return null

        // Verificar si ya existe un usuario con ese email
        val existente = usuarioRepository.verPorEmail(email)
        if (existente != null) return null

        // Hashear contraseña
=======

        if (idRol != 1 && idRol != 2) return null

        val existente = usuarioRepository.verPorEmail(email)
        if (existente != null) return null

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
        val contrasenaHasheada = BCrypt.hashpw(contrasena, BCrypt.gensalt())

        val usuario = Usuario(
            nombre = nombre,
            email = email,
            contrasena = contrasenaHasheada,
<<<<<<< HEAD
            idRol = idRol, // Usa el rol recibido en la petición
=======
            idRol = 2,
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
            telefono = telefono
        )


        return usuarioRepository.guardar(usuario)
    }
}
