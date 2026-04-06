package com.example.aplikasimahasiswa

import Mahasiswa
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi View
        val etNama = findViewById<EditText>(R.id.etNama)
        val etNim = findViewById<EditText>(R.id.etNim)
        val spProdi = findViewById<Spinner>(R.id.spProdi)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        val cbMakan = findViewById<CheckBox>(R.id.cbMakan)
        val cbTidur = findViewById<CheckBox>(R.id.cbTidur)
        val cbCoding = findViewById<CheckBox>(R.id.cbCoding)

        // Spinner data
        val prodiList = arrayOf("Informatika", "Sistem Informasi", "Teknik Komputer")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, prodiList)
        spProdi.adapter = adapter

        // Klik tombol
        btnSubmit.setOnClickListener {

            val nama = etNama.text.toString().trim()
            val nim = etNim.text.toString().trim()

            // VALIDASI
            if (nama.isEmpty() || nim.isEmpty()) {
                Toast.makeText(this, "Nama dan NIM wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Gender
            val gender = when (rgGender.checkedRadioButtonId) {
                R.id.rbLaki -> "Laki-laki"
                R.id.rbPerempuan -> "Perempuan"
                else -> "Tidak dipilih"
            }

            // Hobi
            val hobiList = mutableListOf<String>()
            if (cbMakan.isChecked) hobiList.add("Makan")
            if (cbTidur.isChecked) hobiList.add("Tidur")
            if (cbCoding.isChecked) hobiList.add("Coding")

            val hobi = if (hobiList.isEmpty()) "-" else hobiList.joinToString(", ")

            // Object Parcelable
            val data = Mahasiswa(nama, nim, spProdi.selectedItem.toString(), gender, hobi)

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_MHS", data)
            startActivity(intent)
        }
    }
}