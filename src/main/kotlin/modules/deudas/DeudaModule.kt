package com.finanzasana.modules.deudas

import com.finanzasana.modules.deudas.application.usecase.*
import com.finanzasana.modules.deudas.domain.repository.AbonoRepository
import com.finanzasana.modules.deudas.domain.repository.DeudaRepository
import com.finanzasana.modules.deudas.infrastructure.persistence.PostgresAbonoRepository
import com.finanzasana.modules.deudas.infrastructure.persistence.PostgresDeudaRepository
import com.finanzasana.modules.categorias.domain.repository.CategoriaRepository
import com.finanzasana.modules.categorias.infrastructure.persistence.PostgresCategoriaRepository
import org.koin.dsl.module

val DeudaModule = module {

<<<<<<< HEAD
    // ============================
    // Casos de uso - Deudas
    // ============================
    factory { RegistrarDeudaUseCase(get()) }
    factory { ListarDeudasUsuarioUseCase(get()) }
    factory { VerDetalleDeudaUseCase(get()) }
    factory { ActualizarDeudaUseCase(get()) }
    factory { EliminarDeudaUseCase(get()) }

    // ============================
    // Casos de uso - Abonos
    // ============================
    factory { RegistrarAbonoUseCase(get(), get()) }
    factory { ListarAbonosPorDeudaUseCase(get(), get()) }

    // ============================
    // Repositorios
    // ============================
    single<DeudaRepository> { PostgresDeudaRepository() }
    single<AbonoRepository> { PostgresAbonoRepository() }

    // ============================
    // Repositorio de Categorías
    // ============================
=======
    factory { RegistrarDeudaUseCase(get()) }
    factory { ListarDeudasUsuarioUseCase(get()) }
    factory { VerDetalleDeudaUseCase(get()) }


    factory { RegistrarAbonoUseCase(get(), get()) }
    factory { ListarAbonosPorDeudaUseCase(get(), get()) }

    single<DeudaRepository> { PostgresDeudaRepository() }
    single<AbonoRepository> { PostgresAbonoRepository() }


>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    single<CategoriaRepository> { PostgresCategoriaRepository() }
}
