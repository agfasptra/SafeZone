package com.example.safezone.adapter

import android.database.Cursor
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.safezone.R

class BencanaAdapter(private val cursor: Cursor) :
    RecyclerView.Adapter<BencanaAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama = view.findViewById<TextView>(R.id.tvNamaBencana)
        val tvTanggal = view.findViewById<TextView>(R.id.tvTanggal)
        val tvLokasi = view.findViewById<TextView>(R.id.tvLokasi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bencana, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        cursor.moveToPosition(position)
        holder.tvNama.text = cursor.getString(1)
        holder.tvTanggal.text = cursor.getString(2)
        holder.tvLokasi.text = cursor.getString(3)
    }

    override fun getItemCount(): Int = cursor.count
}