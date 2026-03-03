package org.delcom.entities

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.serialization.Contextual
import kotlinx.serialization.Serializable
import java.util.UUID

@Serializable
data class Sword(
    var id: String = UUID.randomUUID().toString(),
    var nama: String,
    var gambar: String,
    var asal: String,
    var jenis: String,
    var panjang: String,
    var berat: String,
    var bahan: String,
    var era: String,
    var deskripsi: String,
    var keunikan: String,

    @Contextual
    val createdAt: Instant = Clock.System.now(),

    @Contextual
    var updatedAt: Instant = Clock.System.now(),
)