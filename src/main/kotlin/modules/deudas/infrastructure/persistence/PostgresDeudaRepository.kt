package com.finanzasana.modules.deudas.infrastructure.persistence

import com.finanzasana.modules.deudas.domain.model.Deuda
import com.finanzasana.modules.deudas.domain.repository.DeudaRepository
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

class PostgresDeudaRepository : DeudaRepository {

<<<<<<< HEAD
    // ---------------------------
    //   MAPPER
    // ---------------------------
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    private fun toDomain(row: ResultRow): Deuda = Deuda(
        id = row[DeudaTable.id],
        concepto = row[DeudaTable.concepto],
        montoOriginal = row[DeudaTable.montoOriginal],
        saldoActual = row[DeudaTable.saldoActual],
        tasaInteres = row[DeudaTable.tasaInteres],
        fechaVencimiento = row[DeudaTable.fechaVencimiento],
        idCategoria = row[DeudaTable.idCategoria],
<<<<<<< HEAD
        idUsuario = row[DeudaTable.idUsuario],
        fotoBase64 = row[DeudaTable.foto],
        latitud = row[DeudaTable.latitud],
        longitud = row[DeudaTable.longitud]
    )

    // ---------------------------
    //   REGISTRAR DEUDA
    // ---------------------------
=======
        idUsuario = row[DeudaTable.idUsuario]
    )


>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    override suspend fun registrar(deuda: Deuda): Deuda = newSuspendedTransaction {

        val nuevoId = DeudaTable.insert {
            it[concepto] = deuda.concepto
            it[montoOriginal] = deuda.montoOriginal
            it[saldoActual] = deuda.saldoActual
            it[tasaInteres] = deuda.tasaInteres
            it[fechaVencimiento] = deuda.fechaVencimiento
            it[idCategoria] = deuda.idCategoria
            it[idUsuario] = deuda.idUsuario
<<<<<<< HEAD
            it[foto] = deuda.fotoBase64
            it[latitud] = deuda.latitud
            it[longitud] = deuda.longitud
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
        }[DeudaTable.id]

        DeudaTable
            .select { DeudaTable.id eq nuevoId }
            .map { toDomain(it) }
            .single()
    }

<<<<<<< HEAD
    // ---------------------------
    //   LISTAR DEUDAS POR USUARIO
    // ---------------------------
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    override suspend fun listarPorUsuario(idUsuario: Int): List<Deuda> = newSuspendedTransaction {
        DeudaTable
            .select { DeudaTable.idUsuario eq idUsuario }
            .orderBy(DeudaTable.fechaVencimiento, SortOrder.ASC)
            .map { toDomain(it) }
    }

<<<<<<< HEAD
    // ---------------------------
    //   VER DETALLE DE UNA DEUDA
    // ---------------------------
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    override suspend fun obtenerPorId(idDeuda: Int, idUsuario: Int): Deuda? = newSuspendedTransaction {
        DeudaTable
            .select {
                (DeudaTable.id eq idDeuda) and
                        (DeudaTable.idUsuario eq idUsuario)
            }
            .map { toDomain(it) }
            .singleOrNull()
    }

<<<<<<< HEAD
    // ---------------------------
    //   ACTUALIZAR SALDO
    // ---------------------------
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    override suspend fun actualizarSaldo(idDeuda: Int, nuevoSaldo: Double) = newSuspendedTransaction {
        DeudaTable.update({ DeudaTable.id eq idDeuda }) {
            it[saldoActual] = nuevoSaldo
        }
        Unit
    }

<<<<<<< HEAD
    // ---------------------------
    //   LIQUIDAR DEUDA
    // ---------------------------
=======

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    override suspend fun liquidar(idDeuda: Int) = newSuspendedTransaction {
        DeudaTable.update({ DeudaTable.id eq idDeuda }) {
            it[saldoActual] = 0.0
        }
        Unit
    }
<<<<<<< HEAD
    // ---------------------------
    //   ACTUALIZAR DEUDA
    // ---------------------------
    override suspend fun actualizar(deuda: Deuda): Boolean = newSuspendedTransaction {
        val rowsUpdated = DeudaTable.update({ 
            (DeudaTable.id eq (deuda.id ?: 0)) and (DeudaTable.idUsuario eq deuda.idUsuario) 
        }) {
            it[concepto] = deuda.concepto
            it[montoOriginal] = deuda.montoOriginal
            it[saldoActual] = deuda.saldoActual
            it[tasaInteres] = deuda.tasaInteres
            it[fechaVencimiento] = deuda.fechaVencimiento
            it[idCategoria] = deuda.idCategoria
            it[foto] = deuda.fotoBase64
            it[latitud] = deuda.latitud
            it[longitud] = deuda.longitud
        }
        rowsUpdated > 0
    }

    // ---------------------------
    //   ELIMINAR DEUDA
    // ---------------------------
    override suspend fun eliminar(idDeuda: Int, idUsuario: Int): Boolean = newSuspendedTransaction {
        // Primero eliminar los abonos asociados a la deuda
        AbonoTable.deleteWhere { AbonoTable.idDeuda eq idDeuda }
        
        // Luego eliminar la deuda en si
        val rowsDeleted = DeudaTable.deleteWhere { 
            (DeudaTable.id eq idDeuda) and (DeudaTable.idUsuario eq idUsuario) 
        }
        rowsDeleted > 0
    }
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
}
