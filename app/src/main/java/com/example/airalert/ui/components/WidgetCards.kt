package com.example.airalert.ui.components

import android.content.Context
import android.util.Log
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun SensorCard(
    title: String,
    subtitle: String,
    value: Float,
    location: String,
    navController: NavController
) {
    // Thresholds + units
    val (safeMax, warningMax, criticalMax, unit) = when (title.uppercase()) {
        "PM2.5" -> Quadruple(15f, 34f, 35f, "µg/m³")
        "LPG", "LEL" -> Quadruple(10f, 49f, 50f, "% LEL")
        "CO" -> Quadruple(4f, 9f, 10f, "mg/m³")
        "NO₂" -> Quadruple(25f, 99f, 100f, "µg/m³")
        "VOC" -> Quadruple(300f, 999f, 1000f, "µg/m³")
        else -> Quadruple(15f, 34f, 35f, "unit")
    }

    // Determine level color
    val levelColor = when {
        value <= safeMax -> Color(0xFF4CAF50)       // Green
        value <= warningMax -> Color(0xFFFFC107)    // Yellow
        else -> Color(0xFFF44336)                   // Red
    }

    // Normalize progress (0–1)
    val targetProgress = (value / criticalMax).coerceIn(0f, 1f)

    // Animate the progress bar fill
    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing)
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 1.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Info icon (top-right)
            IconButton(
                onClick = { navController.navigate("sensor_detail/${title}") },
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(28.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Sensor Info",
                    tint = Color(0xFF757575)
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.align(Alignment.CenterStart)
            ) {
                // Circular progress indicator
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier.size(80.dp),
                        color = levelColor,
                        trackColor = Color(0xFFE0E0E0),
                        strokeWidth = 8.dp
                    )

                    // Value + Unit vertically aligned
                    Column(horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy((-8).dp)) {
                        Text(
                            text = value.toInt().toString(),
                            fontWeight = FontWeight.Black,
                            color = levelColor,
                            fontSize = 18.sp
                        )
                        Text(
                            text = unit,
                            color = levelColor,
                            fontSize = 10.sp
                        )
                    }
                }

                Spacer(Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        fontWeight = FontWeight.Black,
                        color = levelColor, // dynamic based on level
                        fontSize = 18.sp
                    )
                    Text(
                        text = subtitle,
                        color = Color.Gray,
                        fontSize = 14.sp
                    )

                    // Divider between subtitle and location
                    Divider(
                        color = Color(0xFFDDDDDD),
                        thickness = 1.dp,
                        modifier = Modifier
                            .padding(vertical = 6.dp)
                            .fillMaxWidth(0.8f)
                    )

                    Text(
                        text = location,
                        color = Color.DarkGray,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

// Simple helper class
data class Quadruple<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)

