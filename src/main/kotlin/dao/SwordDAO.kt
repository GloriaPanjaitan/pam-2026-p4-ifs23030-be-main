package org.delcom.dao

import org.delcom.tables.SwordTable
import org.jetbrains.exposed.dao.Entity
import org.jetbrains.exposed.dao.EntityClass
import org.jetbrains.exposed.dao.id.EntityID
import java.util.UUID

class SwordDAO(id: EntityID<UUID>) : Entity<UUID>(id) {

    companion object : EntityClass<UUID, SwordDAO>(SwordTable)

    var nama by SwordTable.nama
    var gambar by SwordTable.gambar
    var asal by SwordTable.asal
    var jenis by SwordTable.jenis
    var panjang by SwordTable.panjang
    var berat by SwordTable.berat
    var bahan by SwordTable.bahan
    var era by SwordTable.era
    var deskripsi by SwordTable.deskripsi
    var keunikan by SwordTable.keunikan
    var createdAt by SwordTable.createdAt
    var updatedAt by SwordTable.updatedAt
}