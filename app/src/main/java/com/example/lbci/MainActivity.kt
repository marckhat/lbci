package com.example.lbci

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Category(val label: String, val icon: ImageVector) {
    WORLD("World", Icons.Filled.Public),
    ECONOMY("Economy", Icons.Filled.AccountBalance),
    SPORTS("Sports", Icons.Filled.SportsSoccer),
    TECH("Tech", Icons.Filled.Bolt),
    HEALTH("Health", Icons.Filled.LocalHospital),
    GENERAL("General", Icons.Filled.Article),
}

data class NewsItem(
    val category: Category,
    val title: String,
    val description: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val news = listOf(
            NewsItem(Category.WORLD, "Weather alert across Lebanon", "Strong winds and heavy rain expected overnight."),
            NewsItem(Category.ECONOMY, "Market update", "Investors react to new financial announcements."),
            NewsItem(Category.SPORTS, "Derby night", "Big match kicks off at 9:00 PM with full stands expected."),
            NewsItem(Category.TECH, "AI in education", "Pilot tools help teachers track progress and feedback."),
            NewsItem(Category.HEALTH, "Flu season advice", "Doctors recommend vaccines and basic hygiene."),
            NewsItem(Category.GENERAL, "Weekend events", "Concerts, exhibitions, and food festivals across Beirut.")
        )

        setContent { LBCIApp(news) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LBCIApp(news: List<NewsItem>) {
    val blue = Color(0xFF0B3D91)
    val lightBlue = Color(0xFFEAF2FF)
    val white = Color.White

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "LBCI",
                            fontWeight = FontWeight.Bold,
                            color = white
                        )
                    },
                    colors = TopAppBarDefaults.topAppBarColors(containerColor = blue)
                )
            }
        ) { padding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(lightBlue)
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = white),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "Top Stories",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = blue,
                            modifier = Modifier.padding(8.dp)
                        )

                        LazyColumn(modifier = Modifier.fillMaxWidth()) {
                            items(news) { item ->
                                NewsRow(item = item, accent = blue)
                                Divider(
                                    color = Color(0xFFB7D0FF),
                                    thickness = 1.dp,
                                    modifier = Modifier.padding(start = 64.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NewsRow(item: NewsItem, accent: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = Color(0xFFEAF2FF)
        ) {
            Icon(
                imageVector = item.category.icon,
                contentDescription = item.category.label,
                tint = accent,
                modifier = Modifier
                    .padding(10.dp)
                    .size(28.dp)
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = item.category.label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = accent
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = item.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color(0xFF111827)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = item.description,
                fontSize = 13.sp,
                color = Color(0xFF4B5563)
            )
        }
    }
}