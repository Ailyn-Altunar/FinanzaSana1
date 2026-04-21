package com.finanzasana.common.infrastructure.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.finanzasana.modules.usuarios.domain.model.Usuario
import java.util.*

object JwtConfig {

<<<<<<< HEAD
    // 1. Llave secreta (se recomienda ponerla en variables de entorno)
    private val secret = System.getenv("JWT_SECRET") ?: "finanzasana_super_secreto_123456789"

    // 2. Identificador del emisor del token
    private const val issuer = "com.finanzasana.api"

    // 3. Algoritmo de firma
    private val algorithm = Algorithm.HMAC256(secret)

    // 4. Verificador que usará Ktor para validar tokens entrantes
=======
    private val secret = System.getenv("JWT_SECRET") ?: "finanzasana_super_secreto_123456789"

    private const val issuer = "com.finanzasana.api"

    private val algorithm = Algorithm.HMAC256(secret)

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    val verifier = JWT
        .require(algorithm)
        .withIssuer(issuer)
        .build()

<<<<<<< HEAD
    // 5. Función para generar un token JWT cuando el usuario inicia sesión
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    fun generateToken(usuario: Usuario): String =
        JWT.create()
            .withSubject("Authentication")
            .withIssuer(issuer)
<<<<<<< HEAD
            // Claims personalizados que tú necesitas
            .withClaim("id", usuario.id)
            .withClaim("idRol", usuario.idRol)
            // Expiración: 24 horas
=======
            .withClaim("id", usuario.id)
            .withClaim("idRol", usuario.idRol)
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
            .withExpiresAt(Date(System.currentTimeMillis() + 1000L * 60 * 60 * 24))
            .sign(algorithm)
}