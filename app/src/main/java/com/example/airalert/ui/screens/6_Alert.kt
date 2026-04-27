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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.airalert.R
import com.example.airalert.ui.components.BottomNavBar
import com.example.airalert.ui.components.DashboardTopBar
import com.example.airalert.ui.components.SensorInfoBottomBar
import com.example.airalert.ui.components.SensorInfoContent
import com.example.airalert.ui.components.SensorInfoTopBar
import com.example.airalert.ui.components.*
import com.example.airalert.ui.theme.Satoshi

@Composable
fun AlertScreen(navController: NavController
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("alert") }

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
                        text = "Alerts / Notifications",
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        color = Color(0xFF757575)
                    )
                    Text(
                        text = "Stay informed when gas levels reach warning or critical thresholds.",
                        fontFamily = Satoshi,
                        fontSize = 15.sp,
                        color = Color.Gray
                    )
                }
            }

            // 🔹 Example alert cards (sample data)
            val alerts = listOf(
                Triple("LPG Level High", "Critical", "2:45 PM • Kitchen"),
                Triple("CO Detected", "Warning", "10:22 AM • Dining Area"),
                Triple("PM2.5 Stable", "Resolved", "Yesterday • Storage Room")
            )

            items(alerts.size) { index ->
                val (title, category, time) = alerts[index]
                AlertCard(title = title, category = category, time = time)
            }

            // 🔹 Bottom Info
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Divider(
                        color = Color(0xFFE0E0E0),
                        modifier = Modifier.padding(vertical = 16.dp)
                    )

                    Text(
                        text = "Push notifications alert you when off-site.\nYou can enable SMS or email notifications in Settings.",
                        fontFamily = Satoshi,
                        fontSize = 13.sp,
                        color = Color.Gray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}