package com.galangchoiruzzad23123050.aplikasikaryawan.ui

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.galangchoiruzzad23123050.aplikasikaryawan.EditKaryawan
import com.galangchoiruzzad23123050.aplikasikaryawan.Karyawan
import com.galangchoiruzzad23123050.aplikasikaryawan.R
import com.galangchoiruzzad23123050.aplikasikaryawan.RetrofitClient
import com.galangchoiruzzad23123050.aplikasikaryawan.adapter.KaryawanAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.io.Serializable
import kotlin.jvm.java

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var recyclerView: RecyclerView
    private var karyawanList = ArrayList<Karyawan>()
    private lateinit var adapter: KaryawanAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = KaryawanAdapter(karyawanList)  { clickedKaryawan ->
            val intent = Intent(requireContext(), EditKaryawan::class.java)
            intent.putExtra("karyawan", clickedKaryawan as Serializable) // send Serializable object
            startActivity(intent)
        }
        recyclerView.adapter = adapter
        loadUsers()
    }

    private fun loadUsers() {
        RetrofitClient.instance.getKaryawan().enqueue(object : Callback<List<Karyawan>> {

            @SuppressLint("NotifyDataSetChanged")
            override fun onResponse(call: Call<List<Karyawan>>, response: Response<List<Karyawan>>) {
                if (response.isSuccessful && response.body() != null) {
                    karyawanList.clear()
                    karyawanList.addAll(response.body()!!)
                    adapter.notifyDataSetChanged()
                }
            }

            override fun onFailure(call: Call<List<Karyawan>>, t: Throwable) {
                Toast.makeText(requireContext(), t.message, Toast.LENGTH_LONG).show()
            }
        })
    }
}