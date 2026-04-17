package com.esqee.putrimaharani_2417051006_b_utptam2026

import androidx.annotation.DrawableRes

data class Music(
    val title: String,
    val artist: String,
    val type: String = "Playlist",
    @DrawableRes val imageRes: Int
)

data class Playlist(
    val name: String,
    val curator: String,
    val description: String,
    val songs: List<Music>,
    @DrawableRes val coverRes: Int
)