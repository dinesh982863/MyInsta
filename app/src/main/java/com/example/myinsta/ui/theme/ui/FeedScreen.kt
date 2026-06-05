package com.example.myinsta.ui.theme.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myinsta.R

data class Post(
    val userName: String,
    val imageResources: List<Int>,
    val caption: String,
    val timestamp: Long,
    val hasStory: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedScreen() {
    val posts = listOf(
        Post(
            userName = "adventure_soul",
            imageResources = listOf(R.drawable.post1, R.drawable.post2, R.drawable.post3),
            caption = "adventure_soul Mountains are calling ❤️ The view from the top was absolutely breathtaking. Can't wait to come back here again next summer!",
            timestamp = System.currentTimeMillis() - 2 * 60 * 60 * 1000,
            hasStory = true
        ),
        Post(
            userName = "nature_vibes",
            imageResources = listOf(R.drawable.post2),
            caption = "nature_vibes Sunset paradise 🌅 Nothing beats watching the sun go down after a long hike.",
            timestamp = System.currentTimeMillis() - 5 * 60 * 60 * 1000,
            hasStory = false
        ),
        Post(
            userName = "travel_diaries",
            imageResources = listOf(R.drawable.post3, R.drawable.post1),
            caption = "travel_diaries Exploring hidden gems 💎 This little town was the highlight of our trip!",
            timestamp = System.currentTimeMillis() - 24 * 60 * 60 * 1000,
            hasStory = true
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "MyInsta",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        fontFamily = FontFamily.Cursive
                    )
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {
            items(posts) { post ->
                PostCard(
                    userName = post.userName,
                    imageResources = post.imageResources,
                    caption = post.caption,
                    timestamp = post.timestamp,
                    hasStory = post.hasStory
                )
            }
        }
    }
}
