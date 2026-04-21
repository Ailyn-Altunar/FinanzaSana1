package com.finanzasana.common.infrastructure.security

import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*

fun Application.configureSecurity() {

    install(Authentication) {

<<<<<<< HEAD
        jwt("auth-jwt") {   // Nombre del proveedor de autenticación

            verifier(JwtConfig.verifier)   // Usa el verificador definido en JwtConfig
=======
        jwt("auth-jwt") {

            verifier(JwtConfig.verifier)
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a

            validate { credential ->


                val id = credential.payload.getClaim("id").asInt()
                val rol = credential.payload.getClaim("idRol").asInt()


                if (id != null && rol != null) {
                    JWTPrincipal(credential.payload)
                } else {
                    null
                }
            }
        }
    }
}