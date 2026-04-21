package com.finanzasana.modules.deudas.infrastructure.persistence

import com.finanzasana.modules.usuarios.infrastructure.persistence.UsuarioTable
import org.jetbrains.exposed.sql.Table
import org.jetbrains.exposed.sql.javatime.datetime

object AbonoTable : Table("abonos") {

    val id = integer("id").autoIncrement()

<<<<<<< HEAD
    // Relación con la deuda
    val idDeuda = integer("id_deuda")
        .references(DeudaTable.id)

    // Relación con el usuario que hizo el abono
=======
    val idDeuda = integer("id_deuda")
        .references(DeudaTable.id)

>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    val idUsuario = integer("id_usuario")
        .references(UsuarioTable.id)

    val monto = double("monto")

<<<<<<< HEAD
    // Fecha del abono usando timestamp nativo
=======
>>>>>>> 050487175203542f50ebf1312c1ee24f6f37235a
    val fecha = datetime("fecha")

    override val primaryKey = PrimaryKey(id)
}
