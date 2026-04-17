package com.esqee.putrimaharani_2417051006_b_utptam2026

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.esqee.putrimaharani_2417051006_b_utptam2026.ui.theme.DarkBg

@Composable
fun MainScreen(navController: NavController) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("For You", "Focus", "Library")

    Scaffold(
        containerColor = DarkBg,
        topBar = {
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = DarkBg,
                contentColor = Color.White
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                color = if (selectedTab == index) Color.White else Color.Gray
                            )
                        }
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            when (selectedTab) {
                0 -> ForYouScreen(navController)
                1 -> FocusScreen()
                2 -> LibraryScreen()
            }
        }
    }
}