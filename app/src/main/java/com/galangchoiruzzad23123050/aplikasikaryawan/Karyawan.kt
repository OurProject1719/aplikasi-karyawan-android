package com.galangchoiruzzad23123050.aplikasikaryawan

import java.io.Serializable

class Karyawan : Serializable {
    val id_karyawan: String = ""
    val nama_karyawan: String = ""
    val jenis_kelamin: String = ""
    val tgl_lahir: String = ""
    val jabatan: String = ""
    val alamat: String = ""
    val goldar: String = ""
    val nik: String = ""
    val no_telp: String = ""
    val tim: String = ""
    val email: String = ""
    val image: String = ""

    data class Karyawan(
        val id: String = "",
        val nama_karyawan: String = "",
        val jenis_kelamin: String = "",
        val tgl_lahir: String = "",
        val jabatan: String = "",
        val alamat: String = "",
        val goldar: String = "",
        val nik: String = "",
        val no_telp: String = "",
        val tim: String = "",
        val email: String = "",
        val image: String = ""
    ) : Serializable

}



