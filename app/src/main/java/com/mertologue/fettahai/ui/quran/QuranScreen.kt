package com.mertologue.fettahai.ui.quran

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mertologue.fettahai.ui.theme.WarmGold

data class Surah(val id: Int, val name: String, val arabicName: String, val verses: Int, val type: String)

@Composable
fun QuranScreen() {
    val surahs = listOf(
        Surah(1, "Al-Fatihah", "الفاتحة", 7, "Meccan"),
        Surah(2, "Al-Baqarah", "البقرة", 286, "Medinan"),
        Surah(3, "Ali 'Imran", "آل عمران", 200, "Medinan"),
        Surah(4, "An-Nisa", "النساء", 176, "Medinan"),
        Surah(5, "Al-Ma'idah", "المائدة", 120, "Medinan"),
        Surah(6, "Al-An'am", "الأنعام", 165, "Meccan"),
        Surah(7, "Al-A'raf", "الأعراف", 206, "Meccan"),
        Surah(8, "Al-Anfal", "الأنفال", 75, "Medinan"),
        Surah(9, "At-Tawbah", "التوبة", 129, "Medinan"),
        Surah(10, "Yunus", "يونس", 109, "Meccan")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = "Holy Quran",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(surahs) { surah ->
                SurahCard(surah)
            }
        }
    }
}

@Composable
fun SurahCard(surah: Surah) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = surah.id.toString(),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = surah.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${surah.type} • ${surah.verses} Verses",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(
                text = surah.arabicName,
                style = MaterialTheme.typography.headlineSmall,
                color = WarmGold,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
