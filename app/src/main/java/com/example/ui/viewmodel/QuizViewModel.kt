package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.Question
import com.example.data.QuestionBank
import com.example.data.Subject
import com.example.data.database.LeaderboardEntry
import com.example.data.database.LeaderboardRepository
import com.example.data.database.QuizDatabase
import com.example.ui.sound.QuizSoundPlayer
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface Screen {
    object Welcome : Screen
    object Quiz : Screen
    object Results : Screen
}

class QuizViewModel(
    application: Application,
    private val repository: LeaderboardRepository
) : AndroidViewModel(application) {

    private val soundPlayer = QuizSoundPlayer()

    // Screen navigation state
    private val _currentScreen = MutableStateFlow<Screen>(Screen.Welcome)
    val currentScreen: StateFlow<Screen> = _currentScreen.asStateFlow()

    // Player Information
    private val _playerName = MutableStateFlow("")
    val playerName: StateFlow<String> = _playerName.asStateFlow()

    // Selected Subject
    private val _selectedSubject = MutableStateFlow<Subject?>(null)
    val selectedSubject: StateFlow<Subject?> = _selectedSubject.asStateFlow()

    // Quiz Session States
    private val _activeQuestions = MutableStateFlow<List<Question>>(emptyList())
    val activeQuestions: StateFlow<List<Question>> = _activeQuestions.asStateFlow()

    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _selectedAnswerIndex = MutableStateFlow<Int?>(null)
    val selectedAnswerIndex: StateFlow<Int?> = _selectedAnswerIndex.asStateFlow()

    private val _isAnswered = MutableStateFlow(false)
    val isAnswered: StateFlow<Boolean> = _isAnswered.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()

    // Timer states
    private val _timerSeconds = MutableStateFlow(30)
    val timerSeconds: StateFlow<Int> = _timerSeconds.asStateFlow()

    // Theme selector
    private val _isDarkMode = MutableStateFlow(false)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    // Active Subject filter for leaderboard (combines simple flows)
    private val _leaderboardSubjectFilter = MutableStateFlow<String>("All")
    val leaderboardSubjectFilter: StateFlow<String> = _leaderboardSubjectFilter.asStateFlow()

    // Timer job reference
    private var timerJob: Job? = null

    // Reactive leaderboard list from Room
    val leaderboard: StateFlow<List<LeaderboardEntry>> = _leaderboardSubjectFilter
        .flatMapLatest { filter ->
            if (filter == "All") {
                repository.getTopScores(15)
            } else {
                repository.getTopScoresBySubject(filter, 15)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun setPlayerName(name: String) {
        _playerName.value = name
    }

    fun selectSubject(subject: Subject?) {
        _selectedSubject.value = subject
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    fun setLeaderboardFilter(filter: String) {
        _leaderboardSubjectFilter.value = filter
    }

    // Starts the 30-second timer countdown
    private fun startTimer() {
        timerJob?.cancel()
        _timerSeconds.value = 30
        timerJob = viewModelScope.launch {
            while (_timerSeconds.value > 0) {
                delay(1000)
                _timerSeconds.value -= 1
            }
            // Time ran out! Trigger automatic timeout
            if (!_isAnswered.value) {
                timeoutCurrentQuestion()
            }
        }
    }

    private fun timeoutCurrentQuestion() {
        _isAnswered.value = true
        _selectedAnswerIndex.value = -1 // -1 means timed out / no answer
        soundPlayer.playIncorrectSound()
    }

    fun startQuiz() {
        val subject = _selectedSubject.value ?: return
        val allQuestions = QuestionBank.questions[subject] ?: return
        
        // Randomly pick question subset, or shuffle and pick to make the game dynamic and exciting
        _activeQuestions.value = allQuestions.shuffled().take(20) // Always ensure 20 distinct Grade 7 questions
        _currentQuestionIndex.value = 0
        _selectedAnswerIndex.value = null
        _isAnswered.value = false
        _score.value = 0
        _currentScreen.value = Screen.Quiz
        startTimer()
    }

    fun selectAnswer(optionIndex: Int) {
        if (_isAnswered.value) return // Prevent multiple answers to a single question
        timerJob?.cancel() // Stop the timer immediately
        _selectedAnswerIndex.value = optionIndex
        _isAnswered.value = true

        val currentQuestion = _activeQuestions.value.getOrNull(_currentQuestionIndex.value)
        if (currentQuestion != null) {
            if (optionIndex == currentQuestion.correctAnswerIndex) {
                _score.value += 1
                soundPlayer.playCorrectSound()
            } else {
                soundPlayer.playIncorrectSound()
            }
        }
    }

    fun nextQuestion() {
        val nextIndex = _currentQuestionIndex.value + 1
        if (nextIndex < _activeQuestions.value.size) {
            _currentQuestionIndex.value = nextIndex
            _selectedAnswerIndex.value = null
            _isAnswered.value = false
            startTimer()
        } else {
            // Quiz completed!
            timerJob?.cancel()
            saveScoreToDatabase()
            _currentScreen.value = Screen.Results
        }
    }

    private fun saveScoreToDatabase() {
        val name = _playerName.value.trim().ifEmpty { "Grade 7 Learner" }
        val subject = _selectedSubject.value?.displayName ?: "General"
        val finalScore = _score.value
        val questionsSize = _activeQuestions.value.size.coerceAtLeast(1)
        val percent = ((finalScore.toFloat() / questionsSize.toFloat()) * 100).toInt()

        viewModelScope.launch {
            repository.insertScore(
                LeaderboardEntry(
                    playerName = name,
                    subjectName = subject,
                    score = finalScore,
                    totalQuestions = questionsSize,
                    percentage = percent
                )
            )
        }
    }

    fun clearStatsOnLeaderboard() {
        viewModelScope.launch {
            repository.clearLeaderboard()
        }
    }

    fun returnToHome() {
        _currentScreen.value = Screen.Welcome
        _selectedSubject.value = null
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}

class QuizViewModelFactory(
    private val application: Application,
    private val repository: LeaderboardRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java)) {
            return QuizViewModel(application, repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
