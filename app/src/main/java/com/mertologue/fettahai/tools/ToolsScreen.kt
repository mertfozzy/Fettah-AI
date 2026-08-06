package com.mertologue.fettahai.tools

import android.content.Context
import android.content.Intent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mertologue.fettahai.ui.theme.WarmGold
import kotlin.math.abs

@Composable
fun ToolsScreen(
    viewModel: ToolsViewModel = viewModel(),
    innerPadding: PaddingValues = PaddingValues()
) {
    val heading by viewModel.heading.collectAsState()
    val qiblaAngle by viewModel.qiblaAngle.collectAsState()
    val zikirCount by viewModel.zikirCount.collectAsState()
    val zikirLimit by viewModel.zikirLimit.collectAsState()
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .padding(bottom = innerPadding.calculateBottomPadding()),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "İslami Araçlar",
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 8.dp)
            )
        }

        item {
            TraditionalQiblaCompass(heading, qiblaAngle)
        }

        item {
            ChunkyZikirmatic(
                count = zikirCount,
                limit = zikirLimit,
                onIncrement = viewModel::incrementZikir,
                onReset = viewModel::resetZikir
            )
        }

        item {
            FridayMessagesSection(context)
        }
    }
}

@Composable
fun TraditionalQiblaCompass(heading: Float, qiblaAngle: Float) {
    val rotation by animateFloatAsState(
        targetValue = -heading,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "compass"
    )

    val isAligned = abs(heading - qiblaAngle) < 5f
    val compassColor by animateColorAsState(
        targetValue = if (isAligned) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary,
        label = "alignmentColor"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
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
            Text(
                text = "Kıble Pusulası",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(200.dp)) {
                Canvas(modifier = Modifier.size(180.dp)) {
                    val radius = size.minDimension / 2
                    rotate(rotation) {
                        drawCircle(
                            color = compassColor,
                            radius = radius,
                            style = Stroke(4.dp.toPx())
                        )

                        for (i in 0 until 360 step(30)) {
                            val angleRad = Math.toRadians(i.toDouble())
                            val length = if (i % 90 == 0) 10.dp.toPx() else 6.dp.toPx()
                            val startX = center.x + (radius - length - 8.dp.toPx()) * Math.sin(angleRad).toFloat()
                            val startY = center.y - (radius - length - 8.dp.toPx()) * Math.cos(angleRad).toFloat()
                            val endX = center.x + (radius - 8.dp.toPx()) * Math.sin(angleRad).toFloat()
                            val endY = center.y - (radius - 8.dp.toPx()) * Math.cos(angleRad).toFloat()
                            
                            drawLine(
                                color = compassColor.copy(alpha = 0.5f),
                                start = androidx.compose.ui.geometry.Offset(startX, startY),
                                end = androidx.compose.ui.geometry.Offset(endX, endY),
                                strokeWidth = 2.dp.toPx()
                            )
                        }
                    }
                }

                Column(
                    modifier = Modifier.rotate(rotation + qiblaAngle),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Mosque,
                        contentDescription = "Kıble",
                        tint = WarmGold,
                        modifier = Modifier.size(40.dp)
                    )
                    Spacer(modifier = Modifier.height(120.dp))
                }

                Icon(
                    imageVector = Icons.Default.Navigation,
                    contentDescription = null,
                    tint = if (isAligned) Color(0xFF2E7D32) else Color.Red,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (isAligned) "Kıbleye Yöneldiniz" else "Yönünüzü Ayarlayın",
                color = if (isAligned) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ChunkyZikirmatic(
    count: Int,
    limit: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Zikirmatik",
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                IconButton(onClick = onReset) {
                    Icon(Icons.Default.Refresh, contentDescription = "Sıfırla", tint = Color.Red.copy(alpha = 0.7f), modifier = Modifier.size(20.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp),
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.05f),
                shape = RoundedCornerShape(12.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = count.toString().padStart(4, '0'),
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 48.sp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onIncrement,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Text(
                    text = "ZEKİR",
                    style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

@Composable
fun FridayMessagesSection(context: Context) {
    val messages = listOf(
        "Hayırlı Cumalar. Allah dualarınızı kabul etsin.",
        "Mübarek Cuma gününüz kutlu olsun. Huzur ve dua ile.",
        "Gününüz aydın, Cumanız mübarek olsun."
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Cuma Mesajları",
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            messages.forEach { msg ->
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = msg,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp)
                        )
                        IconButton(onClick = { 
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, msg)
                            }
                            context.startActivity(Intent.createChooser(intent, "Cuma Mesajı Paylaş"))
                        }, modifier = Modifier.size(32.dp)) {
                            Icon(Icons.Default.Share, contentDescription = "Paylaş", tint = WarmGold, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }
        }
    }
}
