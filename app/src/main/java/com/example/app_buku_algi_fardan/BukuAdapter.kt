package com.example.app_buku_algi_fardan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BukuAdapter(private val listBuku: List<Buku>) : RecyclerView.Adapter<BukuAdapter.BukuViewHolder>() {

    class BukuViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvNama: TextView = view.findViewById(R.id.tvNamaBuku)
        val tvHarga: TextView = view.findViewById(R.id.tvHargaBuku)
        val tvKode: TextView = view.findViewById(R.id.tvKodeBuku)
        val tvPenerbit: TextView = view.findViewById(R.id.tvPenerbit)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BukuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.listitem, parent, false)
        return BukuViewHolder(view)
    }

    override fun onBindViewHolder(holder: BukuViewHolder, position: Int) {
        val buku = listBuku[position]
        holder.tvNama.text = buku.nama
        holder.tvHarga.text = "Rp ${buku.harga}"
        holder.tvKode.text = "Kode: ${buku.kode}"
        holder.tvPenerbit.text = buku.penerbit
    }

    override fun getItemCount(): Int = listBuku.size
}
