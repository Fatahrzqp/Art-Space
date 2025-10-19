package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspace.ui.theme.ArtSpaceTheme
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ArtGalleryResponsiveApp(windowSizeClass)
                }
            }
        }
    }
}

data class Artwork(
    val title: String,
    val artist: String,
    val year: String,
    val imageRes: Int
)

@Composable
fun ArtGalleryResponsiveApp(windowSizeClass: WindowSizeClass) {
    when (windowSizeClass.widthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            ArtGalleryApp(isTablet = false)
        }
        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            ArtGalleryApp(isTablet = true)
        }
    }
}

@Composable
fun ArtGalleryApp(isTablet: Boolean = false) {
    var index by remember { mutableStateOf(0) }

    val artworks = listOf(
        Artwork(
            title = "Penguin",
            artist = "Penguin adalah hewan yang habitatnya berada di antartika",
            year = "5 Tahun",
            imageRes = R.drawable.penguin
        ),
        Artwork(
            title = "Burung Garuda",
            artist = "Burung Garuda adalah hewan Karnivora",
            year = "4 Tahun",
            imageRes = R.drawable.garuda
        ),
        Artwork(
            title = "Kura - Kura",
            artist = "Kura Kura adalah hewan yang hidupnya bisa sampai ratusan tahun",
            year = "3 Tahun",
            imageRes = R.drawable.turtles_1
        )
    )

    val artwork = artworks[index]

    if (isTablet) {
        // Tampilan untuk tablet & desktop
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth(0.9f)
            ) {
                // Gambar di kiri
                Card(
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp)
                ) {
                    Image(
                        painter = painterResource(id = artwork.imageRes),
                        contentDescription = artwork.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(500.dp)
                    )
                }

                Spacer(modifier = Modifier.width(32.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    DescriptionCard(artwork)
                    Spacer(modifier = Modifier.height(24.dp))
                    NavigationButtons(index, artworks.size) { newIndex ->
                        index = newIndex
                    }
                }
            }
        }
    } else {
        // Tampilan untuk HP
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.padding(16.dp)
            ) {
                Image(
                    painter = painterResource(id = artwork.imageRes),
                    contentDescription = artwork.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(500.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            DescriptionCard(artwork)
            Spacer(modifier = Modifier.height(20.dp))
            NavigationButtons(index, artworks.size) { newIndex ->
                index = newIndex
            }
        }
    }
}

@Composable
fun DescriptionCard(artwork: Artwork) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F1F6)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = artwork.title,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black,
                textAlign = TextAlign.Center
            )
            Text(
                text = "${artwork.artist} (${artwork.year})",
                fontSize = 14.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun NavigationButtons(index: Int, size: Int, onIndexChange: (Int) -> Unit) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier.fillMaxWidth()
    ) {
        Button(
            onClick = { if (index > 0) onIndexChange(index - 1) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E4AFA))
        ) {
            Text("Previous")
        }
        Button(
            onClick = { if (index < size - 1) onIndexChange(index + 1) },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF3E4AFA))
        ) {
            Text("Next")
        }
    }
}

@Preview(showBackground = true, widthDp = 1200, heightDp = 800)
@Composable
fun TabletPreview() {
    ArtSpaceTheme {
        ArtGalleryApp(isTablet = true)
    }
}
