package com.toonnews.app.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.itemsIndexed
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.decode.SvgDecoder
import coil.request.ImageRequest
import com.toonnews.app.data.FallbackToonRepository
import com.toonnews.app.data.ToonItem
import com.toonnews.app.ui.ToonNewsViewModel
import com.toonnews.app.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ToonFeedScreen(viewModel: ToonNewsViewModel) {
    val context = LocalContext.current
    val feedList = viewModel.feedList.filter {
        viewModel.selectedCategory == "All" || it.category.equals(viewModel.selectedCategory, ignoreCase = true)
    }

    Scaffold(
        containerColor = PaperBackground,
        topBar = {
            TopStickyBar(
                selectedCategory = viewModel.selectedCategory,
                currentTone = viewModel.currentTone,
                feedMode = viewModel.feedMode,
                isRefreshing = viewModel.isRefreshing,
                onSelectCategory = { viewModel.selectCategory(it) },
                onSelectTone = { viewModel.setTone(it) },
                onToggleFeedMode = { viewModel.toggleFeedMode(it) },
                onRefresh = { viewModel.refreshFeed() }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (viewModel.feedMode == "stack") {
                val pagerState = rememberPagerState(pageCount = { feedList.size })
                LaunchedEffect(pagerState.currentPage) {
                    viewModel.prefetchMoreIfNeeded(pagerState.currentPage)
                }

                VerticalPager(
                    state = pagerState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp)
                ) { index ->
                    if (index in feedList.indices) {
                        val toon = feedList[index]
                        ToonCardItem(
                            toon = toon,
                            currentTone = viewModel.currentTone,
                            onFlip = { viewModel.toggleFlip(toon.id) },
                            onReact = { emoji -> viewModel.react(toon.id, emoji) },
                            onShare = {
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, toon.headline)
                                    putExtra(Intent.EXTRA_TEXT, "${toon.headline}\n\n${toon.sourceUrl}")
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Share ToonNews"))
                            },
                            onOpenSource = {
                                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(toon.sourceUrl))
                                context.startActivity(browserIntent)
                            },
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            } else {
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Fixed(2),
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalItemSpacing = 12.dp
                ) {
                    itemsIndexed(feedList) { index, toon ->
                        LaunchedEffect(index) {
                            viewModel.prefetchMoreIfNeeded(index)
                        }
                        ToonCardItem(
                            toon = toon,
                            currentTone = viewModel.currentTone,
                            onFlip = { viewModel.toggleFlip(toon.id) },
                            onReact = { emoji -> viewModel.react(toon.id, emoji) },
                            onShare = {
                                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_SUBJECT, toon.headline)
                                    putExtra(Intent.EXTRA_TEXT, "${toon.headline}\n\n${toon.sourceUrl}")
                                }
                                context.startActivity(Intent.createChooser(shareIntent, "Share ToonNews"))
                            },
                            onOpenSource = {
                                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(toon.sourceUrl))
                                context.startActivity(browserIntent)
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TopStickyBar(
    selectedCategory: String,
    currentTone: String,
    feedMode: String,
    isRefreshing: Boolean,
    onSelectCategory: (String) -> Unit,
    onSelectTone: (String) -> Unit,
    onToggleFeedMode: (String) -> Unit,
    onRefresh: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PaperBackground)
            .border(width = 2.dp, color = InkBlack)
            .padding(top = 8.dp, bottom = 8.dp)
    ) {
        // Top Header Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Brand Logo + Live Sync button
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .comicCard(backgroundColor = AccentYellow, borderWidth = 2.dp, shadowOffsetX = 2.dp, shadowOffsetY = 2.dp)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("T!", fontWeight = FontWeight.Black, fontSize = 20.sp, color = InkBlack)
                }
                Column {
                    Text("ToonNews", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = InkBlack, lineHeight = 20.sp)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.clickable { if (!isRefreshing) onRefresh() }
                    ) {
                        Text(
                            text = if (isRefreshing) "Syncing agents..." else "🔄 Live Sync",
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = Color.Blue
                        )
                        if (isRefreshing) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(10.dp),
                                strokeWidth = 1.5.dp,
                                color = Color.Blue
                            )
                        }
                    }
                }
            }

            // Tone & View Controls
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Tone Selector Dropdown / Pills
                listOf("roast", "deadpan", "eli5").forEach { tone ->
                    val isSelected = currentTone.equals(tone, ignoreCase = true)
                    Box(
                        modifier = Modifier
                            .padding(end = 4.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) InkBlack else PaperBackground)
                            .border(1.dp, InkBlack, RoundedCornerShape(6.dp))
                            .clickable { onSelectTone(tone) }
                            .padding(horizontal = 6.dp, vertical = 3.dp)
                    ) {
                        Text(
                            text = tone.uppercase(),
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) PaperBackground else InkBlack
                        )
                    }
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Feed Mode Toggle
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(AccentYellow)
                        .border(1.5.dp, InkBlack, RoundedCornerShape(6.dp))
                        .clickable {
                            onToggleFeedMode(if (feedMode == "stack") "masonry" else "stack")
                        }
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (feedMode == "stack") "📚 STACK" else "🧱 GRID",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkBlack
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Horizontally Scrollable Categories
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            itemsIndexed(FallbackToonRepository.categories) { _, category ->
                val isSelected = selectedCategory.equals(category, ignoreCase = true)
                Box(
                    modifier = Modifier
                        .comicButton(
                            backgroundColor = if (isSelected) AccentPink else PaperBackground,
                            borderWidth = 1.5.dp,
                            shadowOffsetX = 2.dp,
                            shadowOffsetY = 2.dp
                        )
                        .clickable { onSelectCategory(category) }
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = category,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkBlack
                    )
                }
            }
        }
    }
}

