package com.audy.pendaftaranevent

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etNama = findViewById<EditText>(R.id.etNama)
        val etUsia = findViewById<EditText>(R.id.etUsia)
        val btnKirim = findViewById<Button>(R.id.btnKirim)
        val btnInfo = findViewById<Button>(R.id.btnInfo)

        // Explicit Intent + validasi
        btnKirim.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val usiaText = etUsia.text.toString().trim()

            // Validasi kolom kosong
            if (nama.isEmpty() || usiaText.isEmpty()) {
                if (nama.isEmpty()) etNama.error = "Nama wajib diisi!"
                if (usiaText.isEmpty()) etUsia.error = "Usia wajib diisi!"
                Toast.makeText(this, "Lengkapi semua data terlebih dahulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi usia: harus angka valid dan tidak minus/nol
            val usia = usiaText.toIntOrNull()
            if (usia == null || usia <= 0 || usia > 120) {
                etUsia.error = "Usia harus angka antara 1 - 120!"
                Toast.makeText(this, "Usia tidak valid!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Kirim String + Integer sekaligus
            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("EXTRA_NAMA", nama)
            intent.putExtra("EXTRA_USIA", usia)
            startActivity(intent)
        }

        // Implicit Intent (buka web / Instagram)
        btnInfo.setOnClickListener {
            val url = "https://akprind.ac.id" // ganti dengan link event / Instagram
            startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
        }
    }
}