package com.example.airalert.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.airalert.ui.components.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.*
import com.example.airalert.R
import com.example.airalert.ui.theme.Satoshi

@Composable
fun SensorInfo(navController: NavController, title: String
){
    Scaffold(
        topBar = {
            SensorInfoTopBar(
                navController = navController,
                sensorName = title,
                sensorImage = R.drawable.pm25_icon, // replace with actual drawable
                onRefresh = { /* TODO: reload sensor data */ }
            )
        },
        bottomBar = {
            SensorInfoBottomBar(

            )
        }
    ) { innerPadding ->
        SensorInfoContent(
            innerPadding = innerPadding,
            sensorModel = "PMS5003",
            sensorDescription = "The PMS5003 is a laser-based air quality sensor that measures Particulate Matter levels with high accuracy. It detects fine dust, smoke, and other airborne pollutants in real time."
        )
    }
}