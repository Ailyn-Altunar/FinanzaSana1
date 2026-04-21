package com.finanzasana.modules.deudas.infrastructure.rest

import com.finanzasana.modules.deudas.application.usecase.*
import com.finanzasana.modules.deudas.infrastructure.rest.dto.*
import com.finanzasana.modules.categorias.domain.repository.CategoriaRepository
import io.ktor.http.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject

fun Route.deudaRouting() {

    val registrarDeudaUseCase by inject<RegistrarDeudaUseCase>()
    val listarDeudasUsuarioUseCase by inject<ListarDeudasUsuarioUseCase>()
    val verDetalleDeudaUseCase by inject<VerDetalleDeudaUseCase>()
    val listarAbonosPorDeudaUseCase by inject<ListarAbonosPorDeudaUseCase>()
<<<<<<< HEAD
    val actualizarDeudaUseCase by inject<ActualizarDeudaUseCase>()
    val eliminarDeudaUseCase by inject<EliminarDeudaUseCase>()
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    val categoriaRepository by inject<CategoriaRepository>()

    authenticate("auth-jwt") {
        route("/deudas") {


            get {
                val principal = call.principal<JWTPrincipal>()!!
                val idUsuario = principal.payload.getClaim("id").asInt()

                val deudas = listarDeudasUsuarioUseCase.ejecutar(idUsuario)

                val response = deudas.map { deuda ->
                    val categoriaNombre = categoriaRepository.obtenerNombrePorId(deuda.idCategoria)
                    deuda.toResponse(categoriaNombre, emptyList())
                }

                call.respond(HttpStatusCode.OK, response)
            }


            post {
                val principal = call.principal<JWTPrincipal>()!!
                val idUsuario = principal.payload.getClaim("id").asInt()

                val request = call.receive<DeudaRequest>()
                val deuda = registrarDeudaUseCase.ejecutar(request.toDomain(idUsuario))

                val categoriaNombre = categoriaRepository.obtenerNombrePorId(deuda.idCategoria)

                call.respond(HttpStatusCode.Created, deuda.toResponse(categoriaNombre, emptyList()))
            }


            get("/{idDeuda}") {
                val principal = call.principal<JWTPrincipal>()!!
                val idUsuario = principal.payload.getClaim("id").asInt()

                val idDeuda = call.parameters["idDeuda"]?.toIntOrNull()
                    ?: return@get call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "ID inválido")
                    )

                val deuda = verDetalleDeudaUseCase.ejecutar(idDeuda, idUsuario)
                    ?: return@get call.respond(
                        HttpStatusCode.NotFound,
                        mapOf("error" to "Deuda no encontrada")
                    )

                val abonos = listarAbonosPorDeudaUseCase.ejecutar(idDeuda, idUsuario)
                    .map { it.toResponse() }

                val categoriaNombre = categoriaRepository.obtenerNombrePorId(deuda.idCategoria)

                call.respond(HttpStatusCode.OK, deuda.toResponse(categoriaNombre, abonos))
            }
<<<<<<< HEAD

            put("/{idDeuda}") {
                val principal = call.principal<JWTPrincipal>()!!
                val idUsuario = principal.payload.getClaim("id").asInt()

                val idDeuda = call.parameters["idDeuda"]?.toIntOrNull()
                    ?: return@put call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "ID inválido")
                    )

                val request = call.receive<DeudaRequest>()
                
                // Set the ID manually for domain conversion
                val deudaData = request.toDomain(idUsuario).copy(id = idDeuda)

                val exito = actualizarDeudaUseCase.ejecutar(deudaData)
                if (exito) {
                    call.respond(HttpStatusCode.OK, mapOf("mensaje" to "Deuda actualizada correctamente"))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Deuda no encontrada o no pertenece al usuario"))
                }
            }

            delete("/{idDeuda}") {
                val principal = call.principal<JWTPrincipal>()!!
                val idUsuario = principal.payload.getClaim("id").asInt()

                val idDeuda = call.parameters["idDeuda"]?.toIntOrNull()
                    ?: return@delete call.respond(
                        HttpStatusCode.BadRequest,
                        mapOf("error" to "ID inválido")
                    )

                val exito = eliminarDeudaUseCase.ejecutar(idDeuda, idUsuario)
                if (exito) {
                    call.respond(HttpStatusCode.OK, mapOf("mensaje" to "Deuda eliminada correctamente"))
                } else {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Deuda no encontrada o no pertenece al usuario"))
                }
            }
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
        }
    }
}
