package com.adjiepratama.tugasmandiri4

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class MainActivity : AppCompatActivity() {


    private val daftarMahasiswa = mutableListOf("Muhammad Adjie Pratama", "Ikhsan Nur Alif", "Zakha")
    private lateinit var adapter: ArrayAdapter<String>
    private var posisiYangDipilih = -1

    private val profileLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val namaBaru = result.data?.getStringExtra("HASIL_EDIT_NAMA")
            if (namaBaru != null && posisiYangDipilih != -1) {
                daftarMahasiswa[posisiYangDipilih] = namaBaru
                adapter.notifyDataSetChanged()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listView)
        val btnNotif = findViewById<Button>(R.id.btnNotif)


        adapter = object : ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, daftarMahasiswa) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = super.getView(position, convertView, parent) as android.widget.TextView
                view.setTextColor(android.graphics.Color.parseColor("#212121"))
                view.setPadding(40, 40, 40, 40)
                return view
            }
        }
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            posisiYangDipilih = position
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("EXTRA_NAMA", daftarMahasiswa[position])
            profileLauncher.launch(intent)
        }

        btnNotif.setOnClickListener {
            tampilkanNotifikasi()
        }
    }

    private fun tampilkanNotifikasi() {
        val channelId = "profil_channel"

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Notifikasi Profil",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.createNotificationChannel(channel)
        }

        val intent = Intent(this, ProfileActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("EXTRA_NAMA", "Adjie (Dari Notifikasi)")
        }

        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Profil Baru Ditambahkan!")
            .setContentText("Klik di sini untuk melihat detail profil.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
                return
            }
        }

        NotificationManagerCompat.from(this).notify(1001, builder.build())
    }
}