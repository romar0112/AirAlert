package com.example.airalert.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.navigation.NavController

import com.example.airalert.ui.theme.Satoshi

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(key1 = true) {
        delay(2000)
        navController.navigate("login") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val title = buildAnnotatedString {
                withStyle(style = SpanStyle(color = Color(0xFF4FC3F7), fontFamily = Satoshi, fontWeight = FontWeight.Bold)) {
                    append("air")
                }
                withStyle(style = SpanStyle(color = Color(0xFF0288D1), fontFamily = Satoshi, fontWeight = FontWeight.Bold)) {
                    append("alert")
                }
            }

            Text(
                text = title,
                fontSize = 70.sp
            )

            // Subtitle
            Text(
                text = "indoor air quality monitoring app",
                fontFamily = Satoshi, fontWeight = FontWeight.Light,
                fontSize = 20.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 32.dp)
            )
        }
    }
}

