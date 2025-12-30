package com.example.katalogfilm

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class FilmAdapter(
    private val listFilm: List<Film>,
    private val onFavoriteChanged: (Film) -> Unit
) : RecyclerView.Adapter<FilmAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPoster: ImageView = view.findViewById(R.id.imgPoster)
        val btnFavorite: ImageView = view.findViewById(R.id.btnFavorite)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvYear: TextView = view.findViewById(R.id.tvYear)
        val tvRating: TextView = view.findViewById(R.id.tvRating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_item_film, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val film = listFilm[position]

        holder.imgPoster.setImageResource(film.poster)
        holder.tvTitle.text = film.title
        holder.tvYear.text = film.year
        holder.tvRating.text = "⭐ ${film.rating}"

        holder.btnFavorite.setImageResource(
            if (film.isFavorite) R.drawable.ic_favorite
            else R.drawable.ic_favorite_border
        )

        holder.btnFavorite.setOnClickListener {
            film.isFavorite = !film.isFavorite
            notifyItemChanged(position)
            onFavoriteChanged(film) // Update favorite list
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, DetailFilmActivity::class.java)
            intent.putExtra("film", film)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = listFilm.size
}