@Composable
fun ToonCardItem(
    toon: ToonItem,
    currentTone: String,
    onFlip: () -> Unit,
    onReact: (String) -> Unit,
    onShare: () -> Unit,
    onOpenSource: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (toon.isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 400, easing = FastOutSlowInEasing),
        label = "FlipAnimation"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12 * density
            }
    ) {
        if (rotation <= 90f) {
            CardFrontFace(
                toon = toon,
                currentTone = currentTone,
                onFlip = onFlip,
                onReact = onReact,
                onShare = onShare
            )
        } else {
            Box(
                modifier = Modifier.graphicsLayer { rotationY = 180f }
            ) {
                CardBackFace(
                    toon = toon,
                    onFlip = onFlip,
                    onOpenSource = onOpenSource
                )
            }
        }
    }
}

@Composable
fun CardFrontFace(
    toon: ToonItem,
    currentTone: String,
    onFlip: () -> Unit,
    onReact: (String) -> Unit,
    onShare: () -> Unit
) {
    var burstText by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .comicCard(borderWidth = 3.dp, shadowOffsetX = 4.dp, shadowOffsetY = 4.dp)
            .padding(12.dp)
    ) {
        Column {
            // Category & Source Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(AccentBlue)
                        .border(1.5.dp, InkBlack)
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = toon.category.uppercase(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Black,
                        color = InkBlack
                    )
                }

                Text(
                    text = "Source: ${toon.source}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkBlack
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Art Slot Panel with Double Tap Burst
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(PaperBackground)
                    .border(2.dp, InkBlack)
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onDoubleTap = {
                                val burstOptions = if (toon.toneSafety == "neutral-explainer") {
                                    listOf("WHOA!", "WAIT...", "NOTED!")
                                } else {
                                    listOf("POW!", "HAHA!", "BOOM!", "ZAP!")
                                }
                                burstText = burstOptions.random()
                                coroutineScope.launch {
                                    delay(900)
                                    burstText = null
                                }
                            }
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                if (!toon.imageUrl.isNull_orEmpty()) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(toon.imageUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = toon.visualGag,
                        modifier = Modifier.fillMaxSize()
                    )
                } else if (!toon.svgMarkup.isNullOrEmpty()) {
                    AsyncImage(
                        model = ImageRequest.Builder(LocalContext.current)
                            .data(toon.svgMarkup?.toByteArray())
                            .decoderFactory(SvgDecoder.Factory())
                            .build(),
                        contentDescription = toon.visualGag,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = "🎨 [${toon.artType.uppercase()}]",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = InkBlack
                    )
                }

                // Comic Burst Animated Overlay
                burstText?.let { burst ->
                    Box(
                        modifier = Modifier
                            .comicButton(backgroundColor = AccentYellow, borderWidth = 3.dp, shadowOffsetX = 3.dp, shadowOffsetY = 3.dp)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            text = burst,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            color = InkBlack
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Speech Bubble
            val speechVoice = when (currentTone.lowercase()) {
                "deadpan" -> toon.speech.deadpan
                "eli5" -> toon.speech.eli5
                else -> toon.speech.roast
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFEF9C3))
                    .border(2.dp, InkBlack)
                    .padding(10.dp)
            ) {
                Text(
                    text = speechVoice,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkBlack,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Headline
            Text(
                text = toon.headline,
                fontSize = 18.sp,
                fontWeight = FontWeight.Black,
                color = InkBlack,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Emoji Reactions Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("😂", "🔥", "🤯", "👏").forEach { emoji ->
                    val count = toon.reactions[emoji] ?: 0
                    val isActive = toon.activeReaction[emoji] ?: false

                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isActive) AccentGreen else PaperBackground)
                            .border(1.5.dp, InkBlack, RoundedCornerShape(16.dp))
                            .clickable { onReact(emoji) }
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "$emoji $count",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = InkBlack
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons: Flip to Facts & Share
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .comicButton(backgroundColor = AccentYellow, borderWidth = 2.dp)
                        .clickable { onFlip() }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text("Facts ↺", fontWeight = FontWeight.Black, fontSize = 13.sp, color = InkBlack)
                }

                Box(
                    modifier = Modifier
                        .comicButton(backgroundColor = AccentPink, borderWidth = 2.dp)
                        .clickable { onShare() }
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text("Share 📤", fontWeight = FontWeight.Black, fontSize = 13.sp, color = InkBlack)
                }
            }
        }
    }
}

