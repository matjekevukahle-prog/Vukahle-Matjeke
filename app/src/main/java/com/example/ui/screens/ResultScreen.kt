package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Subject
import com.example.ui.viewmodel.QuizViewModel

@Composable
fun ResultScreen(
    viewModel: QuizViewModel,
    modifier: Modifier = Modifier
) {
    val playerName by viewModel.playerName.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val activeQuestions by viewModel.activeQuestions.collectAsState()
    val score by viewModel.score.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()
    val leaderboardScores by viewModel.leaderboard.collectAsState()

    val totalQuestions = activeQuestions.size.coerceAtLeast(1)
    val percentage = ((score.toFloat() / totalQuestions.toFloat()) * 100).toInt()
    val isPass = percentage >= 50

    val backgroundColor = if (isDarkMode) Color(0xFF121212) else Color(0xFFF7F9FC)
    val cardBgColor = if (isDarkMode) Color(0xFF1E1E1E) else Color.White
    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subTextColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)
    val subjectColor = Color(selectedSubject?.colorHex ?: 0xFF2196F3)

    // Pass Fail feedback setup
    val feedbackTitle: String
    val feedbackMessage: String
    val feedbackEmoji: String
    val statusColor: Color

    when {
        percentage >= 80 -> {
            feedbackTitle = "Distinction!"
            feedbackMessage = "Incredible work, ${playerName.ifEmpty { "Learner" }}! You have mastered ${selectedSubject?.displayName ?: "this subject"}!"
            feedbackEmoji = "🏆"
            statusColor = Color(0xFF4CAF50) // Emerald green
        }
        percentage >= 50 -> {
            feedbackTitle = "You Passed!"
            feedbackMessage = "Good job, ${playerName.ifEmpty { "Learner" }}! Solid effort on ${selectedSubject?.displayName ?: "this subject"}. Keep studying to score even higher!"
            feedbackEmoji = "⭐️"
            statusColor = Color(0xFF2196F3) // Royal blue
        }
        else -> {
            feedbackTitle = "Keep Trying!"
            feedbackMessage = "Don't give up, ${playerName.ifEmpty { "Learner" }}! Review the solutions and try again. Hard work always pays off!"
            feedbackEmoji = "💪"
            statusColor = Color(0xFFE91E63) // Rosy red
        }
    }

    // Interactive animated percentage state
    var progressTarget by remember { mutableStateOf(0f) }
    LaunchedEffect(Unit) {
        progressTarget = percentage / 100f
    }
    val animatedProgress by animateFloatAsState(
        targetValue = progressTarget,
        animationSpec = tween(1500, easing = FastOutSlowInEasing),
        label = "progress"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Screen Header
        Text(
            text = "Quiz Results",
            fontSize = 24.sp,
            fontWeight = FontWeight.Black,
            color = textColor,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { contentDescription = "Quiz Results Summary Screen" }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Score Card with Animated Ring
        Card(
            colors = CardDefaults.cardColors(containerColor = cardBgColor),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .shadow(elevation = 2.dp, shape = RoundedCornerShape(20.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Pass/Fail Ribbon Emoji
                Text(
                    text = feedbackEmoji,
                    fontSize = 54.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Text(
                    text = feedbackTitle,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Black,
                    color = statusColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.testTag("result_feedback_title")
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Beautiful interactive progress ring
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(150.dp)
                        .semantics { contentDescription = "Score Wheel of $percentage%" }
                ) {
                    CircularProgressIndicator(
                        progress = { animatedProgress },
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("result_progress_wheel"),
                        strokeWidth = 12.dp,
                        color = statusColor,
                        trackColor = if (isDarkMode) Color(0xFF2C2C2C) else Color(0xFFE2E8F0)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$percentage%",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Black,
                            color = textColor,
                            modifier = Modifier.testTag("result_percentage_text")
                        )
                        Text(
                            text = "$score / $totalQuestions Correct",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = subTextColor
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Warm Student feedback
                Text(
                    text = feedbackMessage,
                    fontSize = 15.sp,
                    color = textColor,
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp,
                    modifier = Modifier
                        .padding(horizontal = 8.dp)
                        .testTag("result_feedback_message")
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Leaderboard Quick Look Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .padding(bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.List,
                contentDescription = null,
                tint = subjectColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Live Rankings for ${selectedSubject?.displayName ?: "General"}",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        }

        // Mini Leaderboard List
        Card(
            colors = CardDefaults.cardColors(containerColor = cardBgColor),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .widthIn(max = 500.dp)
                .padding(bottom = 16.dp)
        ) {
            val scoresForThisSubject = leaderboardScores.filter { it.subjectName == selectedSubject?.displayName }
            if (scoresForThisSubject.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Loading Top Scores...", color = subTextColor)
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                        .testTag("result_mini_leaderboard"),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(scoresForThisSubject.take(3)) { index, entry ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (entry.playerName == playerName) subjectColor.copy(alpha = 0.12f) else Color.Transparent)
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = when (index) {
                                        0 -> "🥇"
                                        1 -> "🥈"
                                        2 -> "🥉"
                                        else -> "${index + 1}"
                                    },
                                    fontSize = 16.sp,
                                    modifier = Modifier.padding(end = 8.dp)
                                )
                                Text(
                                    text = entry.playerName,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor
                                )
                            }
                            Text(
                                text = "${entry.score}/${entry.totalQuestions} (${entry.percentage}%)",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = if (entry.percentage >= 50) Color(0xFF4CAF50) else Color(0xFFF44336)
                            )
                        }
                    }
                }
            }
        }

        // Action Options Area
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 500.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Return to Home
            OutlinedButton(
                onClick = { viewModel.returnToHome() },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = subjectColor),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("result_home_button")
                    .semantics { contentDescription = "Return to home category screen" }
            ) {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "MAIN MENU",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Retry Subject Quiz
            Button(
                onClick = { viewModel.startQuiz() },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = subjectColor),
                modifier = Modifier
                    .weight(1f)
                    .height(52.dp)
                    .testTag("result_retry_button")
                    .shadow(elevation = 3.dp, shape = RoundedCornerShape(12.dp))
                    .semantics { contentDescription = "Retry a new random set of questions in ${selectedSubject?.displayName}" }
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "RETRY",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}
