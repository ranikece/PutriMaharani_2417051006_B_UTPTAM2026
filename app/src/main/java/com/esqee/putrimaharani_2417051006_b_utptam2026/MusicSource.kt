package com.esqee.putrimaharani_2417051006_b_utptam2026

object MusicSource {

    val recentlyPlayed = listOf(
        Music("Ichiban no Takaramono", "LiSA", "OVA", R.drawable.album_art_7),
        Music("outcry", "Atarayo", "Single", R.drawable.album_art_1),
        Music("Song for Singer", "ディーヴァ【九八七六五】", "Compilation", R.drawable.album_art_6),
        Music("Reckless", "Gareth Emery", "Single", R.drawable.album_art_11)
    )

    val forYouPlaylists = listOf(
        Playlist(
            name = "Memento Mori Collection",
            curator = "AWA",
            description = "A journey that transforms into hope, a musical journey from sorrow to light",
            songs = listOf(
                Music("Ichiban no Takaramono - Yui Final ver", "LiSA", "LiSA", R.drawable.album_art_7),
                Music("Outcry", "Atarayo", "Single", R.drawable.album_art_1),
                Music("Song for Singer", "ディーヴァ【九八七六五】", "Various", R.drawable.album_art_6),
                Music("Reckless", "Gareth Emery", "Gareth Emery", R.drawable.album_art_11),
                Music("Lament Collection Vol.1", "Memento Mori", "Various", R.drawable.album_art_4)
            ),
            coverRes = R.drawable.album_art_1
        ),
        Playlist(
            name = "Heart Warming Songs",
            curator = "AWA",
            description = "Songs that warm your heart",
            songs = listOf(
                Music("Song for Singer", "ディーヴァ【九八七六五】", "Various", R.drawable.album_art_6),
                Music("Outcry", "Atarayo", "Single", R.drawable.album_art_1)
            ),
            coverRes = R.drawable.album_art_6
        )
    )

    val focusPlaylists = listOf(
        Music("Endroll", "Cyber", "Focus Pick", R.drawable.album_art_2),
        Music("Anytime Anywhere", "milet", "Focus Pick", R.drawable.album_art_8),
        Music("Ash Again", "Gawr Gura", "Focus Pick", R.drawable.album_art_8),
        Music("I'm Nobody", "Tagenashi Togeari", "Focus Pick", R.drawable.album_art_9),
        Music("Everything Goes On", "Porter Robinson", "Focus Pick", R.drawable.album_art_10),
        Music("Reckless", "Gareth Emery", "Focus Pick", R.drawable.album_art_11)
    )
}