package com.example.katalogfilm

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Film(
    val title: String,
    val description: String,
    val year: String,
    val rating: Double,
    val poster: Int,
    var isFavorite: Boolean = false
) : Parcelable
