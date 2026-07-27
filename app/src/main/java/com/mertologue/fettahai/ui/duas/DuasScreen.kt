package com.mertologue.fettahai.ui.duas

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.mertologue.fettahai.ui.theme.WarmGold

data class DuaItem(
    val title: String, 
    val category: String,
    val arabicText: String,
    val pronunciation: String,
    val meaning: String
)

@Composable
fun DuasScreen() {
    var selectedDua by remember { mutableStateOf<DuaItem?>(null) }
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current

    val dailyDuas = listOf(
        DuaItem("Morning Remembrance", "Daily", "اللّهُـمَّ بِكَ أَصْـبَحْنا وَبِكَ أَمْسَـينا", "Allahumma bika asbahna wa bika amsayna", "O Allah, by Your leave we have reached the morning and by Your leave we have reached the evening."),
        DuaItem("Before Sleeping", "Daily", "بِاسْمِكَ اللّهُمَّ أَمُوتُ وَأَحْيَا", "Bismika Allahumma amutu wa ahya", "In Your name, O Allah, I die and I live."),
        DuaItem("Upon Waking Up", "Daily", "الْحَمْدُ للهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", "Alhamdu lillahil-ladhi ahyana ba'da ma amatana wa ilayhin-nushur", "Praise is to Allah Who gives us life after He has caused us to die and to Him is the return.")
    )

    val prayerDuas = listOf(
        DuaItem("Entering the Mosque", "Prayer", "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ", "Allahumma-ftah li abwaba rahmatik", "O Allah, open the doors of Your mercy for me."),
        DuaItem("Leaving the Mosque", "Prayer", "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ", "Allahumma inni as'aluka min fadlik", "O Allah, I ask You from Your favor.")
    )

    val healingDuas = listOf(
        DuaItem("For the Sick", "Healing", "أَذْهِبِ الْبَأْسَ رَبَّ النَّاسِ وَاشْفِ أَنْتَ الشَّافِي", "Adhibil-ba'sa Rabbin-nas washfi Antash-Shafi", "Take away the disease, O the Lord of the people! Cure him as You are the One Who cures.")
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
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            item { DuaCategorySection("Daily Duas", dailyDuas) { selectedDua = it } }
            item { DuaCategorySection("Prayer Duas", prayerDuas) { selectedDua = it } }
            item { DuaCategorySection("Healing Duas", healingDuas) { selectedDua = it } }
        }
    }

    selectedDua?.let { dua ->
        DuaDetailDialog(
            dua = dua,
            onDismiss = { selectedDua = null },
            onCopy = {
                clipboardManager.setText(AnnotatedString("${dua.arabicText}\n\n${dua.meaning}"))
            },
            onShare = {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "${dua.title}\n\n${dua.arabicText}\n\n${dua.meaning}")
                }
                context.startActivity(Intent.createChooser(intent, "Share Dua"))
            }
        )
    }
}

@Composable
fun DuaCategorySection(title: String, items: List<DuaItem>, onItemClick: (DuaItem) -> Unit) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        items.forEach { dua ->
            DuaCard(dua) { onItemClick(dua) }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun DuaCard(dua: DuaItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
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

@Composable
fun DuaDetailDialog(dua: DuaItem, onDismiss: () -> Unit, onCopy: () -> Unit, onShare: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.7f)
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = dua.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant)
                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(modifier = Modifier.weight(1f)) {
                    item {
                        Text(
                            text = dua.arabicText,
                            style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 42.sp),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Text(
                            text = "Pronunciation:",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmGold
                        )
                        Text(
                            text = dua.pronunciation,
                            style = MaterialTheme.typography.bodyLarge,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Meaning:",
                            style = MaterialTheme.typography.labelLarge,
                            color = WarmGold
                        )
                        Text(
                            text = dua.meaning,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedButton(
                        onClick = onCopy,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Copy")
                    }
                    Button(
                        onClick = onShare,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Share")
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                ) {
                    Text("Close")
                }
            }
        }
    }
}
