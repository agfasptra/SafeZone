package com.example.safezone

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.safezone.database.DatabaseHelper

class InfoDaruratActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info_darurat)

        val tvInfo = findViewById<TextView>(R.id.tvInfo)
        val db = DatabaseHelper(this)

        val cursor = db.getAllBencana()

        if (cursor.count == 0) {
            db.insertBencana(
                jenis = "Gempa Bumi",
                tanggal = "10-12-2025",
                lokasi = "Yogyakarta"
            )

            db.insertBencana(
                jenis = "Banjir",
                tanggal = "05-12-2025",
                lokasi = "Bantul"
            )
        }

        val sb = StringBuilder()
        val data = db.getAllBencana()
        while (data.moveToNext()) {
            sb.append("- ")
            sb.append(data.getString(1))
            sb.append(" (")
            sb.append(data.getString(2))
            sb.append(")\n")
        }

        tvInfo.text = sb.toString()
        data.close()
    }
}