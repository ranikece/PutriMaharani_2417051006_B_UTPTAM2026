package com.esqee.putrimaharani_2417051006_b_utptam2026

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.esqee.putrimaharani_2417051006_b_utptam2026.ui.theme.*

@Composable
fun ForYouScreen(navController: NavController) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // Header
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("For You", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Focuses", color = AccentPurple, fontSize = 14.sp)
            }
        }

        // Recently Played
        item {
            Text(
                "Recently played",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(MusicSource.recentlyPlayed) { music ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Image(
                            painter = painterResource(id = music.imageRes),
                            contentDescription = music.title,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(RoundedCornerShape(8.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            music.title,
                            color = Color.White,
                            fontSize = 10.sp,
                            maxLines = 1,
                            modifier = Modifier.widthIn(max = 80.dp)
                        )
                        Text(music.artist, color = TextGray, fontSize = 9.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Promo Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Brush.horizontalGradient(listOf(ForYouCard1, ForYouBg)))
                    .padding(20.dp)
            ) {
                Column {
                    Text("Music made just FOR YOU", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "The more you enrich your profile the closer the music\nrecommendations will match your taste",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = {},
                            colors = ButtonDefaults.buttonColors(containerColor = ForYouButton),
                            shape = RoundedCornerShape(20.dp)
                        ) { Text("Set up your profile") }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }

        // Playlist Cards
        itemsIndexed(MusicSource.forYouPlaylists) { index, playlist ->
            PlaylistCard(
                playlist = playlist,
                cardColor = if (index == 0) ForYouCard1 else ForYouCard2,
                navController = navController
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun PlaylistCard(
    playlist: Playlist,
    cardColor: Color,
    navController: NavController
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clickable { navController.navigate("detail/${playlist.name}") },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Background image + gradient
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.weight(1f))
                Image(
                    painter = painterResource(id = playlist.coverRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(topEnd = 16.dp, bottomEnd = 16.dp)),
                    contentScale = ContentScale.Crop
                )
            }
            Column(modifier = Modifier.padding(16.dp)) {
                Text("AWA", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                Text("Playlist!", color = Color.White.copy(alpha = 0.7f), fontSize = 11.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(playlist.name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text("Playlist by AWA", color = Color.White.copy(alpha = 0.6f), fontSize = 11.sp)
            }
            // Play button
            IconButton(
                onClick = {},
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}