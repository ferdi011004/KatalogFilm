package com.example.katalogfilm

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.ImageView

class FilmListActivity : AppCompatActivity() {

    private lateinit var recyclerFilm: RecyclerView
    private val filmList = mutableListOf<Film>()
    private val favoriteList = mutableListOf<Film>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_film_list)

        recyclerFilm = findViewById(R.id.recyclerFilm)
        val btnFavoriteActivity: ImageView = findViewById(R.id.btnFavoriteActivity)
        val btnDashboard: Button = findViewById(R.id.btnDashboard)

        // Dummy film
        filmList.add(
            Film(
                "Shadow Strike",
                "Film aksi penuh ketegangan tentang agen rahasia yang harus menghentikan sindikat kriminal global.",
                "2024",
                8.5,
                R.drawable.film1,
                false
            )
        )

        filmList.add(
            Film(
                "Quantum Horizon",
                "Petualangan fiksi ilmiah tentang perjalanan waktu dan dampaknya terhadap masa depan umat manusia.",
                "2024",
                9.0,
                R.drawable.film2,
                false
            )
        )

        filmList.add(
            Film(
                "Echoes of the Past",
                "Seorang detektif mengungkap rahasia kelam masa lalu yang kembali menghantui kehidupannya.",
                "2023",
                8.7,
                R.drawable.film3,
                false
            )
        )

        filmList.add(
            Film(
                "The Haunting",
                "Film horor tentang sebuah rumah tua yang menyimpan arwah penasaran dan kisah tragis.",
                "2024",
                7.8,
                R.drawable.film4,
                false
            )
        )

        filmList.add(
            Film(
                "Lucky Laugh",
                "Film komedi ringan yang menceritakan perjalanan hidup seorang pria penuh kesialan.",
                "2024",
                7.5,
                R.drawable.film5,
                false
            )
        )

        filmList.add(
            Film(
                "Love in Paris",
                "Kisah romantis dua insan yang bertemu secara tak terduga di kota Paris.",
                "2023",
                8.2,
                R.drawable.film6,
                false
            )
        )

        filmList.add(
            Film(
                "Silent Witness",
                "Film thriller kriminal tentang saksi bisu yang menjadi kunci pengungkapan kasus besar.",
                "2025",
                8.4,
                R.drawable.film7,
                false
            )
        )

        filmList.add(
            Film(
                "Lost Expedition",
                "Petualangan mendebarkan tim ekspedisi yang terjebak di wilayah terpencil penuh misteri.",
                "2024",
                8.6,
                R.drawable.film8,
                false
            )
        )

        filmList.add(
            Film(
                "Final Justice",
                "Kisah perjuangan seorang jaksa dalam menegakkan keadilan di tengah korupsi.",
                "2023",
                7.9,
                R.drawable.film9,
                false
            )
        )

        filmList.add(
            Film(
                "Echoes of the Past II",
                "Kelanjutan kisah misteri masa lalu yang membawa kebenaran mengejutkan.",
                "2023",
                8.8,
                R.drawable.film10,
                false
            )
        )


        recyclerFilm.layoutManager = GridLayoutManager(this, 2)
        recyclerFilm.adapter = FilmAdapter(filmList) { film ->
            if (film.isFavorite) {
                if (!favoriteList.contains(film)) favoriteList.add(film)
            } else {
                favoriteList.remove(film)
            }
        }

        // Button Favorite
        btnFavoriteActivity.setOnClickListener {
            val intent = Intent(this, FavoriteActivity::class.java)
            intent.putParcelableArrayListExtra("favoriteList", ArrayList(favoriteList))
            startActivity(intent)
        }

        //Button Dashboard
        btnDashboard.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
        }

        //Button Profil
        val btnProfile: ImageView = findViewById(R.id.btnProfile)
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }

    }
}
