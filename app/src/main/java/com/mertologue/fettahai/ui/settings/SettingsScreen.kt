package com.mertologue.fettahai.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mertologue.fettahai.data.repository.PreferenceManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val preferenceManager = remember { PreferenceManager(context) }
    val scope = rememberCoroutineScope()

    val notificationsEnabled by preferenceManager.notificationsEnabled.collectAsState(initial = true)
    val autoLocation by preferenceManager.autoLocation.collectAsState(initial = true)
    val soundType by preferenceManager.notifSoundType.collectAsState(initial = "Adhan")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ayarlar", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SettingsSection(title = "Konum Ayarları", icon = Icons.Default.Place) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Otomatik Konum", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = autoLocation,
                            onCheckedChange = { scope.launch { preferenceManager.setAutoLocation(it) } }
                        )
                    }
                    if (!autoLocation) {
                        OutlinedButton(onClick = { /* Şehir Seçme Diyaloğu */ }, modifier = Modifier.fillMaxWidth()) {
                            Text("Şehir Seç: İstanbul")
                        }
                    }
                }
            }

            item {
                SettingsSection(title = "Bildirimler", icon = Icons.Default.Notifications) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Namaz Vakitleri Bildirimi", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = notificationsEnabled,
                            onCheckedChange = { scope.launch { preferenceManager.setNotificationsEnabled(it) } }
                        )
                    }
                    
                    if (notificationsEnabled) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Bildirim Sesi", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        val sounds = listOf("Ezan Sesi", "Kısa Bildirim", "Sessiz")
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            sounds.forEach { sound ->
                                FilterChip(
                                    selected = soundType == sound,
                                    onClick = { scope.launch { preferenceManager.setNotifSoundType(sound) } },
                                    label = { Text(sound) },
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                SettingsSection(title = "Uygulama Tercihleri", icon = Icons.Default.Settings) {
                    Text("Hesaplama Metodu", style = MaterialTheme.typography.bodyLarge)
                    Text("Diyanet İşleri Başkanlığı", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
fun SettingsSection(title: String, icon: ImageVector, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(16.dp))
            content()
        }
    }
}
