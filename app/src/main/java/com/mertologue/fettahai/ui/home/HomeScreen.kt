package com.mertologue.fettahai.ui.home

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mertologue.fettahai.data.model.Timings
import com.mertologue.fettahai.ui.theme.DeepEmerald
import com.mertologue.fettahai.ui.theme.WarmGold
import java.util.Locale

@Composable
fun HomeScreen(
    onNavigateToChat: () -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val countdown by viewModel.countdown.collectAsState()
    val nextPrayer by viewModel.nextPrayer.collectAsState()
    val dailyHadith by viewModel.dailyHadith.collectAsState()
    val dailyFact by viewModel.dailyFact.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(MaterialTheme.colorScheme.background, Color(0xFF070B16))
                )
            )
    ) {
        // Decorative background elements
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = WarmGold.copy(alpha = 0.03f),
                radius = 400.dp.toPx(),
                center = androidx.compose.ui.geometry.Offset(size.width, 0f)
            )
        }

        when (val state = uiState) {
            is HomeUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center), color = WarmGold)
            }
            is HomeUiState.Success -> {
                HomeContent(
                    data = state.data,
                    countdown = countdown,
                    nextPrayer = nextPrayer,
                    dailyHadith = dailyHadith,
                    dailyFact = dailyFact,
                    onNavigateToChat = onNavigateToChat
                )
            }
            is HomeUiState.Error -> {
                Text(
                    text = state.message,
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun HomeContent(
    data: com.mertologue.fettahai.data.model.PrayerData,
    countdown: String,
    nextPrayer: String,
    dailyHadith: com.mertologue.fettahai.ui.home.Hadith,
    dailyFact: com.mertologue.fettahai.ui.home.IslamicFact,
    onNavigateToChat: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { HeaderSection(data.date.hijri.date) }
        item { CountdownBanner(nextPrayer, countdown) }
        item { PrayerTimesGrid(data.timings, nextPrayer) }
        item { VerseOfTheDay() }
        item { HadithOfTheDayCard(dailyHadith) }
        item { DuaOfTheDay() }
        item { AiQuickEntry(onNavigateToChat) }
        item { IslamicFactCard(dailyFact) }
        item { EsmaulHusnaCarousel() }
        item { QiblaQuickCard() }
        item { UpcomingEventsCard() }
    }
}

@Composable
fun HeaderSection(hijriDate: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Selamün Aleyküm",
                style = MaterialTheme.typography.headlineMedium,
                color = WarmGold
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = WarmGold, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "İstanbul, Türkiye", style = MaterialTheme.typography.labelMedium)
            }
        }
        Surface(
            color = DeepEmerald.copy(alpha = 0.2f),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = hijriDate,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.labelMedium,
                color = WarmGold
            )
        }
    }
}

@Composable
fun CountdownBanner(nextPrayer: String, countdown: String) {
    val infiniteTransition = rememberInfiniteTransition()
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(tween(2000), RepeatMode.Reverse)
    )

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = DeepEmerald,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = glowAlpha))
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(DeepEmerald, DeepEmerald.copy(alpha = 0.8f))
                    )
                )
                .padding(24.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(text = "$nextPrayer Vaktine", style = MaterialTheme.typography.titleMedium, color = WarmGold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = countdown,
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 36.sp),
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun PrayerTimesGrid(timings: Timings, nextPrayer: String) {
    val times = listOf(
        "İmsak" to timings.imsak,
        "Güneş" to timings.gunes,
        "Öğle" to timings.ogle,
        "İkindi" to timings.ikindi,
        "Akşam" to timings.aksam,
        "Yatsı" to timings.yatsi
    )

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        items(times) { (name, time) ->
            val isActive = name == nextPrayer
            Surface(
                color = if (isActive) WarmGold else MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.width(100.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isActive) DeepEmerald else WarmGold
                    )
                    Text(
                        text = time,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isActive) DeepEmerald else Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun VerseOfTheDay() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.MenuBook, contentDescription = null, tint = WarmGold, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Günün Ayeti", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ",
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 22.sp),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "\"Şüphesiz her zorlukla beraber bir kolaylık vardır.\"",
                style = MaterialTheme.typography.bodyLarge,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "İnşirah Suresi, 5. Ayet",
                style = MaterialTheme.typography.labelSmall,
                color = WarmGold.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun DuaOfTheDay() {
    Surface(
        color = DeepEmerald.copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Günün Duası", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "\"Allah\u0027ım! Bize dünyada iyilik ver, ahirette de iyilik ver. Bizi cehennem azabından koru.\"",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun AiQuickEntry(onNavigate: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onNavigate() },
        color = Color.Transparent,
        shape = RoundedCornerShape(20.dp)
    ) {
        Box(
            modifier = Modifier.background(
                Brush.horizontalGradient(listOf(DeepEmerald, WarmGold.copy(alpha = 0.5f)))
            ).padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = WarmGold, modifier = Modifier.size(32.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "Fettah AI\u0027ye Sor", style = MaterialTheme.typography.titleMedium, color = Color.White)
                    Text(text = "Derdini veya hissini paylaş...", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.8f))
                }
            }
        }
    }
}

@Composable
fun EsmaulHusnaCarousel() {
    Column {
        Text(text = "Esma-ül Hüsna", style = MaterialTheme.typography.titleMedium, color = WarmGold)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            color = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(50.dp).background(WarmGold, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "الفتاح", color = DeepEmerald, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(text = "El-Fettah", style = MaterialTheme.typography.titleMedium, color = WarmGold)
                    Text(text = "Her türlü müşkülü çözen, hayır kapılarını açan.", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
fun HadithOfTheDayCard(hadith: com.mertologue.fettahai.ui.home.Hadith) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f)),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "Günün Hadis-i Şerifi", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "\"${hadith.text}\"",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "— ${hadith.source}",
                style = MaterialTheme.typography.labelSmall,
                color = WarmGold.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
        }
    }
}

@Composable
fun IslamicFactCard(fact: com.mertologue.fettahai.ui.home.IslamicFact) {
    Surface(
        color = Color(0x1F0F172A),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = WarmGold, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Günün İslami Bilgisi", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = fact.question, 
                style = MaterialTheme.typography.bodyLarge, 
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = fact.answer, 
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.8f)
            )
        }
    }
}

@Composable
fun QiblaQuickCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Explore, contentDescription = null, tint = WarmGold, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = "Kıble Yönü", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "158\u00b0", color = WarmGold, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun UpcomingEventsCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Dini Günler", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(text = "Mevlid Kandili", style = MaterialTheme.typography.bodyMedium)
                Text(text = "45 Gün Kaldı", color = WarmGold, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
