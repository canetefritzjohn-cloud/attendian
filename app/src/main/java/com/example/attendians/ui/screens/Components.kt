package com.example.attendians.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.attendians.ui.theme.PrimaryRed
import com.example.attendians.ui.theme.SurfaceLightGray
import com.example.attendians.viewmodel.AttendiansViewModel
import com.example.attendians.viewmodel.Screen

@Composable
fun AttendiansNavbar(viewModel: AttendiansViewModel) {
    Surface(
        shadowElevation = 4.dp,
        color = Color.White,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Logo and Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(end = 8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = PrimaryRed,
                    modifier = Modifier.size(36.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = "Logo",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Attendians",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryRed
                    )
                    Text(
                        text = "Smart Attendance",
                        fontSize = 10.sp,
                        color = Color.Gray
                    )
                }
            }

            // Navigation Links / Actions
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = { viewModel.navigateTo(Screen.HOME) }) {
                    Text("Home", color = if (viewModel.currentScreen == Screen.HOME) PrimaryRed else Color.DarkGray)
                }
                TextButton(onClick = { viewModel.navigateTo(Screen.ABOUT) }) {
                    Text("About", color = if (viewModel.currentScreen == Screen.ABOUT) PrimaryRed else Color.DarkGray)
                }
                TextButton(onClick = { viewModel.navigateTo(Screen.FEATURES) }) {
                    Text("Features", color = if (viewModel.currentScreen == Screen.FEATURES) PrimaryRed else Color.DarkGray)
                }
                TextButton(onClick = { viewModel.navigateTo(Screen.CONTACT) }) {
                    Text("Contact", color = if (viewModel.currentScreen == Screen.CONTACT) PrimaryRed else Color.DarkGray)
                }

                if (viewModel.currentUser != null) {
                    Button(
                        onClick = {
                            if (viewModel.currentUser?.role == com.example.attendians.data.UserRole.TEACHER) {
                                viewModel.navigateTo(Screen.TEACHER_DASHBOARD)
                            } else {
                                viewModel.navigateTo(Screen.STUDENT_DASHBOARD)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Dashboard", fontSize = 12.sp, color = Color.White)
                    }
                } else {
                    Button(
                        onClick = { viewModel.navigateTo(Screen.LOGIN) },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text("Login", fontSize = 12.sp, color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
fun AttendiansFooter() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(SurfaceLightGray)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Attendians – Smart Attendance Monitoring System",
            fontWeight = FontWeight.Bold,
            color = PrimaryRed,
            fontSize = 16.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Smart Attendance. A Better Learning Experience.",
            color = Color.Gray,
            fontSize = 12.sp
        )
        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider(color = Color.LightGray, thickness = 1.dp)
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "© 2026 Attendians Inc. All rights reserved.",
            color = Color.DarkGray,
            fontSize = 11.sp
        )
    }
}
