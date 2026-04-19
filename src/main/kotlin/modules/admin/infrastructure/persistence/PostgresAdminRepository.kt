package com.finanzasana.modules.admin.infrastructure.persistence

import com.finanzasana.modules.admin.domain.model.AdminMetrics
import com.finanzasana.modules.admin.domain.model.ActividadAdmin
import com.finanzasana.modules.admin.domain.model.UserAdmin
import com.finanzasana.modules.admin.domain.repository.AdminRepository
import com.finanzasana.modules.deudas.infrastructure.persistence.DeudaTable
import com.finanzasana.modules.deudas.infrastructure.persistence.AbonoTable
import com.finanzasana.modules.usuarios.infrastructure.persistence.UsuarioTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction
import java.time.LocalDateTime

class PostgresAdminRepository : AdminRepository {


    override suspend fun obtenerMetricas(): AdminMetrics = newSuspendedTransaction {

        val usuariosTotales = UsuarioTable
            .selectAll()
            .count()
            .toInt()

        val montoGlobal = DeudaTable
            .slice(DeudaTable.saldoActual)
            .selectAll()
            .sumOf { it[DeudaTable.saldoActual] }

        val deudasVencidas = DeudaTable
            .select { DeudaTable.fechaVencimiento lessEq LocalDateTime.now().toLocalDate() }
            .count()
            .toInt()

        AdminMetrics(
            usuariosTotales = usuariosTotales,
            montoGlobal = montoGlobal,
            deudasVencidas = deudasVencidas
        )
    }



    override suspend fun obtenerActividadReciente(): List<ActividadAdmin> = newSuspendedTransaction {
        (AbonoTable innerJoin UsuarioTable)
            .selectAll()
            .orderBy(AbonoTable.fecha, SortOrder.DESC)
            .limit(10)
            .map { row ->
                val montoStr = String.format("%.2f", row[AbonoTable.monto])
                ActividadAdmin(
                    usuario = row[UsuarioTable.nombre],
                    accion = "registró un abono de $$montoStr",
                    fecha = row[AbonoTable.fecha]
                )
            }
    }


    override suspend fun obtenerUsuariosAdmin(): List<UserAdmin> = newSuspendedTransaction {

        (UsuarioTable leftJoin DeudaTable)
            .slice(
                UsuarioTable.id,
                UsuarioTable.nombre,
                UsuarioTable.email,
                DeudaTable.id.count()
            )
            .selectAll()
            .groupBy(UsuarioTable.id)
            .map { row ->
                UserAdmin(
                    id = row[UsuarioTable.id],
                    nombre = row[UsuarioTable.nombre],
                    email = row[UsuarioTable.email],
                    totalDeudas = row[DeudaTable.id.count()].toInt()
                )
            }
    }

}
