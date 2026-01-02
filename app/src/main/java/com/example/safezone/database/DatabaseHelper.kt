package com.example.safezone.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.safezone.model.Evakuasi

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "safezone.db"
        private const val DATABASE_VERSION = 3

        private const val COL_ID = "id"

        // === EVAKUASI ===
        private const val TABLE_EVA = "titik_evakuasi"
        private const val COL_NAMA = "nama"
        private const val COL_LAT = "latitude"
        private const val COL_LNG = "longitude"

        // === BENCANA ===
        private const val TABLE_BENCANA = "bencana"
        private const val COL_JENIS = "jenis"
        private const val COL_TANGGAL = "tanggal"
        private const val COL_LOKASI = "lokasi"

        // === PROFIL ===
        private const val TABLE_PROFIL = "profil"
        private const val COL_EMAIL = "email"
        private const val COL_HP = "hp"
        private const val COL_ALAMAT = "alamat"
    }

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE $TABLE_EVA (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT,
                $COL_LAT REAL,
                $COL_LNG REAL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_BENCANA (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_JENIS TEXT,
                $COL_TANGGAL TEXT,
                $COL_LOKASI TEXT
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $TABLE_PROFIL (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NAMA TEXT,
                $COL_EMAIL TEXT,
                $COL_HP TEXT,
                $COL_ALAMAT TEXT
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EVA")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_BENCANA")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_PROFIL")
        onCreate(db)
    }

    // ================= EVAKUASI =================
    fun insertEvakuasi(nama: String, lat: Double, lng: Double) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, nama)
            put(COL_LAT, lat)
            put(COL_LNG, lng)
        }
        db.insert(TABLE_EVA, null, values)
        db.close()
    }

    fun getAllEvakuasi(): List<Evakuasi> {
        val list = mutableListOf<Evakuasi>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_EVA", null)

        if (cursor.moveToFirst()) {
            do {
                list.add(
                    Evakuasi(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getDouble(2),
                        cursor.getDouble(3)
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        db.close()
        return list
    }

    // ================= BENCANA =================
    fun insertBencana(jenis: String, tanggal: String, lokasi: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_JENIS, jenis)
            put(COL_TANGGAL, tanggal)
            put(COL_LOKASI, lokasi)
        }
        db.insert(TABLE_BENCANA, null, values)
        db.close()
    }

    fun getAllBencana(): Cursor {
        return readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_BENCANA ORDER BY $COL_TANGGAL DESC",
            null
        )
    }

    // ================= PROFIL =================
    fun insertProfil(nama: String, email: String, hp: String, alamat: String) {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NAMA, nama)
            put(COL_EMAIL, email)
            put(COL_HP, hp)
            put(COL_ALAMAT, alamat)
        }
        db.insert(TABLE_PROFIL, null, values)
        db.close()
    }

    fun getProfil(): Cursor {
        return readableDatabase.rawQuery(
            "SELECT * FROM $TABLE_PROFIL LIMIT 1",
            null
        )
    }
}