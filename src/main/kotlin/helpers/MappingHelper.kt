package org.delcom.helpers

import kotlinx.coroutines.Dispatchers
import org.delcom.dao.PlantDAO
import org.delcom.dao.SwordDAO
import org.delcom.entities.Plant
import org.delcom.entities.Sword
import org.jetbrains.exposed.sql.Transaction
import org.jetbrains.exposed.sql.transactions.experimental.newSuspendedTransaction

suspend fun <T> suspendTransaction(block: Transaction.() -> T): T =
    newSuspendedTransaction(Dispatchers.IO, statement = block)

// ================= SWORD =================
fun swordDaoToModel(dao: SwordDAO) = Sword(
    id = dao.id.value.toString(),
    nama = dao.nama,
    gambar = dao.gambar,
    asal = dao.asal,
    jenis = dao.jenis,
    panjang = dao.panjang,
    berat = dao.berat,
    bahan = dao.bahan,
    era = dao.era,
    deskripsi = dao.deskripsi,
    keunikan = dao.keunikan,
    createdAt = dao.createdAt,
    updatedAt = dao.updatedAt
)

// ================= PLANT =================
fun plantDaoToModel(dao: PlantDAO) = Plant(
    id = dao.id.value.toString(),
    nama = dao.nama,
    pathGambar = dao.pathGambar,
    deskripsi = dao.deskripsi,
    manfaat = dao.manfaat,
    efekSamping = dao.efekSamping,
    createdAt = dao.createdAt,
    updatedAt = dao.updatedAt
)