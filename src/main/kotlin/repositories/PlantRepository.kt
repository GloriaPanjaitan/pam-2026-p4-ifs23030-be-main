package org.delcom.repositories

import org.delcom.dao.PlantDAO
import org.delcom.entities.Plant
import org.delcom.helpers.plantDaoToModel
import org.delcom.helpers.suspendTransaction
import org.delcom.tables.PlantTable
import org.jetbrains.exposed.sql.SortOrder
import org.jetbrains.exposed.sql.deleteWhere
import org.jetbrains.exposed.sql.lowerCase
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.SqlExpressionBuilder.like
import java.util.UUID

class PlantRepository : IPlantRepository {

    override suspend fun getPlants(search: String): List<Plant> = suspendTransaction {

        if (search.isBlank()) {
            PlantDAO.all()
                .orderBy(PlantTable.createdAt to SortOrder.DESC)
                .limit(20)
                .map(::plantDaoToModel)
        } else {

            val keyword = "%${search.lowercase()}%"

            PlantDAO.find {
                PlantTable.nama.lowerCase() like keyword
            }
                .orderBy(PlantTable.nama to SortOrder.ASC)
                .limit(20)
                .map(::plantDaoToModel)
        }
    }

    override suspend fun getPlantById(id: String): Plant? = suspendTransaction {

        val uuid = runCatching { UUID.fromString(id) }.getOrNull()
            ?: return@suspendTransaction null

        PlantDAO.find { PlantTable.id eq uuid }
            .limit(1)
            .map(::plantDaoToModel)
            .firstOrNull()
    }

    override suspend fun getPlantByName(name: String): Plant? = suspendTransaction {

        PlantDAO.find { PlantTable.nama eq name }
            .limit(1)
            .map(::plantDaoToModel)
            .firstOrNull()
    }

    override suspend fun addPlant(plant: Plant): String = suspendTransaction {

        val plantDAO = PlantDAO.new {
            nama = plant.nama
            pathGambar = plant.pathGambar
            deskripsi = plant.deskripsi
            manfaat = plant.manfaat
            efekSamping = plant.efekSamping
            createdAt = plant.createdAt
            updatedAt = plant.updatedAt
        }

        plantDAO.id.value.toString()
    }

    override suspend fun updatePlant(id: String, newPlant: Plant): Boolean = suspendTransaction {

        val uuid = runCatching { UUID.fromString(id) }.getOrNull()
            ?: return@suspendTransaction false

        val plantDAO = PlantDAO.find { PlantTable.id eq uuid }
            .limit(1)
            .firstOrNull()

        if (plantDAO != null) {
            plantDAO.nama = newPlant.nama
            plantDAO.pathGambar = newPlant.pathGambar
            plantDAO.deskripsi = newPlant.deskripsi
            plantDAO.manfaat = newPlant.manfaat
            plantDAO.efekSamping = newPlant.efekSamping
            plantDAO.updatedAt = newPlant.updatedAt
            true
        } else {
            false
        }
    }

    override suspend fun removePlant(id: String): Boolean = suspendTransaction {

        val uuid = runCatching { UUID.fromString(id) }.getOrNull()
            ?: return@suspendTransaction false

        val rowsDeleted = PlantTable.deleteWhere {
            PlantTable.id eq uuid
        }

        rowsDeleted == 1
    }
}