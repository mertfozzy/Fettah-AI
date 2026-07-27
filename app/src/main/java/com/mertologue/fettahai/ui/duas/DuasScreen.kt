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
        DuaItem("Sabah Zikri", "Günlük", "اللّهُـمَّ بِكَ أَصْـبَحْنا وَبِكَ أَمْسَـينا", "Allahümme bike asbahna ve bike emseyna", "Allah'ım, Senin yardımınla sabaha erdik ve Senin yardımınla akşama erdik."),
        DuaItem("Uyumadan Önce", "Günlük", "بِاسْمِكَ اللّهُمَّ أَمُوتُ وَأَحْيَا", "Bismikellahümme emütü ve ahya", "Senin adınla ey Allah'ım, ölür ve dirilirim (uyur ve uyanırım)."),
        DuaItem("Uyanınca", "Günlük", "الْحَمْدُ للهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", "Elhamdü lillahillezi ahyana ba'de ma ematena ve ileyhin-nuşür", "Bizi öldürdükten sonra dirilten Allah'a hamdolsun. Dönüş ancak O'nadır.")
    )

    val prayerDuas = listOf(
        DuaItem("Camiye Girerken", "Namaz", "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ", "Allahümme-ftah lî ebvabe rahmetik", "Allah'ım, bana rahmet kapılarını aç."),
        DuaItem("Camiden Çıkarken", "Namaz", "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ", "Allahümme innî es'elüke min fadlik", "Allah'ım, Senin lütfundan isterim.")
    )

    val healingDuas = listOf(
        DuaItem("Şifa Duası", "Şifa", "أذْهِبِ الْبَأْسَ رَبَّ النَّاسِ وَاشْفِ أَنْتَ الشَّافِي", "Ezhibil-be'se Rabben-nâsi veşfi enteş-Şâfî", "Ey insanların Rabbi! Acıyı gider, şifa ver, Şafi olan ancak Sensin.")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = "Dualar ve Zikirler",
            style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { DuaCategorySection("Günlük Dualar", dailyDuas) { selectedDua = it } }
            item { DuaCategorySection("Namaz Duaları", prayerDuas) { selectedDua = it } }
            item { DuaCategorySection("Şifa Duaları", healingDuas) { selectedDua = it } }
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
                context.startActivity(Intent.createChooser(intent, "Duayı Paylaş"))
            }
        )
    }
}

@Composable
fun DuaCategorySection(title: String, items: List<DuaItem>, onItemClick: (DuaItem) -> Unit) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp, start = 4.dp)
        )
        items.forEach { dua ->
            DuaCard(dua) { onItemClick(dua) }
            Spacer(modifier = Modifier.height(6.dp))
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
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = dua.title,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 14.sp),
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = dua.category,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = null,
                tint = WarmGold.copy(alpha = 0.3f),
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun DuaDetailDialog(dua: DuaItem, onDismiss: () -> Unit, onCopy: () -> Unit, onShare: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.75f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = dua.title,
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 18.sp),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                Spacer(modifier = Modifier.height(12.dp))

                LazyColumn(modifier = Modifier.weight(1f)) {
                    item {
                        Text(
                            text = dua.arabicText,
                            style = MaterialTheme.typography.headlineSmall.copy(fontSize = 22.sp, lineHeight = 38.sp),
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Okunuşu:",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                            color = WarmGold
                        )
                        Text(
                            text = dua.pronunciation,
                            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp),
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Anlamı:",
                            style = MaterialTheme.typography.labelLarge.copy(fontSize = 13.sp),
                            color = WarmGold
                        )
                        Text(
                            text = dua.meaning,
                            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 14.sp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onCopy,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Kopyala", fontSize = 12.sp)
                    }
                    Button(
                        onClick = onShare,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Paylaş", fontSize = 12.sp)
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
                ) {
                    Text("Kapat")
                }
            }
        }
    }
}
