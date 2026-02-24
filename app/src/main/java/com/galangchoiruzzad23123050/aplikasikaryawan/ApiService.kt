package com.galangchoiruzzad23123050.aplikasikaryawan

import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @Multipart
    @POST("create.php")
    fun createUser(
        @Part("nama_karyawan") nama_karyawan: RequestBody,
        @Part("jenis_kelamin") jenis_kelamin: RequestBody,
        @Part("tgl_lahir") tgl_lahir: RequestBody,
        @Part("jabatan") jabatan: RequestBody,
        @Part("alamat") alamat: RequestBody,
        @Part("goldar") goldar: RequestBody,
        @Part("nik") nik: RequestBody,
        @Part("no_telp") no_telp: RequestBody,
        @Part("email") email: RequestBody,
        @Part("tim") tim: RequestBody,
        @Part image: MultipartBody.Part
    ): Call<ResponseBody>

    @GET("read.php")
    fun getKaryawan(): Call<List<Karyawan>>

    @Multipart
    @POST("update.php")
    fun updateUser(
        @Part("id_karyawan") id_karyawan: RequestBody,
        @Part("nama_karyawan") nama_karyawan: RequestBody,
        @Part("jenis_kelamin") jenis_kelamin: RequestBody,
        @Part("tgl_lahir") tgl_lahir: RequestBody,
        @Part("jabatan") jabatan: RequestBody,
        @Part("alamat") alamat: RequestBody,
        @Part("goldar") goldar: RequestBody,
        @Part("nik") nik: RequestBody,
        @Part("no_telp") no_telp: RequestBody,
        @Part("email") email: RequestBody,
        @Part("tim") tim: RequestBody,
        @Part image: MultipartBody.Part
    ): Call<ResponseBody>

    @POST("delete.php")
    fun deleteUser(
        @Part("id_karyawan") id_karyawan: RequestBody,
    ): Call<ResponseBody>

}