package org.delcom.entities

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Plant(
    val id: String? = null,
    val nama: String,
    val pathGambar: String,
    val deskripsi: String,
    val manfaat: String,
    val efekSamping: String,
    val createdAt: Instant,
    val updatedAt: Instant
)