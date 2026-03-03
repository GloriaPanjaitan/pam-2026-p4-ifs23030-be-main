package org.delcom.tables

import org.jetbrains.exposed.dao.id.UUIDTable
import org.jetbrains.exposed.sql.kotlin.datetime.timestamp

object SwordTable : UUIDTable("swords") {

    val nama = varchar("nama", 150)
    val gambar = varchar("gambar", 255) // simpan path atau URL gambar
    val asal = varchar("asal", 100) // negara atau budaya
    val jenis = varchar("jenis", 100) // katana, longsword, rapier, dll
    val panjang = varchar("panjang", 50) // misalnya 100 cm
    val berat = varchar("berat", 50) // misalnya 1.2 kg
    val bahan = varchar("bahan", 150) // baja karbon, damascus steel, dll
    val era = varchar("era", 100) // abad atau periode sejarah
    val deskripsi = text("deskripsi")
    val keunikan = text("keunikan")
    val createdAt = timestamp("created_at")
    val updatedAt = timestamp("updated_at")
}