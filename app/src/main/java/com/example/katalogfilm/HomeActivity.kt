package com.example.katalogfilm

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Button Daftar Film
        val btnFilm = findViewById<Button>(R.id.btnFilm)
        btnFilm.setOnClickListener {
            startActivity(Intent(this, FilmListActivity::class.java))
        }

        // Button Profil
        val btnProfile: ImageView = findViewById(R.id.btnProfile)
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
