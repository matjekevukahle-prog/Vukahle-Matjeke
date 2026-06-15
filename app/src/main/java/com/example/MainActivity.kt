package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.data.database.LeaderboardRepository
import com.example.data.database.QuizDatabase
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.ResultScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.viewmodel.QuizViewModel
import com.example.ui.viewmodel.QuizViewModelFactory
import com.example.ui.viewmodel.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup database and repository
        val database = QuizDatabase.getDatabase(applicationContext)
        val repository = LeaderboardRepository(database.leaderboardDao())
        
        // Instantiate ViewModel using custom Factory
        val viewModel: QuizViewModel by viewModels {
            QuizViewModelFactory(application, repository)
        }

        enableEdgeToEdge()

        setContent {
            val isDarkMode by viewModel.isDarkMode.collectAsState()
            val currentScreen by viewModel.currentScreen.collectAsState()

            MyApplicationTheme(darkTheme = isDarkMode) {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Crossfade(
                        targetState = currentScreen,
                        animationSpec = tween(500),
                        label = "screen_navigation"
                    ) { screen ->
                        when (screen) {
                            is Screen.Welcome -> {
                                WelcomeScreen(viewModel = viewModel)
                            }
                            is Screen.Quiz -> {
                                QuizScreen(viewModel = viewModel)
                            }
                            is Screen.Results -> {
                                ResultScreen(viewModel = viewModel)
                            }
                        }
                    }
                }
            }
        }
    }
}
