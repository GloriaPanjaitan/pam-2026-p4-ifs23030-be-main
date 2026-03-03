package org.delcom.services

import io.ktor.http.*
import io.ktor.http.content.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.utils.io.jvm.javaio.copyTo
import org.delcom.data.AppException
import org.delcom.data.DataResponse
import org.delcom.data.SwordRequest
import org.delcom.helpers.ValidatorHelper
import org.delcom.repositories.ISwordRepository
import java.io.File
import java.util.*

class SwordService(private val swordRepository: ISwordRepository) {

    suspend fun getAllSwords(call: ApplicationCall) {
        val search = call.request.queryParameters["search"] ?: ""
        val swords = swordRepository.getSwords(search)

        val response = DataResponse(
            "success",
            "Berhasil mengambil daftar pedang",
            mapOf("swords" to swords)
        )
        call.respond(response)
    }

    suspend fun getSwordById(call: ApplicationCall) {
        val id = call.parameters["id"]
            ?: throw AppException(400, "ID pedang tidak boleh kosong!")

        val sword = swordRepository.getSwordById(id)
            ?: throw AppException(404, "Data pedang tidak tersedia!")

        call.respond(
            DataResponse(
                "success",
                "Berhasil mengambil data pedang",
                mapOf("sword" to sword)
            )
        )
    }

    private suspend fun getSwordRequest(call: ApplicationCall): SwordRequest {
        val swordReq = SwordRequest()
        val multipartData = call.receiveMultipart()

        multipartData.forEachPart { part ->
            when (part) {

                is PartData.FormItem -> {
                    when (part.name) {
                        "nama" -> swordReq.nama = part.value.trim()
                        "asal" -> swordReq.asal = part.value
                        "jenis" -> swordReq.jenis = part.value
                        "panjang" -> swordReq.panjang = part.value
                        "berat" -> swordReq.berat = part.value
                        "bahan" -> swordReq.bahan = part.value
                        "era" -> swordReq.era = part.value
                        "deskripsi" -> swordReq.deskripsi = part.value
                        "keunikan" -> swordReq.keunikan = part.value
                    }
                }

                is PartData.FileItem -> {

                    val ext = part.originalFileName
                        ?.substringAfterLast('.', "")
                        ?.let { if (it.isNotEmpty()) ".$it" else "" }
                        ?: ""

                    val fileName = UUID.randomUUID().toString() + ext

                    val uploadDir = File("uploads/swords").absoluteFile
                    uploadDir.mkdirs()

                    val file = File(uploadDir, fileName)

                    file.outputStream().use { output ->
                        part.provider().copyTo(output)
                    }

                    swordReq.gambar = file.absolutePath
                }

                else -> {}
            }

            part.dispose()
        }

        return swordReq
    }

    private fun validateSwordRequest(swordReq: SwordRequest) {
        val validator = ValidatorHelper(swordReq.toMap())

        validator.required("nama", "Nama pedang tidak boleh kosong")
        validator.required("asal", "Asal pedang tidak boleh kosong")
        validator.required("jenis", "Jenis pedang tidak boleh kosong")
        validator.required("panjang", "Panjang pedang tidak boleh kosong")
        validator.required("berat", "Berat pedang tidak boleh kosong")
        validator.required("bahan", "Bahan pedang tidak boleh kosong")
        validator.required("era", "Era pedang tidak boleh kosong")
        validator.required("deskripsi", "Deskripsi tidak boleh kosong")
        validator.required("keunikan", "Keunikan tidak boleh kosong")
        validator.required("gambar", "Gambar tidak boleh kosong")

        validator.validate()

        val file = File(swordReq.gambar)
        if (!file.exists()) {
            throw AppException(400, "Gambar pedang gagal diupload!")
        }
    }

    suspend fun createSword(call: ApplicationCall) {
        val swordReq = getSwordRequest(call)
        validateSwordRequest(swordReq)

        val exist = swordRepository.getSwordByName(swordReq.nama)
        if (exist != null) {
            File(swordReq.gambar).delete()
            throw AppException(409, "Pedang dengan nama ini sudah terdaftar!")
        }

        val swordId = swordRepository.addSword(swordReq.toEntity())

        call.respond(
            DataResponse(
                "success",
                "Berhasil menambahkan pedang",
                mapOf("swordId" to swordId)
            )
        )
    }

    suspend fun updateSword(call: ApplicationCall) {
        val id = call.parameters["id"]
            ?: throw AppException(400, "ID pedang tidak boleh kosong!")

        val oldSword = swordRepository.getSwordById(id)
            ?: throw AppException(404, "Data pedang tidak tersedia!")

        val swordReq = getSwordRequest(call)

        if (swordReq.gambar.isEmpty()) {
            swordReq.gambar = oldSword.gambar
        }

        validateSwordRequest(swordReq)

        if (swordReq.nama != oldSword.nama) {
            val exist = swordRepository.getSwordByName(swordReq.nama)
            if (exist != null) {
                File(swordReq.gambar).delete()
                throw AppException(409, "Pedang dengan nama ini sudah terdaftar!")
            }
        }

        if (swordReq.gambar != oldSword.gambar) {
            File(oldSword.gambar).delete()
        }

        val isUpdated = swordRepository.updateSword(id, swordReq.toEntity())

        if (!isUpdated) {
            throw AppException(400, "Gagal memperbarui data pedang!")
        }

        call.respond(
            DataResponse("success", "Berhasil mengubah data pedang", null)
        )
    }

    suspend fun deleteSword(call: ApplicationCall) {
        val id = call.parameters["id"]
            ?: throw AppException(400, "ID pedang tidak boleh kosong!")

        val oldSword = swordRepository.getSwordById(id)
            ?: throw AppException(404, "Data pedang tidak tersedia!")

        val isDeleted = swordRepository.removeSword(id)

        if (!isDeleted) {
            throw AppException(400, "Gagal menghapus data pedang!")
        }

        File(oldSword.gambar).delete()

        call.respond(
            DataResponse("success", "Berhasil menghapus data pedang", null)
        )
    }

    suspend fun getSwordImage(call: ApplicationCall) {
        val id = call.parameters["id"] ?: return call.respond(HttpStatusCode.BadRequest)

        val sword = swordRepository.getSwordById(id)
            ?: return call.respond(HttpStatusCode.NotFound)

        val file = File(sword.gambar)

        if (!file.exists()) {
            return call.respond(HttpStatusCode.NotFound)
        }

        call.respondFile(file)
    }
}