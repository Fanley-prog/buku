package com.example.app_buku_algi_fardan

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "buku.db", null, 2) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("CREATE TABLE buku(id_buku INTEGER PRIMARY KEY AUTOINCREMENT, nama_buku TEXT, harga_buku INTEGER, kode_buku INTEGER, penerbit TEXT)")
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS buku")
        onCreate(db)
    }
    
    fun createBuku(nama_buku: String, harga_buku: Int, kode_buku: Int, penerbit: String): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put("nama_buku", nama_buku)
        values.put("harga_buku", harga_buku)
        values.put("kode_buku", kode_buku)
        values.put("penerbit", penerbit)

        return db.insert("buku", null, values)
    }

    fun getAllBuku(): List<Buku> {
        val listBuku = mutableListOf<Buku>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM buku", null)

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow("id_buku"))
                val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama_buku"))
                val harga = cursor.getInt(cursor.getColumnIndexOrThrow("harga_buku"))
                val kode = cursor.getInt(cursor.getColumnIndexOrThrow("kode_buku"))
                val penerbit = cursor.getString(cursor.getColumnIndexOrThrow("penerbit"))
                listBuku.add(Buku(id, nama, harga, kode, penerbit))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return listBuku
    }
}