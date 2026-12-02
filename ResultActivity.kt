package com.audy.pendaftaranevent

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvHasil = findViewById<TextView>(R.id.tvHasil)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val nama = intent.getStringExtra("EXTRA_NAMA") ?: "-"
        val usia = intent.getIntExtra("EXTRA_USIA", 0)

        tvHasil.text = getString(R.string.hasil, nama, usia)

        btnKembali.setOnClickListener {
            Toast.makeText(this, "Kembali ke menu utama", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}