package org.delcom.repositories

import org.delcom.dao.SwordDAO
import org.delcom.entities.Sword
import org.delcom.helpers.swordDaoToModel
import org.delcom.helpers.suspendTransaction
import org.delcom.tables.SwordTable
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.lowerCase
import java.util.UUID

class SwordRepository : ISwordRepository {

    override suspend fun getSwords(search: String): List<Sword> = suspendTransaction {
        if (search.isBlank()) {
            SwordDAO.all()
                .orderBy(SwordTable.createdAt to SortOrder.DESC)
                .limit(20)
                .map(::swordDaoToModel)
        } else {
            val keyword = "%${search.lowercase()}%"

            SwordDAO
                .find {
                    SwordTable.nama.lowerCase() like keyword
                }
                .orderBy(SwordTable.nama to SortOrder.ASC)
                .limit(20)
                .map(::swordDaoToModel)
        }
    }

    override suspend fun getSwordById(id: String): Sword? = suspendTransaction {
        SwordDAO
            .find { SwordTable.id eq UUID.fromString(id) }
            .limit(1)
            .map(::swordDaoToModel)
            .firstOrNull()
    }

    override suspend fun getSwordByName(nama: String): Sword? = suspendTransaction {
        SwordDAO
            .find { SwordTable.nama eq nama }
            .limit(1)
            .map(::swordDaoToModel)
            .firstOrNull()
    }

    override suspend fun addSword(sword: Sword): String = suspendTransaction {
        val swordDAO = SwordDAO.new {
            nama = sword.nama
            gambar = sword.gambar
            asal = sword.asal
            jenis = sword.jenis
            panjang = sword.panjang
            berat = sword.berat
            bahan = sword.bahan
            era = sword.era
            deskripsi = sword.deskripsi
            keunikan = sword.keunikan
            createdAt = sword.createdAt
            updatedAt = sword.updatedAt
        }

        swordDAO.id.value.toString()
    }

    override suspend fun updateSword(id: String, newSword: Sword): Boolean = suspendTransaction {
        val swordDAO = SwordDAO
            .find { SwordTable.id eq UUID.fromString(id) }
            .limit(1)
            .firstOrNull()

        if (swordDAO != null) {
            swordDAO.nama = newSword.nama
            swordDAO.gambar = newSword.gambar
            swordDAO.asal = newSword.asal
            swordDAO.jenis = newSword.jenis
            swordDAO.panjang = newSword.panjang
            swordDAO.berat = newSword.berat
            swordDAO.bahan = newSword.bahan
            swordDAO.era = newSword.era
            swordDAO.deskripsi = newSword.deskripsi
            swordDAO.keunikan = newSword.keunikan
            swordDAO.updatedAt = newSword.updatedAt
            true
        } else {
            false
        }
    }

    override suspend fun removeSword(id: String): Boolean = suspendTransaction {
        val rowsDeleted = SwordTable.deleteWhere {
            SwordTable.id eq UUID.fromString(id)
        }
        rowsDeleted == 1
    }
}