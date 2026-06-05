package com.example.myinsta.ui.theme.ui

import android.content.Intent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myinsta.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PostCard(
    userName: String,
    imageResources: List<Int>,
    caption: String = "$userName Mountains are calling ❤️",
    timestamp: Long = System.currentTimeMillis() - 2 * 60 * 60 * 1000,
    hasStory: Boolean = true
) {
    var liked by remember { mutableStateOf(false) }
    var saved by remember { mutableStateOf(false) }
    var likes by remember { mutableStateOf(120) }
    var showComments by remember { mutableStateOf(false) }
    var showHeartOverlay by remember { mutableStateOf(false) }
    var captionExpanded by remember { mutableStateOf(false) }
    var isImageLoading by remember { mutableStateOf(true) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    val likeScale by animateFloatAsState(
        targetValue = if (liked) 1.2f else 1f,
        animationSpec = tween(durationMillis = 300),
        label = "likeAnimation"
    )

    // Simulate image loading
    LaunchedEffect(Unit) {
        delay(1500)
        isImageLoading = false
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column {

            // USER HEADER with Story Ring
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Story-style gradient profile ring
                StoryProfileRing(
                    hasStory = hasStory,
                    profileImageRes = R.drawable.profile1
                )

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = userName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                    Text(
                        text = getRelativeTimeString(timestamp),
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }

                Icon(
                    imageVector = Icons.Outlined.MoreVert,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            }

            // POST IMAGE(S) - Carousel or Single
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(350.dp)
            ) {
                if (isImageLoading) {
                    // Shimmer Loading Placeholder
                    ShimmerEffect(
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    if (imageResources.size > 1) {
                        // Image Carousel
                        val pagerState = rememberPagerState(
                            pageCount = { imageResources.size }
                        )

                        Box {
                            HorizontalPager(
                                state = pagerState,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .pointerInput(Unit) {
                                        detectTapGestures(
                                            onDoubleTap = {
                                                if (!liked) {
                                                    liked = true
                                                    likes += 1
                                                }
                                                showHeartOverlay = true
                                                coroutineScope.launch {
                                                    delay(1000)
                                                    showHeartOverlay = false
                                                }
                                            }
                                        )
                                    }
                            ) { page ->
                                Image(
                                    painter = painterResource(imageResources[page]),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }

                            // Dot indicators
                            Row(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(bottom = 12.dp),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                repeat(imageResources.size) { index ->
                                    val isSelected = pagerState.currentPage == index
                                    Box(
                                        modifier = Modifier
                                            .padding(horizontal = 3.dp)
                                            .size(if (isSelected) 8.dp else 6.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isSelected) Color(0xFF3897F0)
                                                else Color.White.copy(alpha = 0.5f)
                                            )
                                    )
                                }
                            }

                            // Page counter
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(12.dp),
                                shape = CircleShape,
                                color = Color.Black.copy(alpha = 0.6f)
                            ) {
                                Text(
                                    text = "${pagerState.currentPage + 1}/${imageResources.size}",
                                    color = Color.White,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp,
                                        vertical = 4.dp
                                    )
                                )
                            }
                        }
                    } else {
                        // Single image with double-tap
                        Image(
                            painter = painterResource(imageResources.first()),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize()
                                .pointerInput(Unit) {
                                    detectTapGestures(
                                        onDoubleTap = {
                                            if (!liked) {
                                                liked = true
                                                likes += 1
                                            }
                                            showHeartOverlay = true
                                            coroutineScope.launch {
                                                delay(1000)
                                                showHeartOverlay = false
                                            }
                                        }
                                    )
                                },
                            contentScale = ContentScale.Crop
                        )
                    }

                    // Heart animation overlay
                    androidx.compose.animation.AnimatedVisibility(
                        visible = showHeartOverlay,
                        enter = scaleIn(
                            initialScale = 0.3f,
                            animationSpec = tween(300)
                        ) + fadeIn(animationSpec = tween(300)),
                        exit = scaleOut(
                            targetScale = 1.5f,
                            animationSpec = tween(500)
                        ) + fadeOut(animationSpec = tween(500)),
                        modifier = Modifier.align(Alignment.Center)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.ic_like_fill),
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(80.dp)
                        )
                    }
                }
            }

            // ACTION BUTTONS
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // LIKE
                IconButton(
                    onClick = {
                        liked = !liked
                        likes += if (liked) 1 else -1
                    }
                ) {
                    Icon(
                        painter = painterResource(
                            if (liked) R.drawable.ic_like_fill
                            else R.drawable.ic_like
                        ),
                        contentDescription = "Like",
                        tint = if (liked) Color.Red else Color.Black,
                        modifier = Modifier
                            .size(28.dp)
                            .scale(likeScale)
                    )
                }

                // COMMENT
                IconButton(onClick = { showComments = true }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_comment),
                        contentDescription = "Comment",
                        modifier = Modifier.size(28.dp)
                    )
                }

                // SHARE
                IconButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, "Check out this post!")
                        }
                        context.startActivity(
                            Intent.createChooser(intent, "Share Post")
                        )
                    }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_send),
                        contentDescription = "Share",
                        modifier = Modifier.size(28.dp)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // SAVE
                IconButton(onClick = { saved = !saved }) {
                    Icon(
                        painter = painterResource(
                            if (saved) R.drawable.ic_save_fill
                            else R.drawable.ic_save
                        ),
                        contentDescription = "Save",
                        tint = Color.Black,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            // LIKES COUNT
            Text(
                text = "$likes likes",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 12.dp)
            )

            // CAPTION with expand/collapse
            ExpandableCaption(
                caption = caption,
                expanded = captionExpanded,
                onToggle = { captionExpanded = !captionExpanded },
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    if (showComments) {
        CommentBottomSheet(
            onDismiss = { showComments = false }
        )
    }
}

/**
 * Story-style gradient ring around profile picture
 */
@Composable
fun StoryProfileRing(
    hasStory: Boolean,
    profileImageRes: Int,
    modifier: Modifier = Modifier
) {
    val storyGradient = Brush.sweepGradient(
        colors = listOf(
            Color(0xFFF58529),
            Color(0xFFDD2A7B),
            Color(0xFF8134AF),
            Color(0xFF515BD4),
            Color(0xFFF58529)
        )
    )

    Box(
        modifier = modifier
            .size(50.dp)
            .then(
                if (hasStory) {
                    Modifier.drawBehind {
                        drawCircle(
                            brush = storyGradient,
                            radius = size.minDimension / 2,
                            style = Stroke(width = 3.dp.toPx())
                        )
                    }
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = CircleShape,
            modifier = Modifier
                .size(if (hasStory) 44.dp else 48.dp)
                .clip(CircleShape)
        ) {
            Image(
                painter = painterResource(profileImageRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
    }
}

/**
 * Expandable caption with "more" / "less" toggle
 */
@Composable
fun ExpandableCaption(
    caption: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        if (expanded) {
            Text(text = caption, fontSize = 14.sp)
            Text(
                text = "less",
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier
                    .padding(top = 2.dp)
                    .clickable(onClick = onToggle)
            )
        } else {
            Text(
                text = caption,
                fontSize = 14.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            if (caption.length > 80) {
                Text(
                    text = "more",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .padding(top = 2.dp)
                        .clickable(onClick = onToggle)
                )
            }
        }
    }
}

/**
 * Returns a relative time string like "2h", "1d", "3w"
 */
fun getRelativeTimeString(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp

    val seconds = diff / 1000
    val minutes = seconds / 60
    val hours = minutes / 60
    val days = hours / 24
    val weeks = days / 7

    return when {
        weeks > 0 -> "${weeks}w"
        days > 0 -> "${days}d"
        hours > 0 -> "${hours}h"
        minutes > 0 -> "${minutes}m"
        else -> "now"
    }
}
