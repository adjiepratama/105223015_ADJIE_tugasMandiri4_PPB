package com.adjiepratama.tugasmandiri4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    private lateinit var tvNamaProfil: TextView
    private var namaTerbaru: String = ""

    private val editLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val namaBaru = result.data?.getStringExtra("HASIL_EDIT_NAMA")
            if (namaBaru != null) {
                tvNamaProfil.text = namaBaru
                namaTerbaru = namaBaru
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        tvNamaProfil = findViewById(R.id.tvNamaProfil)
        val btnEdit = findViewById<Button>(R.id.btnEdit)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnKembali = findViewById<Button>(R.id.btnKembali) // Deklarasi tombol baru

        namaTerbaru = intent.getStringExtra("EXTRA_NAMA") ?: "Nama Tidak Ditemukan"
        tvNamaProfil.text = namaTerbaru

        btnEdit.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            editLauncher.launch(intent)
        }

        btnShare.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Halo, lihat profil mahasiswa ini: $namaTerbaru")
            }
            startActivity(Intent.createChooser(shareIntent, "Bagikan Profil Via..."))
        }

        btnKembali.setOnClickListener {
            kembaliKeDaftar()
        }


        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                kembaliKeDaftar()
            }
        })
    }


    private fun kembaliKeDaftar() {
        val resultIntent = Intent().apply {
            putExtra("HASIL_EDIT_NAMA", namaTerbaru)
        }
        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}