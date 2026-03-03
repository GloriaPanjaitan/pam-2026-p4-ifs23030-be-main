package org.delcom.data

import kotlinx.serialization.Serializable
import kotlinx.datetime.Clock
import org.delcom.entities.Plant

@Serializable
data class PlantRequest(
    var nama: String = "",
    var pathGambar: String = "",
    var deskripsi: String = "",
    var manfaat: String = "",
    var efekSamping: String = ""
) {

    fun toMap(): Map<String, Any?> {
        return mapOf(
            "nama" to nama,
            "pathGambar" to pathGambar,
            "deskripsi" to deskripsi,
            "manfaat" to manfaat,
            "efekSamping" to efekSamping
        )
    }

    fun toEntity(id: String? = null): Plant {
        val now = Clock.System.now()

        return Plant(
            id = id,
            nama = nama,
            pathGambar = pathGambar,
            deskripsi = deskripsi,
            manfaat = manfaat,
            efekSamping = efekSamping,
            createdAt = now,
            updatedAt = now
        )
    }
}