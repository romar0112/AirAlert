package com.example.airalert.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.airalert.ui.theme.Satoshi


@Composable
fun AlertCard(title: String, category: String, time: String) {
    val (bgColor, icon, textColor) = when (category) {
        "Critical" -> Triple(Color(0xFFFFCDD2), Icons.Default.Warning, Color(0xFFD32F2F))
        "Warning" -> Triple(Color(0xFFFFF9C4), Icons.Default.ReportProblem, Color(0xFFF57C00))
        "Resolved" -> Triple(Color(0xFFC8E6C9), Icons.Default.CheckCircle, Color(0xFF388E3C))
        else -> Triple(Color.LightGray, Icons.Default.Info, Color.Black)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable { /* TODO: View detailed alert info */ },
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = category,
                    tint = textColor,
                    modifier = Modifier.size(26.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {
                    Text(
                        text = title,
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = textColor
                    )
                    Text(
                        text = time,
                        fontFamily = Satoshi,
                        fontSize = 13.sp,
                        color = Color(0xFF616161)
                    )
                }
            }

            // “Mark as Acknowledged” action (optional)
            IconButton(onClick = { /* TODO: Mark as acknowledged */ }) {
                Icon(
                    imageVector = Icons.Default.Done,
                    contentDescription = "Acknowledge",
                    tint = textColor
                )
            }
        }
    }
}