package com.example.airalert.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.airalert.ui.theme.Satoshi
import com.example.airalert.ui.components.*
import kotlinx.coroutines.launch

@Composable
fun DashboardScreen(
    navController: NavController
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("dashboard") }

    Scaffold(
        containerColor = Color(0xFFF4F6F8),
        topBar = {
            DashboardTopBar(
                navController
            )
        },
        bottomBar = {
            BottomNavBar(
                selectedTab = selectedTab,
                onTabSelected = { tab ->
                    selectedTab = tab
                    navController.navigate(tab)
                },
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, bottom = 4.dp)
                ) {
                    Text(
                        text = "Dashboard",
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        color = Color(0xFF757575)
                    )
                    Text(
                        text = "An overview of air quality and gas sensors",
                        fontFamily = Satoshi,
                        fontSize = 15.sp,
                        color = Color.Gray
                    )
                }
            }

            item { SensorCard("PM2.5", "Particulate Matter", 12f, "Kitchen", navController) }
            item { SensorCard("LPG", "Liquefied Petroleum Gas", 40f, "Kitchen", navController) }
            item { SensorCard("CO", "Carbon Monoxide", 3f, "Kitchen", navController) }
            item { SensorCard("NO₂", "Nitrogen Dioxide", 101f, "Kitchen", navController) }
            item { SensorCard("VOC", "Volatile Organic Compounds", 950f, "Dining Area", navController) }
        }
    }
}
