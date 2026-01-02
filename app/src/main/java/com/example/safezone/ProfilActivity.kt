package com.example.safezone

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.safezone.database.DatabaseHelper

class ProfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val db = DatabaseHelper(this)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvEmail = findViewById<TextView>(R.id.tvEmail)
        val tvHp = findViewById<TextView>(R.id.tvHp)
        val tvAlamat = findViewById<TextView>(R.id.tvAlamat)

        val cursor = db.getProfil()
        if (cursor.moveToFirst()) {
            tvNama.text = cursor.getString(1)
            tvEmail.text = cursor.getString(2)
            tvHp.text = cursor.getString(3)
            tvAlamat.text = cursor.getString(4)
        } else {
            db.insertProfil(
                "Pengguna SafeZone",
                "user@agfa saputra",
                "08xxxxxxxx",
                "Yogyakarta"
            )
            recreate()
        }
        cursor.close()
    }
}