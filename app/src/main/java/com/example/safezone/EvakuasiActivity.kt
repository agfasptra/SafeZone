package com.example.safezone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.safezone.database.DatabaseHelper
import org.osmdroid.config.Configuration
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class EvakuasiActivity : AppCompatActivity() {

    private lateinit var mapView: MapView
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        Configuration.getInstance().userAgentValue = packageName

        setContentView(R.layout.activity_evakuasi)

        mapView = findViewById(R.id.map)
        mapView.setMultiTouchControls(true)

        dbHelper = DatabaseHelper(this)

        if (dbHelper.getAllEvakuasi().isEmpty()) {
            dbHelper.insertEvakuasi("Titik Evakuasi Alun-Alun Kidul", -7.813070, 110.363930)
            dbHelper.insertEvakuasi("Titik Evakuasi Stadion Mandala Krida", -7.801194, 110.389923)
            dbHelper.insertEvakuasi("Titik Evakuasi Tugu Jogja", -7.782889, 110.367083)
        }

        tampilkanTitikEvakuasi()
    }

    private fun tampilkanTitikEvakuasi() {
        val listEvakuasi = dbHelper.getAllEvakuasi()

        if (listEvakuasi.isNotEmpty()) {

            for (evakuasi in listEvakuasi) {
                val point = GeoPoint(evakuasi.latitude, evakuasi.longitude)

                val marker = Marker(mapView)
                marker.position = point
                marker.title = evakuasi.namaTempat
                marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)

                mapView.overlays.add(marker)
            }

            val jogjaCenter = GeoPoint(-7.795580, 110.369490)
            mapView.controller.setZoom(14.5)
            mapView.controller.setCenter(jogjaCenter)
        }
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }
}