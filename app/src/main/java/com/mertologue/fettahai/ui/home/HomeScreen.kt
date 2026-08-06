package com.mertologue.fettahai.ui.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Navigation
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate as drawRotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mertologue.fettahai.data.repository.DailyVerse
import com.mertologue.fettahai.ui.theme.EmeraldEnd
import com.mertologue.fettahai.ui.theme.EmeraldStart
import com.mertologue.fettahai.ui.theme.WarmGold

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    innerPadding: PaddingValues = PaddingValues(),
    onOpenDrawer: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {}
) {
    val uiState by viewModel.uiState.collectAsState()
    val countdown by viewModel.countdown.collectAsState()
    val nextPrayer by viewModel.nextPrayer.collectAsState()
    val dailyVerse by viewModel.dailyVerse.collectAsState()
    val userName by viewModel.userName.collectAsState()

    Surface(
        modifier = Modifier.fillMaxSize().padding(bottom = innerPadding.calculateBottomPadding()).statusBarsPadding(),
        color = MaterialTheme.colorScheme.background
    ) {
        when (val state = uiState) {
            is HomeUiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                }
            }
            is HomeUiState.Success -> {
                HomeContent(
                    data = state.data,
                    countdown = countdown,
                    nextPrayer = nextPrayer,
                    dailyVerse = dailyVerse,
                    userName = userName,
                    onOpenDrawer = onOpenDrawer,
                    onNavigateToSettings = onNavigateToSettings
                )
            }
            is HomeUiState.Error -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(text = state.message, color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun HomeContent(
    data: com.mertologue.fettahai.data.model.PrayerData,
    countdown: String,
    nextPrayer: String,
    dailyVerse: DailyVerse,
    userName: String?,
    onOpenDrawer: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            HeaderSection(userName, onOpenDrawer, onNavigateToSettings)
        }
        item {
            FeaturedNextPrayerCard(nextPrayer, countdown)
        }
        item {
            MiddleSection(data.timings, nextPrayer)
        }
        item {
            DailyVerseCard(dailyVerse)
        }
    }
}

@Composable
fun HeaderSection(userName: String?, onOpenDrawer: () -> Unit, onNavigateToSettings: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onOpenDrawer) {
                Icon(Icons.Default.Menu, contentDescription = "Menü", tint = MaterialTheme.colorScheme.primary)
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Selamün Aleyküm",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (!userName.isNullOrBlank()) {
                    Text(
                        text = userName,
                        style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            IconButton(onClick = onNavigateToSettings) {
                Icon(Icons.Default.Settings, contentDescription = "Ayarlar", tint = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 1.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Star, contentDescription = null, tint = WarmGold, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "12 Zilhicce 1445",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                    fontWeight = FontWeight.Medium
                )
            }
        }
        Text(
            text = "Salı, 20 Mayıs 2025",
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun FeaturedNextPrayerCard(nextPrayer: String, countdown: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(EmeraldStart, EmeraldEnd)))
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.CenterStart)) {
                Text(text = "Sıradaki Vakit", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp))
                Text(text = nextPrayer, color = Color.White, style = MaterialTheme.typography.titleLarge.copy(fontSize = 24.sp), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = countdown, color = Color.White, style = MaterialTheme.typography.headlineLarge.copy(fontSize = 32.sp), fontWeight = FontWeight.Bold)
                Text(text = "Kaldı", color = Color.White.copy(alpha = 0.7f), style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp))
            }
            
            MosqueDomeGraphic(
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = 8.dp, y = 8.dp)
            )
        }
    }
}

@Composable
fun MosqueDomeGraphic(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height
        
        val domePath = Path().apply {
            moveTo(width * 0.2f, height)
            cubicTo(width * 0.2f, height * 0.4f, width * 0.8f, height * 0.4f, width * 0.8f, height)
            close()
        }
        drawPath(domePath, color = Color.White.copy(alpha = 0.1f))
        
        drawRect(
            color = Color.White.copy(alpha = 0.15f),
            topLeft = androidx.compose.ui.geometry.Offset(width * 0.1f, height * 0.6f),
            size = androidx.compose.ui.geometry.Size(width * 0.1f, height * 0.4f)
        )
    }
}

@Composable
fun MiddleSection(timings: com.mertologue.fettahai.data.model.Timings, nextPrayer: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            modifier = Modifier.weight(1.1f),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = "Namaz Vakitleri", style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                
                val times = listOf(
                    "İmsak" to timings.imsak,
                    "Güneş" to timings.gunes,
                    "Öğle" to timings.ogle,
                    "İkindi" to timings.ikindi,
                    "Akşam" to timings.aksam,
                    "Yatsı" to timings.yatsi
                )
                
                times.forEach { (name, time) ->
                    val isActive = name == nextPrayer
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(if (isActive) WarmGold.copy(alpha = 0.1f) else Color.Transparent, RoundedCornerShape(6.dp))
                            .padding(vertical = 4.dp, horizontal = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Notifications, contentDescription = null, tint = if (isActive) WarmGold else MaterialTheme.colorScheme.primary, modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = name, style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp), fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal)
                        }
                        Text(text = time, style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp), fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal)
                    }
                }
            }
        }
        
        Card(
            modifier = Modifier.weight(0.9f),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Kıble Yönü", style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(80.dp)) {
                    val dialColor = MaterialTheme.colorScheme.surfaceVariant
                    val markerColor = WarmGold
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawCircle(color = dialColor, radius = size.minDimension / 2, style = Stroke(1.5.dp.toPx()))
                        for (i in 0 until 4) {
                            drawRotate(i * 90f) {
                                drawLine(color = markerColor, start = androidx.compose.ui.geometry.Offset(size.width/2, 0f), end = androidx.compose.ui.geometry.Offset(size.width/2, 8f), strokeWidth = 1.5.dp.toPx())
                            }
                        }
                    }
                    Icon(
                        imageVector = Icons.Default.Navigation,
                        contentDescription = null,
                        tint = EmeraldStart,
                        modifier = Modifier.size(32.dp).rotate(142f)
                    )
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "142° GD", style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DailyVerseCard(dailyVerse: DailyVerse) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = WarmGold,
                modifier = Modifier.size(20.dp).align(Alignment.TopEnd)
            )
            
            Column {
                Text(text = "Günün Ayeti", style = MaterialTheme.typography.titleSmall.copy(fontSize = 14.sp), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = dailyVerse.arabic,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 18.sp),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = dailyVerse.translation,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = dailyVerse.reference,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
