package com.example.airalert.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.airalert.ui.theme.Satoshi
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontStyle
import com.example.airalert.ui.components.*

@Composable
fun SensorInfoContent(
    innerPadding: PaddingValues,
    sensorModel: String,
    sensorDescription: String
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            // Base blue background behind the rounded section (matches top bar)
            .background(Color(0xFF0288D1))
            .padding(innerPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    color = Color(0xFFF4F6F8),
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
                )
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🧾 Sensor Name
            Text(
                text = sensorModel,
                fontFamily = Satoshi,
                fontWeight = FontWeight.Black,
                fontSize = 28.sp,
                color = Color(0xFF212121),
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(4.dp))

            // 🌫️ Sensor Description
            Text(
                text = sensorDescription,
                fontFamily = Satoshi,
                fontSize = 14.sp,
                color = Color(0xFF757575),
                lineHeight = 20.sp,
                modifier = Modifier.align(Alignment.Start)
            )

            Divider(color = Color(0xFFE0E0E0), modifier = Modifier.padding(vertical = 8.dp))

            // 🔹 Live Data Section
            Text(
                text = "24-Hour Average Trends",
                color = Color.Black,
                fontWeight = FontWeight.Black,
                fontSize = 18.sp,
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .align(Alignment.Start)
            )

            // 🔹 Sample raw data for 24 hours (PM2.5 levels)
            val hourlyData = listOf(
                18f, 22f, 20f, 19f, 25f, 30f, 28f, 24f,
                21f, 20f, 18f, 22f, 25f, 27f, 26f, 24f,
                23f, 22f, 21f, 19f, 20f, 21f, 23f, 25f)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val barWidth = size.width / (hourlyData.size * 1.5f)
                    val maxValue = hourlyData.maxOrNull() ?: 1f
                    val chartHeight = size.height

                    hourlyData.forEachIndexed { index, value ->
                        val barHeight = (value / maxValue) * chartHeight
                        val x = index * (barWidth * 1.5f)
                        drawLine(
                            color = Color(0xFF0288D1),
                            start = Offset(x + barWidth / 2, chartHeight),
                            end = Offset(x + barWidth / 2, chartHeight - barHeight),
                            strokeWidth = barWidth,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "Note: Values are simulated for display only.",
                color = Color.Gray,
                fontSize = 10.sp,
                fontStyle = FontStyle.Italic,
                modifier = Modifier
                    .padding(bottom = 12.dp)
                    .align(Alignment.CenterHorizontally)
            )

            Divider(color = Color(0xFFE0E0E0), modifier = Modifier.padding(vertical = 8.dp))
            Spacer(modifier = Modifier.height(8.dp))

            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxWidth()) {
                val animatedProgress = 0.72f  // sample progress (e.g., 72%)
                val value = 12.0f             // sample PM2.5 value
                val unit = "µg/m³"

                // Determine color based on thresholds
                val levelColor = when {
                    value <= 15f -> Color(0xFF4CAF50) // Safe - Green
                    value <= 35f -> Color(0xFFFFC107) // Warning - Yellow
                    else -> Color(0xFFF44336)         // Critical - Red
                }

                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier.size(90.dp),
                        color = levelColor,
                        trackColor = Color(0xFFE0E0E0),
                        strokeWidth = 8.dp
                    )

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy((-8).dp)
                    ) {
                        Text(
                            text = value.toInt().toString(),
                            fontWeight = FontWeight.Black,
                            color = levelColor,
                            fontSize = 20.sp
                        )
                        Text(
                            text = unit,
                            color = levelColor,
                            fontSize = 10.sp
                        )
                    }
                }
            }

// --- Divider ---
            Spacer(modifier = Modifier.height(16.dp))

// --- Threshold Table Section ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(12.dp))

                // Table Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Text("Safe", fontWeight = FontWeight.Black, fontSize = 13.sp, color = Color(0xFF4CAF50))
                    Text("Warning", fontWeight = FontWeight.Black, fontSize = 13.sp, color = Color(0xFFFFC107))
                    Text("Critical", fontWeight = FontWeight.Black, fontSize = 13.sp, color = Color(0xFFF44336))
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Table Content
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Safe
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFF4CAF50))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("0 - 15 µg/m³", fontSize = 12.sp, color = Color(0xFF4CAF50))
                    }

                    // Warning
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFFFC107))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("16 - 35 µg/m³", fontSize = 12.sp, color = Color(0xFFFFC107))
                    }

                    // Critical
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(16.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color(0xFFF44336))
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("> 35 µg/m³", fontSize = 12.sp, color = Color(0xFFF44336))
                    }
                }
            }
        }
    }
}