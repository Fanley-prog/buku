package com.example.app_buku_algi_fardan

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddPage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBatal = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnBatal)
        btnBatal.setOnClickListener {
            finish()
        }

        val btnSimpan = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnSimpanBuku)
        btnSimpan.setOnClickListener {
            val nama = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etNamaBuku).text.toString()
            val hargaStr = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etHargaBuku).text.toString()
            val kodeStr = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etKodeBuku).text.toString()
            val penerbit = findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.etPenerbit).text.toString()

            if (nama.isEmpty() || hargaStr.isEmpty() || kodeStr.isEmpty() || penerbit.isEmpty()) {
                android.widget.Toast.makeText(this, "Semua field harus diisi!", android.widget.Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val harga = hargaStr.toIntOrNull() ?: 0
            val kode = kodeStr.toIntOrNull() ?: 0

            val db = DatabaseHelper(this)
            val result = db.createBuku(nama, harga, kode, penerbit)

            if (result != -1L) {
                android.widget.Toast.makeText(this, "Buku berhasil disimpan", android.widget.Toast.LENGTH_SHORT).show()
                finish()
            } else {
                android.widget.Toast.makeText(this, "Gagal menyimpan buku", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }
}