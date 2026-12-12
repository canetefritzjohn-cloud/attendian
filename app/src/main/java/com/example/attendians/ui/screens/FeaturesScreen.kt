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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.attendians.ui.theme.PrimaryRed
import com.example.attendians.ui.theme.SurfaceLightGray
import com.example.attendians.viewmodel.AttendiansViewModel

@Composable
fun FeaturesScreen(viewModel: AttendiansViewModel) {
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
                .padding(24.dp)
        ) {
            Text(
                text = "Application Features",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryRed
            )
            Spacer(modifier = Modifier.height(16.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FeatureRow(
                    icon = Icons.Default.CheckCircle,
                    title = "Easy Attendance Recording",
                    description = "Quickly mark students present or absent with structured rows and time records."
                )
                FeatureRow(
                    icon = Icons.Default.BarChart,
                    title = "Real-Time Reports & Analytics",
                    description = "Instant breakdown of student attendance percentages and history."
                )
                FeatureRow(
                    icon = Icons.Default.People,
                    title = "Teacher & Student Portals",
                    description = "Separate customized interfaces for educators and learners."
                )
                FeatureRow(
                    icon = Icons.Default.CloudSync,
                    title = "Cloud Sync & Firebase Backend",
                    description = "Secure data synchronization across devices using Firebase Firestore."
                )
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        AttendiansFooter()
    }
}
