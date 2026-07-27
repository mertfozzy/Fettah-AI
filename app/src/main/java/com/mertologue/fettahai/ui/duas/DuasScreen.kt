package com.mertologue.fettahai.ui.duas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mertologue.fettahai.ui.theme.WarmGold

data class DuaItem(val title: String, val category: String)

@Composable
fun DuasScreen() {
    val duas = listOf(
        DuaItem("Morning Remembrance", "Daily"),
        DuaItem("Evening Remembrance", "Daily"),
        DuaItem("Before Sleeping", "Daily"),
        DuaItem("Upon Waking Up", "Daily"),
        DuaItem("Entering the Mosque", "Prayer"),
        DuaItem("Leaving the Mosque", "Prayer"),
        DuaItem("Dua for Parents", "General"),
        DuaItem("Dua for Success", "General"),
        DuaItem("Protection from Evil", "Protection"),
        DuaItem("Seeking Forgiveness", "Repentance")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = "Supplications",
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(duas) { dua ->
                DuaCard(dua)
            }
        }
    }
}

@Composable
fun DuaCard(dua: DuaItem) {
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
            Column {
                Text(
                    text = dua.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = dua.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = WarmGold.copy(alpha = 0.3f),
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
