package org.delcom.data

import kotlinx.serialization.Serializable
import org.delcom.entities.Sword

@Serializable
data class SwordRequest(
    var nama: String = "",
    var gambar: String = "",
    var asal: String = "",
    var jenis: String = "",
    var panjang: String = "",
    var berat: String = "",
    var bahan: String = "",
    var era: String = "",
    var deskripsi: String = "",
    var keunikan: String = "",
) {

    fun toMap(): Map<String, Any?> {
        return mapOf(
            "nama" to nama,
            "gambar" to gambar,
            "asal" to asal,
            "jenis" to jenis,
            "panjang" to panjang,
            "berat" to berat,
            "bahan" to bahan,
            "era" to era,
            "deskripsi" to deskripsi,
            "keunikan" to keunikan
        )
    }

    fun toEntity(): Sword {
        return Sword(
            nama = nama,
            gambar = gambar,
            asal = asal,
            jenis = jenis,
            panjang = panjang,
            berat = berat,
            bahan = bahan,
            era = era,
            deskripsi = deskripsi,
            keunikan = keunikan
        )
    }
}