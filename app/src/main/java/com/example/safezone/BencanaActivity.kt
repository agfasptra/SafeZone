package com.example.safezone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.safezone.adapter.BencanaAdapter
import com.example.safezone.database.DatabaseHelper

class BencanaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bencana)

        val recyclerView = findViewById<RecyclerView>(R.id.rvBencana)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val db = DatabaseHelper(this)

        // ISI DATA DUMMY JIKA KOSONG
        val check = db.getAllBencana()
        if (check.count == 0) {
            db.insertBencana("Gempa Bumi", "12-12-2024", "Yogyakarta")
            db.insertBencana("Banjir", "05-01-2025", "Sleman")
            db.insertBencana("Erupsi Merapi", "20-02-2025", "Kaliurang")
        }
        check.close()

        recyclerView.adapter = BencanaAdapter(db.getAllBencana())
    }
}