package com.galangchoiruzzad23123050.aplikasikaryawan

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.File
import java.util.Calendar

class EditKaryawan : AppCompatActivity() {
    private lateinit var imageUri: Uri
    lateinit var id_karyawan: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_karyawan)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnPick = findViewById<Button>(R.id.btnPick)
        val btnUpdate = findViewById<Button>(R.id.btnUpdate)
        val btnDate = findViewById<Button>(R.id.btnDate)

        val etName = findViewById<EditText>(R.id.etName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etIDCard = findViewById<EditText>(R.id.etIDCard)
        val etBirthDate = findViewById<EditText>(R.id.etBirthDate)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etDepartment = findViewById<EditText>(R.id.etDepartment)
        val etTeam = findViewById<EditText>(R.id.etTeam)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val SpinnerGender = findViewById<Spinner>(R.id.spinnerGender)
        val SpinnerBloodType = findViewById<Spinner>(R.id.spinnerBloodType)

        val imgView = findViewById<ImageView>(R.id.imgPreview)

        val selectedGender = SpinnerGender.selectedItem.toString()
        val selectedBloodType = SpinnerBloodType.selectedItem.toString()

        val karyawan = intent.getSerializableExtra("karyawan") as? Karyawan

        if (karyawan != null) {
            id_karyawan = karyawan.id_karyawan
            etName.setText(karyawan.nama_karyawan)
            etEmail.setText(karyawan.email)
            etPhone.setText(karyawan.no_telp)
            etTeam.setText(karyawan.tim)
            etDepartment.setText(karyawan.jabatan)
            etAddress.setText(karyawan.alamat)
            etBirthDate.setText(karyawan.tgl_lahir)
            etIDCard.setText(karyawan.nik)


            Glide.with(this)
                .load( "http://192.168.1.7:8001/crud_karyawan/images/" + karyawan.image)
                .placeholder(R.drawable.ic_menu_camera)
                .into(imgView)
        }

        btnPick.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, 1)
        }

        btnDate.setOnClickListener {

            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->

                    val monthFixed = selectedMonth + 1
                    val date =
                        "$selectedYear-$monthFixed-$selectedDay"

                    etBirthDate.setText(date)
                },
                year,
                month,
                day
            )

            datePickerDialog.show()
        }

        btnUpdate.setOnClickListener {

            val inputStream = contentResolver.openInputStream(imageUri)!!
            val file = File(cacheDir, "upload_image.jpg")

            file.outputStream().use { output ->
                inputStream.copyTo(output)
            }

            val requestFile =
                file.asRequestBody("image/*".toMediaTypeOrNull())

            val body =
                MultipartBody.Part.createFormData("image", file.name, requestFile)

            val idPart =
                id_karyawan.toRequestBody("text/plain".toMediaTypeOrNull())

            val namePart =
                etName.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val genderPart =
                selectedGender
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val birthDatePart =
                etBirthDate.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val departmentPart =
                etDepartment.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val addressPart =
                etAddress.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val bloodTypePart =
                selectedBloodType
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val IDCardPart =
                etIDCard.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val phonePart =
                etPhone.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val emailPart =
                etEmail.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            val teamPart =
                etTeam.text.toString()
                    .toRequestBody("text/plain".toMediaTypeOrNull())

            lifecycleScope.launch {
                RetrofitClient.instance.updateUser(idPart, namePart, genderPart, birthDatePart, departmentPart, addressPart, bloodTypePart, IDCardPart, phonePart, emailPart, teamPart, body).enqueue(object:
                    Callback<ResponseBody> {

                    override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                        if(response.isSuccessful){
                            Toast.makeText(this@EditKaryawan, "User update successfully", Toast.LENGTH_SHORT).show()
                            finish()
                        } else {
                            Toast.makeText(this@EditKaryawan, "Create failed: ${response.code()}", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                        Toast.makeText(this@EditKaryawan, "Error: ${t.message}", Toast.LENGTH_LONG).show()
                    }
                })


            }
        }
    }

    @Deprecated("This method has been deprecated in favor of using the Activity Result API\n      " +
            "which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      " +
            "contracts for common intents available in\n      " +
            "{@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      " +
            "testing, and allow receiving results in separate, testable classes independent from your\n     " +
            " activity. Use\n     " +
            " {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      " +
            "with the appropriate {@link ActivityResultContract} and handling the result in the\n      " +
            "{@link ActivityResultCallback#onActivityResult(Object) callback}.")

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 1 && resultCode == RESULT_OK) {
            imageUri = data!!.data!!
            findViewById<ImageView>(R.id.imgPreview).setImageURI(imageUri)
        }
    }
}