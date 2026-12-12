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
import com.example.attendians.ui.theme.SecondaryRed
import com.example.attendians.ui.theme.SurfaceLightGray
import com.example.attendians.viewmodel.AttendiansViewModel
import com.example.attendians.viewmodel.Screen

@Composable
fun HomeScreen(viewModel: AttendiansViewModel) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
    ) {
        AttendiansNavbar(viewModel)

        // Hero Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceLightGray)
                .padding(horizontal = 24.dp, vertical = 48.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Surface(
                    color = Color(0xFFFFDAD6),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Verified, contentDescription = null, tint = PrimaryRed, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Trusted by Leading Academic Institutions", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PrimaryRed)
                    }
                }

                Text(
                    text = "Smart Attendance.\nA Better Learning Experience.",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryRed,
                    textAlign = TextAlign.Center,
                    lineHeight = 40.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Attendians is a comprehensive digital attendance monitoring system designed for modern schools, colleges, and universities. Seamlessly track attendance, generate real-time reports, and empower both teachers and students.",
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { viewModel.navigateTo(Screen.LOGIN) },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(Icons.Default.Login, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Get Started", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }

                    OutlinedButton(
                        onClick = { viewModel.navigateTo(Screen.ABOUT) },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryRed),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Text("Learn More", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Hero Illustration Card
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.School,
                            contentDescription = null,
                            tint = PrimaryRed,
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Digital Attendance Portal",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = PrimaryRed
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Real-time tracking, cloud sync, and instant reporting at your fingertips.",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }

        // Features Section
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Key Features",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryRed
            )
            Text(
                text = "Everything you need for effortless attendance management",
                fontSize = 13.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                FeatureRow(
                    icon = Icons.Default.CheckCircle,
                    title = "Easy Attendance Recording",
                    description = "Quickly mark students as Present or Absent with clean, organized rows and instant time stamps."
                )
                FeatureRow(
                    icon = Icons.Default.BarChart,
                    title = "Real-Time Reports",
                    description = "Instantly view attendance analytics, percentage summaries, and historical logs."
                )
                FeatureRow(
                    icon = Icons.Default.People,
                    title = "For Teachers and Students",
                    description = "Dedicated portals tailored for educators to manage classes and students to monitor their attendance."
                )
                FeatureRow(
                    icon = Icons.Default.Security,
                    title = "Secure and Reliable",
                    description = "Powered by Firebase cloud security ensuring safe data storage and instant retrieval."
                )
            }
        }

        // About Preview Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(SurfaceLightGray)
                .padding(24.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "About Attendians",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PrimaryRed
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Attendians is engineered to eliminate paper-based friction in educational institutions. By combining a clean academic interface with robust digital workflows, we empower academic excellence.",
                    fontSize = 13.sp,
                    color = Color.DarkGray,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { viewModel.navigateTo(Screen.ABOUT) },
                    colors = ButtonDefaults.buttonColors(containerColor = SecondaryRed),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Read More About Us", color = Color.White)
                }
            }
        }

        AttendiansFooter()
    }
}

@Composable
fun FeatureRow(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, description: String) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceLightGray),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = PrimaryRed,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(imageVector = icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(22.dp))
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = PrimaryRed)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = description, fontSize = 12.sp, color = Color.DarkGray)
            }
        }
    }
}
