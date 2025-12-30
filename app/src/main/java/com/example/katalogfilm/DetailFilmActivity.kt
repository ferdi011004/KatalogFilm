package com.example.katalogfilm

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailFilmActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_film)

        val imgPoster: ImageView = findViewById(R.id.imgPoster)
        val tvJudul: TextView = findViewById(R.id.tvTitle)
        val tvDeskripsi: TextView = findViewById(R.id.tvDeskripsi)

        val film = intent.getParcelableExtra<Film>("film")

        if (film != null) {
            tvJudul.text = film.title
            tvDeskripsi.text = film.description
            imgPoster.setImageResource(film.poster)
        }
    }
}
