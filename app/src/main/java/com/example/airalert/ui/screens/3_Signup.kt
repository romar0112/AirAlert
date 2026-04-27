package com.example.airalert.ui.screens

import android.widget.Toast
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
fun SignupScreen(navController: NavController) {
    var userText by remember { mutableStateOf("") }
    var passText by remember { mutableStateOf("") }
    var pass2Text by remember { mutableStateOf("") }
    var nameText by remember { mutableStateOf("") }
    var contactText by remember { mutableStateOf("") }
    var emailText by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("") }

    var error1 by remember { mutableStateOf("") }
    var error2 by remember { mutableStateOf("") }
    var error3 by remember { mutableStateOf("") }
    var error4 by remember { mutableStateOf("") }
    var error5 by remember { mutableStateOf("") }
    var error6 by remember { mutableStateOf("") }
    var roleError by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6F8))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp)
                .padding(top = 20.dp) // space below the header
                .verticalScroll(rememberScrollState()), // makes form scrollable
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Create an",
                fontSize = 40.sp,
                fontFamily = Satoshi,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0288D1)
            )
            Text(
                text = "Account",
                fontSize = 40.sp,
                fontFamily = Satoshi,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0288D1)
            )

            Spacer(Modifier.height(20.dp))

            CustomInputField("Username", userText, onValueChange = { userText = it
                if (error1.isNotEmpty()) error1 = "" }, leadingIcon = Icons.Default.Person, errorMessage = error1)
            CustomPasswordField("Password", passText, onValueChange = { passText = it
                if (error2.isNotEmpty()) error2 = "" }, leadingIcon = Icons.Default.Lock, errorMessage = error2)
            CustomPasswordField("Confirm Password", pass2Text, onValueChange = { pass2Text = it
                if (error6.isNotEmpty()) error6 = "" }, leadingIcon = Icons.Default.Lock, errorMessage = error6)
            CustomInputField("Name", nameText, onValueChange = { nameText = it
                if (error3.isNotEmpty()) error3 = "" }, leadingIcon = Icons.Default.PersonPin, errorMessage = error3)
            CustomInputField("Contact Number", contactText, onValueChange = { contactText = it
                if (error4.isNotEmpty()) error4 = "" }, leadingIcon = Icons.Default.LocalPhone, errorMessage = error4)
            CustomInputField("Email", emailText, onValueChange = { emailText = it
                if (error5.isNotEmpty()) error5 = "" }, leadingIcon = Icons.Default.Email, errorMessage = error5)
            UserRoleDropdown("Role", selectedRole, onRoleSelected = { selectedRole = it
                    roleError = "" }, leadingIcon = Icons.Default.Groups, errorMessage = roleError)

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    val usernameRegex = Regex("^[a-zA-Z0-9_]{3,15}$") // alphanumeric + underscores, 3-15 chars
                    val passwordRegex = Regex("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d!@#\$%^&*]{6,}$") // letters + numbers, 6+ chars
                    val nameRegex = Regex("^[A-Za-z ]{3,}$")
                    val contactRegex = Regex("^\\d{11}$") // exactly 11 digits
                    val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")

                    var hasError = false
                    error1 = ""
                    error2 = ""
                    error3 = ""
                    error4 = ""
                    error5 = ""
                    error6 = ""
                    roleError = ""

                    // Username validation
                    if (userText.isBlank()) {
                        error1 = "Please fill out the username field."
                        hasError = true
                    } else if (!usernameRegex.matches(userText)) {
                        error1 = "Username must be 3-15 characters with letters, numbers, or _ only."
                        hasError = true
                    }

                    // Password validation
                    if (passText.isBlank()) {
                        error2 = "Please fill out the password field."
                        hasError = true
                    } else if (!passwordRegex.matches(passText)) {
                        error2 = "Password must be at least 6 characters, with letters and numbers."
                        hasError = true
                    }

                    // Confirm Password validation
                    if (pass2Text.isBlank()) {
                        error6 = "Please confirm your password."
                        hasError = true
                    } else if (passText != pass2Text) {
                        error6 = "Passwords do not match."
                        hasError = true
                    }

                    // Name validation
                    if (nameText.isBlank()) {
                        error3 = "Please fill out the name field."
                        hasError = true
                    } else if (!nameRegex.matches(nameText)) {
                        error3 = "Name must be at least 3 letters and contain only letters and spaces."
                        hasError = true
                    }

                    // Contact number validation
                    if (contactText.isBlank()) {
                        error4 = "Please fill out the contact number field."
                        hasError = true
                    } else if (!contactRegex.matches(contactText)) {
                        error4 = "Contact number must be exactly 11 digits."
                        hasError = true
                    }

                    // Email validation
                    if (emailText.isBlank()) {
                        error5 = "Please fill out the email field."
                        hasError = true
                    } else if (!emailRegex.matches(emailText)) {
                        error5 = "Enter a valid email address."
                        hasError = true
                    }

                    // Role validation
                    if (selectedRole.isBlank()) {
                        roleError = "Please select a role."
                        hasError = true
                    }

                    if (!hasError) {
                        // For now, navigate back to login on successful signup simulation
                        navController.navigate("login")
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
                Text("Sign Up", fontFamily = Satoshi, fontSize = 18.sp)
            }

            TextButton(onClick = { navController.navigate("login") }) {
                Text(
                    buildString {
                        append("Already have an account? ")
                    },
                    color = Color.Gray,
                    fontFamily = Satoshi
                )
                Text(
                    text = "Sign In",
                    color = Color(0xFF0288D1),
                    fontWeight = FontWeight.Bold,
                    fontFamily = Satoshi
                )
            }
        }
    }
}