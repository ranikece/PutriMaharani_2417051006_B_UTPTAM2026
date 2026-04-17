package com.esqee.putrimaharani_2417051006_b_utptam2026

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import com.esqee.putrimaharani_2417051006_b_utptam2026.ui.theme.DarkBg

@Composable
fun LibraryScreen() {
    Box(
        modifier = Modifier.fillMaxSize().background(DarkBg),
        contentAlignment = Alignment.Center
    ) {
        Text("Library - Coming Soon", color = Color.Gray, fontSize = 18.sp)
    }
}