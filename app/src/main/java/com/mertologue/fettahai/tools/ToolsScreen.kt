package com.mertologue.fettahai.tools

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.*
import com.mertologue.fettahai.R
import com.mertologue.fettahai.ui.theme.DeepEmerald
import com.mertologue.fettahai.ui.theme.WarmGold
import kotlin.math.abs

@Composable
fun ToolsScreen(
    viewModel: ToolsViewModel = viewModel()
) {
    val heading by viewModel.heading.collectAsState()
    val qiblaAngle by viewModel.qiblaAngle.collectAsState()
    val zikirCount by viewModel.zikirCount.collectAsState()
    val zikirLimit by viewModel.zikirLimit.collectAsState()
    val mosques by viewModel.nearbyMosques.collectAsState()
    val quiz by viewModel.quizQuestion.collectAsState()
    val selectedOption by viewModel.selectedOptionIndex.collectAsState()
    val progress by viewModel.weeklyProgress.collectAsState()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item {
            Text(
                text = "İslami Araçlar",
                style = MaterialTheme.typography.headlineMedium,
                color = WarmGold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        item { QiblaCompass3D(heading, qiblaAngle) }
        
        item { 
            ProgressTrackerCard(
                progress = progress, 
                onUpdate = viewModel::updateProgress 
            ) 
        }

        item { 
            QuizCard(
                quiz = quiz, 
                selectedOption = selectedOption, 
                onOptionSelect = viewModel::selectQuizOption 
            ) 
        }

        item { NearbyMosquesMap(mosques) }

        item {
            AdvancedZikirmatik(
                count = zikirCount,
                limit = zikirLimit,
                onIncrement = viewModel::incrementZikir,
                onReset = viewModel::resetZikir,
                onLimitChange = { viewModel.zikirLimit.value = it }
            )
        }
    }
}

@Composable
fun QiblaCompass3D(heading: Float, qiblaAngle: Float) {
    val rotation = animateFloatAsState(
        targetValue = -heading,
        animationSpec = tween(150, easing = LinearOutSlowInEasing),
        label = "compass"
    )

    val isAligned = abs(heading - qiblaAngle) < 3f
    val alignmentAlpha by animateFloatAsState(
        targetValue = if (isAligned) 1f else 0f,
        animationSpec = tween(500),
        label = "alignment"
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Kıble Pusulası", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            Spacer(modifier = Modifier.height(28.dp))

            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(260.dp)) {
                // Outer Glow on Alignment
                if (isAligned) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(2.dp, WarmGold.copy(alpha = alignmentAlpha), CircleShape)
                            .shadow(
                                elevation = 30.dp,
                                shape = CircleShape,
                                spotColor = WarmGold.copy(alpha = alignmentAlpha),
                                ambientColor = WarmGold.copy(alpha = alignmentAlpha)
                            )
                    )
                }

                // Compass Dial
                Canvas(modifier = Modifier.size(240.dp)) {
                    val radius = size.minDimension / 2
                    rotate(rotation.value) {
                        drawCircle(
                            color = Color.White.copy(alpha = 0.03f),
                            radius = radius,
                        )
                        drawCircle(
                            color = WarmGold.copy(alpha = 0.15f),
                            radius = radius,
                            style = Stroke(2.dp.toPx())
                        )
                        
                        // Markings
                        for (i in 0 until 360 step 15) {
                            val isMajor = i % 90 == 0
                            val angleRad = Math.toRadians(i.toDouble())
                            val length = if (isMajor) 15.dp.toPx() else 8.dp.toPx()
                            val startX = center.x + (radius - length) * Math.sin(angleRad).toFloat()
                            val startY = center.y - (radius - length) * Math.cos(angleRad).toFloat()
                            val endX = center.x + radius * Math.sin(angleRad).toFloat()
                            val endY = center.y - radius * Math.cos(angleRad).toFloat()
                            
                            drawLine(
                                color = if (isMajor) WarmGold else WarmGold.copy(alpha = 0.4f),
                                start = androidx.compose.ui.geometry.Offset(startX, startY),
                                end = androidx.compose.ui.geometry.Offset(endX, endY),
                                strokeWidth = if (isMajor) 2.dp.toPx() else 1.dp.toPx()
                            )
                        }
                    }
                }

                // Kaaba Icon
                Icon(
                    imageVector = Icons.Default.Mosque,
                    contentDescription = "Kaaba",
                    tint = if (isAligned) Color.Green else WarmGold,
                    modifier = Modifier
                        .size(52.dp)
                        .rotate(rotation.value + qiblaAngle)
                        .offset(y = (-95).dp)
                )

                // Central Arrow
                Icon(
                    imageVector = Icons.Default.ExpandLess,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(40.dp).align(Alignment.TopCenter)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = if (isAligned) "Kıbleye Doğru" else "${(qiblaAngle).toInt()}°",
                color = if (isAligned) Color.Green else WarmGold,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ProgressTrackerCard(progress: Int, onUpdate: (Int) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(text = "Haftalık Hatim Takibi", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            Spacer(modifier = Modifier.height(20.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(80.dp)) {
                    CircularProgressIndicator(
                        progress = { progress / 100f },
                        modifier = Modifier.fillMaxSize(),
                        color = WarmGold,
                        strokeWidth = 6.dp,
                        trackColor = Color.White.copy(alpha = 0.1f)
                    )
                    Text(text = "%$progress", style = MaterialTheme.typography.labelLarge, color = Color.White)
                }
                
                Spacer(modifier = Modifier.width(20.dp))
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Haftalık Cüz Hedefi", style = MaterialTheme.typography.bodyMedium, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { progress / 100f },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
                        color = WarmGold,
                        trackColor = Color.White.copy(alpha = 0.1f)
                    )
                }
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { onUpdate(-5) }) {
                        Icon(Icons.Default.Remove, contentDescription = null, tint = WarmGold)
                    }
                    IconButton(onClick = { onUpdate(5) }) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = WarmGold)
                    }
                }
            }
        }
    }
}

