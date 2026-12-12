package com.example.attendians.data

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val role: UserRole = UserRole.STUDENT,
    val department: String = "Computer Science",
    val section: String = "Section A"
)

enum class UserRole {
    TEACHER, STUDENT
}

data class AttendanceRecord(
    val id: String = "",
    val studentId: String = "",
    val studentName: String = "",
    val department: String = "",
    val section: String = "",
    val subject: String = "",
    val date: String = "",
    val timeIn: String = "08:30 AM",
    val timeOut: String = "05:00 PM",
    val isPresent: Boolean = true
)
