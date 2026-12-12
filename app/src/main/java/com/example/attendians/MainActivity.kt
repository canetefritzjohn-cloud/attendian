package com.example.attendians

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.attendians.ui.screens.*
import com.example.attendians.ui.theme.AttendiansTheme
import com.example.attendians.viewmodel.AttendiansViewModel
import com.example.attendians.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AttendiansTheme {
                val viewModel: AttendiansViewModel = viewModel()
                Surface(modifier = Modifier.fillMaxSize()) {
                    when (viewModel.currentScreen) {
                        Screen.HOME -> HomeScreen(viewModel)
                        Screen.LOGIN -> LoginScreen(viewModel)
                        Screen.REGISTER -> RegisterScreen(viewModel)
                        Screen.TEACHER_DASHBOARD -> TeacherDashboardScreen(viewModel)
                        Screen.STUDENT_DASHBOARD -> StudentDashboardScreen(viewModel)
                        Screen.ATTENDANCE_SHEET -> AttendanceSheetScreen(viewModel)
                        Screen.ABOUT -> AboutScreen(viewModel)
                        Screen.FEATURES -> FeaturesScreen(viewModel)
                        Screen.CONTACT -> ContactScreen(viewModel)
                    }
                }
            }
        }
    }
}
