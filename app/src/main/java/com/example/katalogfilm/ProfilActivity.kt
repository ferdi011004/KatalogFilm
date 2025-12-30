package com.example.katalogfilm

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvCancel: TextView
    private lateinit var tvLogout: TextView
    private lateinit var tvAbout: TextView
    private lateinit var imgProfile: ImageView
    private lateinit var etName: EditText
    private lateinit var etUsername: EditText
    private lateinit var etPhone: EditText
    private lateinit var etEmail: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        // Bind views
        tvCancel = findViewById(R.id.tvCancel)
        tvLogout = findViewById(R.id.tvLogout)
        tvAbout = findViewById(R.id.tvAbout)
        imgProfile = findViewById(R.id.imgProfile)
        etName = findViewById(R.id.etName)
        etUsername = findViewById(R.id.etUsername)
        etPhone = findViewById(R.id.etPhone)
        etEmail = findViewById(R.id.etEmail)

        // Cancel button
        tvCancel.setOnClickListener {
            finish() // Kembali ke activity sebelumnya
        }

        // Logout button
        tvLogout.setOnClickListener {
            // Misal logout: kembali ke LoginActivity
            Toast.makeText(this, "Logout berhasil", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }

        // About button
        tvAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }


        // Klik gambar profil (misal edit profil)
        imgProfile.setOnClickListener {
            Toast.makeText(this, "Klik gambar profil", Toast.LENGTH_SHORT).show()
        }
    }
}
