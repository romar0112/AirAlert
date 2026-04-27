package com.example.airalert.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.airalert.ui.components.BottomNavBar
import com.example.airalert.ui.components.DashboardTopBar
import com.example.airalert.ui.theme.Satoshi

@Composable
fun LogsScreen(navController: NavController
){
    var expanded by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("logs") }

    Scaffold(
        containerColor = Color(0xFFF4F6F8),
        topBar = {
            DashboardTopBar(navController)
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
                        text = "History Data Logs",
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        color = Color(0xFF757575)
                    )
                    Text(
                        text = "Detailed history of sensor logs for air quality monitoring.",
                        fontFamily = Satoshi,
                        fontSize = 15.sp,
                        color = Color.Gray
                    )
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White, shape = RoundedCornerShape(16.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Historical Data",
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFF0288D1)
                    )

                    Text(
                        text = "Stored historical data for monitoring air quality trends.",
                        fontFamily = Satoshi,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )

                    Divider(color = Color(0xFFE0E0E0), thickness = 1.dp)

                    // 🗓️ List of Daily or Weekly Summaries
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "• List of daily or weekly air quality summaries.",
                            fontFamily = Satoshi,
                            fontSize = 14.sp,
                            color = Color(0xFF424242)
                        )
                        Text(
                            text = "• Weekly pollutant trend reports",
                            fontFamily = Satoshi,
                            fontSize = 14.sp,
                            color = Color(0xFF424242)
                        )
                        Text(
                            text = "• Filters for pollutant types or time ranges",
                            fontFamily = Satoshi,
                            fontSize = 14.sp,
                            color = Color(0xFF424242)
                        )
                        Text(
                            text = "• Export or print monitoring data",
                            fontFamily = Satoshi,
                            fontSize = 14.sp,
                            color = Color(0xFF424242)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 📋 View Detailed Entry Button
                    Button(
                        onClick = { /* TODO: navigate to detailed history screen */ },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF0288D1),
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Text("View Detailed Entry", fontFamily = Satoshi)
                    }
                }
            }
        }
    }
}