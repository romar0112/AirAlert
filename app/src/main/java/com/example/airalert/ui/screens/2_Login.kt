package com.example.airalert.ui.screens

import android.widget.Toast
import android.content.Context
import com.example.airalert.ui.components.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.airalert.ui.theme.Satoshi
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(navController: NavController) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error1 by remember { mutableStateOf("") }
    var error2 by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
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

            Spacer(Modifier.height(20.dp))

            CustomInputField("Username", username, onValueChange = { username = it
                if (error1.isNotEmpty()) error1 = "" }, leadingIcon = Icons.Default.Person, errorMessage = error1)
            CustomPasswordField("Password", password, onValueChange = { password = it
                if (error2.isNotEmpty()) error2 = "" }, leadingIcon = Icons.Default.Lock, errorMessage = error2)

            Spacer(Modifier.height(20.dp))

            Button(
                onClick = {
                        var hasError = false

                        if (username.isBlank()) {
                            error1 = "Username is required."
                            hasError = true
                        }
                        if (password.isBlank()) {
                            error2 = "Password is required."
                            hasError = true
                        }

                        if (!hasError) {
                            navController.navigate("dashboard")
                            /**KTORlogin(
                                context = mContext,
                                username = username,
                                password = password,
                                onSuccess = { userData ->
                                    userViewModel.setUserData(userData)
                                    navController.navigate("dashboard/${userData.userAcc.username}")
                                },
                                onFailure = {
                                    error1 = " "
                                    error2 = "Incorrect username or password. Please try again."
                                }
                            )**/
                        }
                    },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(40.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF0288D1),
                    contentColor = Color(0xFFE7E7E5)
                )
            ) {
                Text("Login", fontFamily = Satoshi, fontSize = 18.sp)
            }

            TextButton(onClick = { navController.navigate("signup") }) {
                Text(
                    buildString {
                        append("Don't have an account? ")
                    },
                    color = Color.Gray,
                    fontFamily = Satoshi
                )
                Text(
                    text = "Sign Up",
                    color = Color(0xFF0288D1),
                    fontWeight = FontWeight.Bold,
                    fontFamily = Satoshi
                )
            }
        }
    }
}

