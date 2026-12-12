package com.example.attendians.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.attendians.ui.theme.PrimaryRed
import com.example.attendians.ui.theme.SurfaceLightGray
import com.example.attendians.viewmodel.AttendiansViewModel

@Composable
fun AboutScreen(viewModel: AttendiansViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLightGray)
            .verticalScroll(rememberScrollState())
    ) {
        AttendiansNavbar(viewModel)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = PrimaryRed,
                        modifier = Modifier.size(56.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "About Attendians",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryRed
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Attendians – Smart Attendance Monitoring System is a cutting-edge academic platform built to modernize classroom management and student attendance tracking.",
                        fontSize = 14.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Our mission is to eliminate administrative bottlenecks, provide instant analytics to educators, and offer transparent attendance tracking for students across schools and universities worldwide.",
                        fontSize = 14.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        AttendiansFooter()
    }
}