@Composable
fun CardBackFace(
    toon: ToonItem,
    onFlip: () -> Unit,
    onOpenSource: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .comicCard(borderWidth = 3.dp, shadowOffsetX = 4.dp, shadowOffsetY = 4.dp)
            .padding(14.dp)
    ) {
        Column {
            // Header Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .background(AccentGreen)
                        .border(1.5.dp, InkBlack)
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text("FACT CHECK", fontWeight = FontWeight.Black, fontSize = 12.sp, color = InkBlack)
                }

                Text(
                    text = toon.category.uppercase(),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = InkBlack
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = toon.headline,
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = InkBlack
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 3-Bullet Facts
            toon.facts.forEach { fact ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Text("• ", fontWeight = FontWeight.Black, fontSize = 14.sp, color = InkBlack)
                    Text(
                        text = fact,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = InkBlack
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Source Link & Flip Back
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .comicButton(backgroundColor = AccentBlue, borderWidth = 2.dp)
                        .clickable { onOpenSource() }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Read Source 🔗", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = InkBlack)
                }

                Box(
                    modifier = Modifier
                        .comicButton(backgroundColor = AccentYellow, borderWidth = 2.dp)
                        .clickable { onFlip() }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text("Back to Toon ↺", fontWeight = FontWeight.Black, fontSize = 12.sp, color = InkBlack)
                }
            }
        }
    }
}

private fun String?.isNull_orEmpty(): Boolean = this == null || this.trim().isEmpty()