@Composable
fun QuizCard(
    quiz: QuizQuestion,
    selectedOption: Int?,
    onOptionSelect: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.QuestionAnswer, contentDescription = null, tint = WarmGold, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Günün İslami Sorusu", style = MaterialTheme.typography.titleMedium, color = WarmGold)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = quiz.question, style = MaterialTheme.typography.bodyLarge, color = Color.White, fontWeight = FontWeight.SemiBold)
            
            Spacer(modifier = Modifier.height(20.dp))
            
            quiz.options.forEachIndexed { index, option ->
                val isSelected = selectedOption == index
                val isCorrect = index == quiz.correctAnswerIndex
                val backgroundColor = when {
                    isSelected && isCorrect -> Color.Green.copy(alpha = 0.1f)
                    isSelected && !isCorrect -> Color.Red.copy(alpha = 0.1f)
                    else -> Color.White.copy(alpha = 0.05f)
                }
                val borderColor = when {
                    isSelected && isCorrect -> Color.Green
                    isSelected && !isCorrect -> Color.Red
                    else -> Color.Transparent
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onOptionSelect(index) },
                    color = backgroundColor,
                    shape = RoundedCornerShape(12.dp),
                    border = if (isSelected) BorderStroke(1.dp, borderColor) else null
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(if (isSelected) borderColor else Color.White.copy(alpha = 0.1f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = ('A' + index).toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) Color.White else Color.White.copy(alpha = 0.5f)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = option, style = MaterialTheme.typography.bodyMedium, color = Color.White)
                    }
                }
            }

            AnimatedVisibility(visible = selectedOption != null) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Divider(color = Color.White.copy(alpha = 0.1f))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = quiz.explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }
        }
    }
}

@Composable
fun NearbyMosquesMap(mosques: List<Mosque>) {
    val context = LocalContext.current
    val istanbul = LatLng(41.0082, 28.9784)
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(istanbul, 14f)
    }

    Card(
        modifier = Modifier.fillMaxWidth().height(420.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.2f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            GoogleMap(
                modifier = Modifier.fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(
                    mapStyleOptions = MapStyleOptions.loadRawResourceStyle(context, R.raw.map_style)
                ),
                uiSettings = MapUiSettings(zoomControlsEnabled = false)
            ) {
                mosques.forEach { mosque ->
                    Marker(
                        state = MarkerState(position = mosque.location),
                        title = mosque.name,
                        snippet = mosque.distance,
                        icon = com.google.android.gms.maps.model.BitmapDescriptorFactory.defaultMarker(com.google.android.gms.maps.model.BitmapDescriptorFactory.HUE_ORANGE)
                    )
                }
            }
            
            Surface(
                color = DeepEmerald.copy(alpha = 0.85f),
                modifier = Modifier.align(Alignment.TopCenter).padding(16.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f))
            ) {
                Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = WarmGold, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Yakındaki Camiler", style = MaterialTheme.typography.labelLarge, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun AdvancedZikirmatik(
    count: Int,
    limit: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onLimitChange: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0x1F0F172A)),
        border = BorderStroke(1.dp, WarmGold.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Zikirmatik", style = MaterialTheme.typography.titleMedium, color = WarmGold)
                Row(modifier = Modifier.background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))) {
                    listOf(33, 99, 0).forEach { l ->
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .background(if (limit == l) WarmGold else Color.Transparent)
                                .clickable { onLimitChange(l) }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = if (l == 0) "∞" else l.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                color = if (limit == l) DeepEmerald else Color.White
                            )
                        }
                    }
                }
            }

            Box(
                modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = count.toString(),
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 72.sp),
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    if (limit > 0) {
                        LinearProgressIndicator(
                            progress = { count.toFloat() / limit },
                            modifier = Modifier.width(140.dp).height(6.dp).clip(CircleShape),
                            color = WarmGold,
                            trackColor = Color.White.copy(alpha = 0.1f)
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onReset, modifier = Modifier.background(Color.White.copy(alpha = 0.05f), CircleShape)) {
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = Color.Red.copy(alpha = 0.6f))
                }
                
                Surface(
                    modifier = Modifier.size(100.dp).clickable { onIncrement() },
                    color = WarmGold,
                    shape = CircleShape,
                    shadowElevation = 16.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = DeepEmerald, modifier = Modifier.size(48.dp))
                    }
                }

                IconButton(onClick = {}, modifier = Modifier.background(Color.White.copy(alpha = 0.05f), CircleShape)) {
                    Icon(Icons.Default.VolumeUp, contentDescription = null, tint = WarmGold.copy(alpha = 0.6f))
                }
            }
        }
    }
}
