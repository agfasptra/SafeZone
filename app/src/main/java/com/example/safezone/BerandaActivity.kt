package com.example.safezone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class BerandaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_beranda)

        val btnPetaEvakuasi: Button = findViewById(R.id.btnPetaEvakuasi)
        val btnPeringatanDini: Button = findViewById(R.id.btnPeringatanDini)
        val btnProfil: Button = findViewById(R.id.btnProfil)

        btnPetaEvakuasi.setOnClickListener {
            startActivity(Intent(this, EvakuasiActivity::class.java))
        }

        btnPeringatanDini.setOnClickListener {
            startActivity(Intent(this, BencanaActivity::class.java))
        }

        btnProfil.setOnClickListener {
            startActivity(Intent(this, ProfilActivity::class.java))
        }
    }
}