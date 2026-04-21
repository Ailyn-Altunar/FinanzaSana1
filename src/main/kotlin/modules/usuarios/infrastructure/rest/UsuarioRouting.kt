package com.finanzasana.modules.usuarios.infrastructure.rest

import com.finanzasana.common.infrastructure.security.JwtConfig
<<<<<<< HEAD
import com.finanzasana.modules.usuarios.application.usecase.LoginUseCase
import com.finanzasana.modules.usuarios.application.usecase.RegistrarUsuarioUseCase
import com.finanzasana.modules.usuarios.application.usecase.VerPerfilUseCase
import com.finanzasana.modules.usuarios.application.usecase.VerUsuariosAdminUseCase
import com.finanzasana.modules.usuarios.application.usecase.EliminarUsuarioUseCase
=======
import com.finanzasana.modules.usuarios.application.usecase.EliminarUsuarioUseCase
import com.finanzasana.modules.usuarios.application.usecase.LoginUseCase
import com.finanzasana.modules.usuarios.application.usecase.RegistrarUsuarioUseCase
import com.finanzasana.modules.usuarios.application.usecase.VerPerfilUseCase
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
import com.finanzasana.modules.usuarios.infrastructure.rest.dto.*
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.usuarioRouting() {

    val loginUseCase by inject<LoginUseCase>()
    val registrarUsuarioUseCase by inject<RegistrarUsuarioUseCase>()
    val verPerfilUseCase by inject<VerPerfilUseCase>()
<<<<<<< HEAD
    val verUsuariosAdminUseCase by inject<VerUsuariosAdminUseCase>()
    val eliminarUsuarioUseCase by inject<EliminarUsuarioUseCase>()

    // ============================
    // RUTAS PÚBLICAS
    // ============================
    route("/auth") {

        // LOGIN
=======


    route("/auth") {

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
        post("/login") {
            val request = call.receive<LoginRequest>()

            val usuario = loginUseCase.ejecutar(request.email, request.contrasena)

            if (usuario == null) {
                return@post call.respond(
                    HttpStatusCode.Unauthorized,
                    mapOf("error" to "Credenciales incorrectas")
                )
            }

            val token = JwtConfig.generateToken(usuario)

            call.respond(
                HttpStatusCode.OK,
                LoginResponse(
                    token = token,
                    usuario = usuario.toResponse()
                )
            )
        }
    }

<<<<<<< HEAD
    // ============================
    // REGISTRO PÚBLICO
    // ============================
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    route("/usuarios") {

        post("/registro") {
            val request = call.receive<UsuarioRequest>()

            val nuevo = registrarUsuarioUseCase.ejecutar(
                nombre = request.nombre,
                email = request.email,
                contrasena = request.contrasena,
                idRol = request.idRol,
                telefono = request.telefono
            )

            if (nuevo == null) {
                return@post call.respond(
                    HttpStatusCode.BadRequest,
                    mapOf("error" to "No se pudo registrar el usuario")
                )
            }

            call.respond(HttpStatusCode.Created, nuevo.toResponse())
        }
    }

<<<<<<< HEAD
    // ============================
    // RUTAS PROTEGIDAS
    // ============================
    authenticate("auth-jwt") {
        route("/usuarios") {

            // PERFIL DEL USUARIO LOGUEADO
=======

    authenticate("auth-jwt") {
        route("/usuarios") {

            // PERFIL DEL USUARIO AUTENTICADO
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
            get("/perfil") {
                val principal = call.principal<JWTPrincipal>()!!
                val id = principal.payload.getClaim("id").asInt()

                val usuario = verPerfilUseCase.ejecutar(id)

                if (usuario == null) {
                    return@get call.respond(
                        HttpStatusCode.NotFound,
                        mapOf("error" to "Usuario no encontrado")
                    )
                }

                call.respond(HttpStatusCode.OK, usuario.toResponse())
            }
<<<<<<< HEAD
            // LISTA DE USUARIOS (solo admin)
            get("/lista") {
                val principal = call.principal<JWTPrincipal>()!!
                val idSolicitante = principal.payload.getClaim("id").asInt()

                val lista = verUsuariosAdminUseCase.ejecutar(idSolicitante)

                if (lista == null) {
                    return@get call.respond(
                        HttpStatusCode.Forbidden,
                        mapOf("error" to "No tienes permisos para ver la lista de usuarios")
                    )
                }

                call.respond(HttpStatusCode.OK, lista.map { it.toResponse() })
            }

            // ELIMINAR USUARIO (solo admin)
            delete("/{id}") {
                val principal = call.principal<JWTPrincipal>()!!
                val idSolicitante = principal.payload.getClaim("id").asInt()
                val rolSolicitante = principal.payload.getClaim("idRol").asInt()

                if (rolSolicitante != 1) {
                    return@delete call.respond(
                        HttpStatusCode.Forbidden,
                        mapOf("error" to "No tienes permisos para eliminar usuarios")
                    )
                }

                val idEliminar = call.parameters["id"]?.toIntOrNull()
                if (idEliminar == null) {
                    return@delete call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "ID de usuario inválido")
                    )
                }

                if (idSolicitante == idEliminar) {
                    return@delete call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "No puedes eliminarte a ti mismo")
                    )
                }

                val eliminado = eliminarUsuarioUseCase.ejecutar(idEliminar)
                if (eliminado) {
                    call.respond(HttpStatusCode.OK, mapOf("mensaje" to "Usuario eliminado correctamente"))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Usuario no encontrado o no se pudo eliminar"))
=======

            // ELIMINAR USUARIO (SOLO ADMIN)
            delete("/{id}") {

                val eliminarUsuarioUseCase by inject<EliminarUsuarioUseCase>()

                val id = call.parameters["id"]?.toIntOrNull()
                if (id == null) {
                    call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "ID inválido")
                    )
                    return@delete
                }

                val principal = call.principal<JWTPrincipal>()!!
                val rol = principal.payload.getClaim("idRol").asInt()

                if (rol != 1) {
                    call.respond(
                        HttpStatusCode.Forbidden,
                        mapOf("error" to "Solo un administrador puede eliminar usuarios")
                    )
                    return@delete
                }

                val eliminado = eliminarUsuarioUseCase(id)

                if (eliminado) {
                    call.respond(
                        HttpStatusCode.OK,
                        mapOf("mensaje" to "Usuario eliminado correctamente")
                    )
                } else {
                    call.respond(
                        HttpStatusCode.NotFound,
                        mapOf("error" to "Usuario no encontrado")
                    )
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
                }
            }
        }
    }
}
