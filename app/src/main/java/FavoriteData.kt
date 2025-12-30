import com.example.katalogfilm.Film

object FavoriteData {
    val favoriteList = mutableListOf<Film>()

    fun addFavorite(film: Film) {
        if (!favoriteList.contains(film)) {
            favoriteList.add(film)
        }
    }
}
