package com.example.app_buku_algi_fardan

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.LinearLayout
import android.widget.Toast

class MainPage : AppCompatActivity() {
    private lateinit var rvBuku: RecyclerView
    private lateinit var layoutHome: LinearLayout
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_page)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db = DatabaseHelper(this)
        rvBuku = findViewById(R.id.rvBuku)
        layoutHome = findViewById(R.id.layoutHome)
        rvBuku.layoutManager = LinearLayoutManager(this)

        showDaftarBuku()

        val btnTambahBuku = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnTambahBuku)
        btnTambahBuku.setOnClickListener {
            val intent = android.content.Intent(this, AddPage::class.java)
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menu_home -> {
                showHome()
                return true
            }
            R.id.menu_exit -> {
                finishAffinity()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }

    private fun showHome() {
        layoutHome.visibility = View.VISIBLE
        rvBuku.visibility = View.GONE
    }

    private fun showDaftarBuku() {
        layoutHome.visibility = View.GONE
        rvBuku.visibility = View.VISIBLE
        updateList()
    }

    override fun onResume() {
        super.onResume()
        if (rvBuku.visibility == View.VISIBLE) {
            updateList()
        }
    }

    private fun updateList() {
        val listBuku = db.getAllBuku()
        if (listBuku.isEmpty()) {
            layoutHome.visibility = View.VISIBLE
            rvBuku.visibility = View.GONE
        } else {
            layoutHome.visibility = View.GONE
            rvBuku.visibility = View.VISIBLE
            val adapter = BukuAdapter(listBuku)
            rvBuku.adapter = adapter
        }
    }
}