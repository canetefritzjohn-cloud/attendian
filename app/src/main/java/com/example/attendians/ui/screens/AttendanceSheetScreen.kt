package com.example.attendians.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import com.example.attendians.ui.theme.PrimaryRed
import com.example.attendians.ui.theme.SurfaceLightGray
import com.example.attendians.viewmodel.AttendiansViewModel
import com.example.attendians.viewmodel.Screen

@Composable
fun AttendanceSheetScreen(viewModel: AttendiansViewModel) {
    val records = viewModel.attendanceRecords
    val verticalScrollState = rememberScrollState()
    val horizontalScrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceLightGray)
            .verticalScroll(verticalScrollState)
    ) {
        AttendiansNavbar(viewModel)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Header bar with Back button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { viewModel.navigateTo(Screen.TEACHER_DASHBOARD) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = PrimaryRed)
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Attendance Sheet",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = PrimaryRed
                    )
                }

                Button(
                    onClick = { viewModel.saveAllAttendance() },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Save Sheet", fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Class Subject and Date selector card
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Class & Session Details",
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        color = PrimaryRed
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = viewModel.selectedSubject,
                            onValueChange = { viewModel.selectedSubject = it },
                            label = { Text("Class Subject") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            shape = RoundedCornerShape(8.dp)
                        )
                        OutlinedTextField(
                            value = viewModel.selectedDate,
                            onValueChange = { viewModel.selectedDate = it },
                            label = { Text("Date") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            shape = RoundedCornerShape(8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (!viewModel.statusMessage.isNullOrEmpty()) {
                Surface(
                    color = Color(0xFFE8F5E9),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = viewModel.statusMessage!!,
                        color = Color(0xFF2E7D32),
                        fontSize = 13.sp,
                        modifier = Modifier.padding(12.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Functional Digital Attendance Table
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Student Attendance Checklist",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = PrimaryRed
                    )
                    Text(
                        text = "Tap Present (✓) or Absent (X) to update attendance status in real-time.",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(horizontalScrollState)
                    ) {
                        Column {
                            // Table Header
                            Row(
                                modifier = Modifier
                                    .background(PrimaryRed, RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("No.", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(40.dp), fontSize = 12.sp)
                                Text("Student Name", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(150.dp), fontSize = 12.sp)
                                Text("Department", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(140.dp), fontSize = 12.sp)
                                Text("Section", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(80.dp), fontSize = 12.sp)
                                Text("Time In", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(90.dp), fontSize = 12.sp)
                                Text("Time Out", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(90.dp), fontSize = 12.sp)
                                Text("Status (Present / Absent)", color = Color.White, fontWeight = FontWeight.Bold, modifier = Modifier.width(180.dp), fontSize = 12.sp)
                            }

                            // Table Rows
                            records.forEachIndexed { index, record ->
                                val rowBg = if (index % 2 == 0) Color.White else SurfaceLightGray
                                Row(
                                    modifier = Modifier
                                        .background(rowBg)
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("${index + 1}", modifier = Modifier.width(40.dp), fontSize = 13.sp, color = Color.DarkGray)
                                    Text(record.studentName, modifier = Modifier.width(150.dp), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
                                    Text(record.department, modifier = Modifier.width(140.dp), fontSize = 13.sp, color = Color.DarkGray)
                                    Text(record.section, modifier = Modifier.width(80.dp), fontSize = 13.sp, color = Color.DarkGray)
                                    Text(record.timeIn, modifier = Modifier.width(90.dp), fontSize = 13.sp, color = Color.DarkGray)
                                    Text(record.timeOut, modifier = Modifier.width(90.dp), fontSize = 13.sp, color = Color.DarkGray)
                                    
                                    // Present / Absent Toggle Buttons
                                    Row(
                                        modifier = Modifier.width(180.dp),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Button(
                                            onClick = { viewModel.updateAttendanceStatus(record.id, true) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (record.isPresent) Color(0xFF2E7D32) else Color.LightGray
                                            ),
                                            shape = RoundedCornerShape(6.dp),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                            modifier = Modifier.height(32.dp)
                                        ) {
                                            Text("✓ Present", fontSize = 11.sp, color = Color.White)
                                        }

                                        Button(
                                            onClick = { viewModel.updateAttendanceStatus(record.id, false) },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = if (!record.isPresent) Color(0xFFC62828) else Color.LightGray
                                            ),
                                            shape = RoundedCornerShape(6.dp),
                                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                            modifier = Modifier.height(32.dp)
                                        ) {
                                            Text("✕ Absent", fontSize = 11.sp, color = Color.White)
                                        }
                                    }
                                }
                                HorizontalDivider(color = Color.LightGray, thickness = 0.5.dp)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        AttendiansFooter()
    }
}
