package com.adjiepratama.tugasmandiri4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etEditNama = findViewById<EditText>(R.id.etEditNama)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val resultIntent = Intent().apply {
                putExtra("HASIL_EDIT_NAMA", etEditNama.text.toString())
            }

            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}