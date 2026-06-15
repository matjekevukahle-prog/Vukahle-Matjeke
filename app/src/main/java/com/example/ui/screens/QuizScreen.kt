package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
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
import com.example.ui.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    modifier: Modifier = Modifier
) {
    val activeQuestions by viewModel.activeQuestions.collectAsState()
    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val selectedAnswerIndex by viewModel.selectedAnswerIndex.collectAsState()
    val isAnswered by viewModel.isAnswered.collectAsState()
    val timerSeconds by viewModel.timerSeconds.collectAsState()
    val score by viewModel.score.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()

    val currentQuestion = activeQuestions.getOrNull(currentIndex)
    val totalCount = activeQuestions.size

    val backgroundColor = if (isDarkMode) Color(0xFF121212) else Color(0xFFF7F9FC)
    val cardBgColor = if (isDarkMode) Color(0xFF1E1E1E) else Color.White
    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subTextColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)
    val primarySubjectColor = Color(selectedSubject?.colorHex ?: 0xFF2196F3)

    // Animated timer scale for progress bar
    val progressFactor = timerSeconds / 30f
    val timerProgressBarColor = when {
        progressFactor > 0.5f -> Color(0xFF4CAF50) // Safe green
        progressFactor > 0.2f -> Color(0xFFFF9800) // Caution yellow
        else -> Color(0xFFF44336) // Danger red
    }

    Scaffold(
        topBar = {
            Surface(
                color = cardBgColor,
                tonalElevation = 2.dp,
                modifier = Modifier.shadow(1.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Back Home Option
                    IconButton(
                        onClick = { viewModel.returnToHome() },
                        modifier = Modifier
                            .testTag("quiz_back_home_button")
                            .semantics { contentDescription = "Return home and quit current quiz" }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Home,
                            contentDescription = "Home",
                            tint = subTextColor
                        )
                    }

                    // Title Detail (Subject + Score)
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${selectedSubject?.icon ?: "❓"} ${selectedSubject?.displayName ?: "Quiz"}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = textColor
                        )
                        Text(
                            text = "Score: $score / $totalCount",
                            fontSize = 12.sp,
                            color = primarySubjectColor,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Dummy Placeholder to align center perfectly
                    Box(modifier = Modifier.size(48.dp))
                }
            }
        },
        containerColor = backgroundColor,
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        if (currentQuestion == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                CircularProgressIndicator(color = primarySubjectColor)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Preparing your Grade 7 test...", color = textColor)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                Spacer(modifier = Modifier.height(12.dp))

                // Question Counts and Timer Indicators
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Question ${currentIndex + 1} of $totalCount",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = subTextColor,
                        modifier = Modifier.semantics {
                            contentDescription = "Question indicator: Question ${currentIndex + 1} of $totalCount"
                        }
                    )

                    // Countdown Timer
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.semantics {
                            contentDescription = "$timerSeconds seconds remaining on this question"
                        }
                    ) {
                        val infiniteOffset = rememberInfiniteTransition(label = "pulse")
                        val scaleTimerPulse by infiniteOffset.animateFloat(
                            initialValue = 0.95f,
                            targetValue = 1.05f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(500, easing = LinearEasing),
                                repeatMode = RepeatMode.Reverse
                            ),
                            label = "pulse_anim"
                        )

                        Text(
                            text = if (timerSeconds == 0) "⏱️ TIME'S OUT!" else "⏱️ $timerSeconds s",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Black,
                            color = timerProgressBarColor,
                            modifier = Modifier.testTag("quiz_timer_label")
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Timer Linear Progress Bar
                LinearProgressIndicator(
                    progress = { progressFactor },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .testTag("quiz_timer_progress_bar"),
                    color = timerProgressBarColor,
                    trackColor = if (isDarkMode) Color(0xFF333333) else Color(0xFFE0E0E0)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Core Question Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = cardBgColor),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .shadow(elevation = 1.dp, shape = RoundedCornerShape(18.dp))
                        .semantics {
                            contentDescription = "Question context: ${currentQuestion.text}"
                        }
                ) {
                    Text(
                        text = currentQuestion.text,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                            .testTag("quiz_question_text")
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Standardized 4 Choice buttons
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 600.dp)
                        .testTag("options_container"),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    currentQuestion.options.forEachIndexed { index, option ->
                        val isOptionSelectedByPlayer = selectedAnswerIndex == index
                        val isCurrentOptionCorrect = index == currentQuestion.correctAnswerIndex

                        // Beautiful color styling depending on state
                        val choiceBgColor = when {
                            !isAnswered -> cardBgColor
                            isOptionSelectedByPlayer && isCurrentOptionCorrect -> Color(0xFFE8F5E9) // Success green tint
                            isOptionSelectedByPlayer && !isCurrentOptionCorrect -> Color(0xFFFFEBEE) // Error red tint
                            isCurrentOptionCorrect -> Color(0xFFE8F5E9) // Reveal correct choice
                            else -> cardBgColor.copy(alpha = 0.5f)
                        }

                        val choiceDetailsColor = when {
                            !isAnswered -> if (isDarkMode) Color.White else Color(0xFF333333)
                            isOptionSelectedByPlayer && isCurrentOptionCorrect -> Color(0xFF2E7D32)
                            isOptionSelectedByPlayer && !isCurrentOptionCorrect -> Color(0xFFC62828)
                            isCurrentOptionCorrect -> Color(0xFF2E7D32)
                            else -> subTextColor.copy(alpha = 0.5f)
                        }

                        val choiceBorderColor = when {
                            !isAnswered -> if (isDarkMode) Color(0xFF333333) else Color(0xFFE0E0E0)
                            isOptionSelectedByPlayer && isCurrentOptionCorrect -> Color(0xFF4CAF50)
                            isOptionSelectedByPlayer && !isCurrentOptionCorrect -> Color(0xFFF44336)
                            isCurrentOptionCorrect -> Color(0xFF4CAF50)
                            else -> Color.Transparent
                        }

                        val accessibilityDescription = when {
                            !isAnswered -> "Option ${index + 1}: $option. Press to select."
                            isOptionSelectedByPlayer && isCurrentOptionCorrect -> "Selected option ${index + 1}: $option. Correct answer!"
                            isOptionSelectedByPlayer && !isCurrentOptionCorrect -> "Selected option ${index + 1}: $option. Incorrect answer."
                            isCurrentOptionCorrect -> "Option ${index + 1}: $option. This is the correct answer."
                            else -> "Option ${index + 1}: $option"
                        }

                        Card(
                            colors = CardDefaults.cardColors(containerColor = choiceBgColor),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .minimumInteractiveComponentSize() // accessibility touch size 48dp
                                .shadow(elevation = if (isOptionSelectedByPlayer) 3.dp else 1.dp, shape = RoundedCornerShape(14.dp))
                                .border(width = 2.dp, color = choiceBorderColor, shape = RoundedCornerShape(14.dp))
                                .clickable(enabled = !isAnswered) {
                                    viewModel.selectAnswer(index)
                                }
                                .testTag("option_button_$index")
                                .semantics {
                                    contentDescription = accessibilityDescription
                                }
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Left Index Box
                                Box(
                                    modifier = Modifier
                                        .size(28.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(
                                            if (!isAnswered) primarySubjectColor.copy(alpha = 0.15f)
                                            else choiceDetailsColor.copy(alpha = 0.15f)
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = when (index) {
                                            0 -> "A"
                                            1 -> "B"
                                            2 -> "C"
                                            else -> "D"
                                        },
                                        fontWeight = FontWeight.Bold,
                                        color = if (!isAnswered) primarySubjectColor else choiceDetailsColor,
                                        fontSize = 14.sp
                                    )
                                }

                                Spacer(modifier = Modifier.width(16.dp))

                                // Option descriptive text
                                Text(
                                    text = option,
                                    color = choiceDetailsColor,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1f)
                                )

                                // Right status indicator icons
                                if (isAnswered) {
                                    val statusEmoji = when {
                                        isCurrentOptionCorrect -> "✅"
                                        isOptionSelectedByPlayer && !isCurrentOptionCorrect -> "❌"
                                        else -> ""
                                    }
                                    if (statusEmoji.isNotEmpty()) {
                                        Text(
                                            text = statusEmoji,
                                            fontSize = 20.sp,
                                            modifier = Modifier.padding(start = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Answer Feedback and Explanation display
                AnimatedVisibility(
                    visible = isAnswered,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    val wasCorrect = selectedAnswerIndex == currentQuestion.correctAnswerIndex
                    val statusText = when {
                        selectedAnswerIndex == -1 -> "⏳ TIME'S OUT!"
                        wasCorrect -> "🎉 CORRECT!"
                        else -> "❌ INCORRECT"
                    }
                    val statusTintColor = when {
                        selectedAnswerIndex == -1 -> Color(0xFFFF9800)
                        wasCorrect -> Color(0xFF4CAF50)
                        else -> Color(0xFFF44336)
                    }

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isDarkMode) Color(0xFF2C2C2C) else Color(0xFFFFFDE7)
                        ),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 600.dp)
                            .padding(vertical = 18.dp)
                            .semantics {
                                contentDescription = "Explanation block: $statusText: ${currentQuestion.explanation}"
                            }
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Info,
                                    contentDescription = null,
                                    tint = statusTintColor,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = statusText,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = statusTintColor,
                                    modifier = Modifier.testTag("quiz_feedback_title")
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = currentQuestion.explanation,
                                fontSize = 14.sp,
                                color = textColor,
                                modifier = Modifier.testTag("quiz_explanation_text")
                            )
                        }
                    }
                }

                // Proceed Trigger Button
                if (isAnswered) {
                    val isLastQuestion = currentIndex == totalCount - 1
                    Button(
                        onClick = { viewModel.nextQuestion() },
                        colors = ButtonDefaults.buttonColors(containerColor = primarySubjectColor),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 350.dp)
                            .height(50.dp)
                            .padding(bottom = 30.dp) // Generous margins
                            .testTag("quiz_next_button")
                            .semantics {
                                contentDescription = if (isLastQuestion) "Finish quiz and view final results" else "Proceed to next question"
                            }
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = if (isLastQuestion) "VIEW RESULTS" else "NEXT QUESTION",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                } else {
                    Spacer(modifier = Modifier.height(48.dp))
                }
            }
        }
    }
}

