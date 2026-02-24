package com.example.lab01

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.foundation.background
@Composable
fun NewsScreen() {
    val newsList = listOf(
        NewsItem("New update released", "Version 1.2 is now available with performance improvements.", Icons.Filled.Android),
        NewsItem("Email reminder", "Don’t forget to check your inbox for the new message.", Icons.Filled.Email),
        NewsItem("Daily motivation", "Small steps every day lead to big results.", Icons.Filled.Favorite),
        NewsItem("Home screen tips", "Customize your home page with widgets and shortcuts.", Icons.Filled.Home),
        NewsItem("Android news", "Google announced new features for the next Android version.", Icons.Filled.Android),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2EEF8))
            .padding(16.dp)
    ) {
        Text(
            text = "News",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2B2B2B),
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyColumn {
            items(newsList.size) { index ->
                NewsRow(newsList[index])

                // Divider after each item except the last one
                if (index != newsList.lastIndex) {
                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 10.dp),
                        thickness = 1.dp,
                        color = Color(0xFFE0E0E0)
                    )
                }
            }
        }
    }
}

@Composable
private fun NewsRow(item: NewsItem) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = "news icon",
            modifier = Modifier.size(60.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = item.title,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = Color(0xFF2B2B2B)
            )
            Text(
                text = item.description,
                fontSize = 13.sp,
                color = Color(0xFF6B6B6B),
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
