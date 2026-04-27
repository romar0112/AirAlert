package com.example.airalert.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.airalert.R
import com.example.airalert.ui.components.BottomNavBar
import com.example.airalert.ui.components.DashboardTopBar
import com.example.airalert.ui.theme.Satoshi

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(navController: NavController
) {
    var selectedTab by remember { mutableStateOf("about") }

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
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // 🏪 Restaurant Info
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.restau_logo), // replace with actual logo
                    contentDescription = "Restaurant Logo",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(2.dp, Color(0xFF0288D1), CircleShape),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(verticalArrangement = Arrangement.spacedBy(-3.dp)) {
                    Text(
                        text = "Dohjima Japanese Izakaya",
                        fontFamily = Satoshi,
                        fontWeight = FontWeight.Black,
                        fontSize = 20.sp,
                        color = Color(0xFF212121)
                    )
                    Text(
                        text = "Restaurant",
                        fontFamily = Satoshi,
                        fontSize = 14.sp,
                        color = Color(0xFF757575)
                    )
                }
            }

            Divider(color = Color(0xFFE0E0E0), thickness = 1.dp)

            // 📍 Location Info
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.restau_loc), // replace with your map image
                    contentDescription = "Map Preview",
                    modifier = Modifier
                        .size(80.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.LightGray),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(verticalArrangement = Arrangement.spacedBy(-3.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Location Icon",
                            tint = Color(0xFF0288D1),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Calamba, Laguna",
                            fontFamily = Satoshi,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF212121)
                        )
                    }
                    Text(
                        text = "Ground Floor The Mezzo, Pan-Philippine Hwy, Calamba, Philippines",
                        fontFamily = Satoshi,
                        fontSize = 13.sp,
                        color = Color(0xFF757575)
                    )
                }
            }

            Divider(color = Color(0xFFE0E0E0), thickness = 1.dp)

            // 👩‍💼 Manager Info
            Column {
                Text(
                    text = "Manager Contact",
                    fontFamily = Satoshi,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = Color(0xFF0288D1)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Joana C. Daclitan",
                    fontFamily = Satoshi,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121),
                    fontSize = 16.sp
                )
                Text(
                    text = "izakayadohjima@gmail.com",
                    fontFamily = Satoshi,
                    fontSize = 14.sp,
                    color = Color(0xFF757575)
                )
            }

            Divider(color = Color(0xFFE0E0E0), thickness = 1.dp)

            // 💻 Developer Info
            Column {
                Text(
                    text = "Developers",
                    fontFamily = Satoshi,
                    fontWeight = FontWeight.Black,
                    fontSize = 18.sp,
                    color = Color(0xFF0288D1)
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "AirAlert Development Team",
                    fontFamily = Satoshi,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF212121),
                    fontSize = 16.sp
                )
                Text(
                    text = "airalert.project@gmail.com",
                    fontFamily = Satoshi,
                    fontSize = 14.sp,
                    color = Color(0xFF757575)
                )
            }

            // ✏️ Edit Information Button
            Button(
                onClick = { /* TODO: edit info screen */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0288D1),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .shadow(elevation = 6.dp, shape = RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Edit Information",
                    fontFamily = Satoshi,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        }
    }
}