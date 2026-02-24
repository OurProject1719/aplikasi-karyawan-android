package com.galangchoiruzzad23123050.aplikasikaryawan.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.galangchoiruzzad23123050.aplikasikaryawan.Karyawan
import com.galangchoiruzzad23123050.aplikasikaryawan.R
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions

class KaryawanAdapter (private val list: List<Karyawan>,  private val listener: (Karyawan) -> Unit) :
    RecyclerView.Adapter<KaryawanAdapter.UserViewHolder>() {

    private val BASE_IMAGE_URL = "http://192.168.1.7:8001/crud_karyawan/images/"

    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvName)
        val tvEmail: TextView = itemView.findViewById(R.id.tvEmail)
        val imgUser: ImageView = itemView.findViewById(R.id.imgUser)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.items_karyawan, parent, false)
        return UserViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val karyawan = list[position]

        holder.tvName.text = karyawan.alamat
        holder.tvEmail.text = karyawan.email

        Glide.with(holder.itemView.context)
            .load(BASE_IMAGE_URL + karyawan.image)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_delete)
            .into(holder.imgUser)

        holder.itemView.setOnClickListener {
            listener(karyawan) // pass clicked Karyawan to HomeFragment
        }
    }
}