package com.example.attendians.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.attendians.data.AttendanceRecord
import com.example.attendians.data.AttendanceRepository
import com.example.attendians.data.User
import com.example.attendians.data.UserRole
import kotlinx.coroutines.launch

enum class Screen {
    HOME,
    LOGIN,
    REGISTER,
    TEACHER_DASHBOARD,
    STUDENT_DASHBOARD,
    ATTENDANCE_SHEET,
    ABOUT,
    FEATURES,
    CONTACT
}

class AttendiansViewModel : ViewModel() {
    private val repository = AttendanceRepository()

    var currentScreen by mutableStateOf(Screen.HOME)
        private set

    var currentUser by mutableStateOf<User?>(null)
        private set

    var attendanceRecords by mutableStateOf<List<AttendanceRecord>>(emptyList())
        private set

    var selectedSubject by mutableStateOf("Advanced Algorithms")

    var selectedDate by mutableStateOf("2026-12-09")

    var isLoading by mutableStateOf(false)
        private set

    var statusMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadAttendance()
    }

    fun navigateTo(screen: Screen) {
        currentScreen = screen
        statusMessage = null
    }

    fun loadAttendance() {
        viewModelScope.launch {
            isLoading = true
            attendanceRecords = repository.getAttendanceRecords()
            isLoading = false
        }
    }

    fun updateAttendanceStatus(recordId: String, isPresent: Boolean) {
        attendanceRecords = attendanceRecords.map {
            if (it.id == recordId) it.copy(isPresent = isPresent) else it
        }
        val updated = attendanceRecords.find { it.id == recordId }
        if (updated != null) {
            viewModelScope.launch {
                repository.saveAttendanceRecord(updated)
            }
        }
    }

    fun login(email: String, pass: String, role: UserRole) {
        currentUser = User(
            id = "U_${System.currentTimeMillis()}",
            name = if (role == UserRole.TEACHER) "Prof. Robert Smith" else "Alice Johnson",
            email = email,
            role = role,
            department = "Computer Science",
            section = "Section A"
        )
        if (role == UserRole.TEACHER) {
            currentScreen = Screen.TEACHER_DASHBOARD
        } else {
            currentScreen = Screen.STUDENT_DASHBOARD
        }
        statusMessage = "Welcome back, ${currentUser?.name}!"
    }

    fun register(name: String, email: String, pass: String, role: UserRole, department: String, section: String) {
        currentUser = User(
            id = "U_${System.currentTimeMillis()}",
            name = name,
            email = email,
            role = role,
            department = department,
            section = section
        )
        if (role == UserRole.TEACHER) {
            currentScreen = Screen.TEACHER_DASHBOARD
        } else {
            currentScreen = Screen.STUDENT_DASHBOARD
        }
        statusMessage = "Account created successfully!"
    }

    fun logout() {
        currentUser = null
        currentScreen = Screen.HOME
        statusMessage = "Logged out successfully."
    }

    fun saveAllAttendance() {
        viewModelScope.launch {
            isLoading = true
            for (record in attendanceRecords) {
                repository.saveAttendanceRecord(record)
            }
            isLoading = false
            statusMessage = "Attendance records successfully saved and synced!"
        }
    }
}
