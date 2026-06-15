package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Subject
import com.example.data.database.LeaderboardEntry
import com.example.ui.viewmodel.QuizViewModel
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WelcomeScreen(
    viewModel: QuizViewModel,
    modifier: Modifier = Modifier
) {
    val playerName by viewModel.playerName.collectAsState()
    val selectedSubject by viewModel.selectedSubject.collectAsState()
    val leaderboardScores by viewModel.leaderboard.collectAsState()
    val activeFilter by viewModel.leaderboardSubjectFilter.collectAsState()
    val isDarkMode by viewModel.isDarkMode.collectAsState()

    var showLeaderboardSheet by remember { mutableStateOf(false) }

    // Visual bubble background effect
    val infiniteTransition = rememberInfiniteTransition(label = "bubbles")
    val bubbleOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 200f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bubble_anim"
    )

    val backgroundColor = if (isDarkMode) Color(0xFF121212) else Color(0xFFF7F9FC)
    val cardBgColor = if (isDarkMode) Color(0xFF1E1E1E) else Color.White
    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subTextColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)

    val decorationColor1 = if (isDarkMode) Color(0x112196F3) else Color(0x222196F3)
    val decorationColor2 = if (isDarkMode) Color(0x11E91E63) else Color(0x22E91E63)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
            .drawBehind {
                // Playful canvas bubble graphics
                drawCircle(
                    color = decorationColor1,
                    radius = 250f,
                    center = Offset(100f, 300f + bubbleOffset)
                )
                drawCircle(
                    color = decorationColor2,
                    radius = 350f,
                    center = Offset(size.width - 150f, size.height - 400f - bubbleOffset)
                )
                drawCircle(
                    color = decorationColor1,
                    radius = 150f,
                    center = Offset(size.width * 0.4f, size.height * 0.2f + (bubbleOffset / 2))
                )
            }
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            // Header with Dark Mode and Leaderboard Toggles
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Top-left branding
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.semantics { contentDescription = "App logo" }
                ) {
                    Text(
                        text = "🎓",
                        fontSize = 28.sp,
                        modifier = Modifier.padding(end = 4.dp)
                    )
                    Text(
                        text = "SmartStudy",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) Color(0xFF4FC3F7) else Color(0xFF2196F3)
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Leaderboard Button
                    IconButton(
                        onClick = { showLeaderboardSheet = true },
                        modifier = Modifier
                            .testTag("leaderboard_open_button")
                            .semantics { contentDescription = "View high scores leaderboard" }
                    ) {
                        Icon(
                            imageVector = Icons.Default.List,
                            contentDescription = "Leaderboard",
                            tint = if (isDarkMode) Color(0xFFFFD700) else Color(0xFFFF9800)
                        )
                    }

                    // Dark Mode Toggle Button (using playful Emojis)
                    IconButton(
                        onClick = { viewModel.toggleDarkMode() },
                        modifier = Modifier
                            .testTag("dark_mode_toggle")
                            .semantics { contentDescription = "Toggle between light and dark theme" }
                    ) {
                        Text(
                            text = if (isDarkMode) "☀️" else "🌙",
                            fontSize = 22.sp
                        )
                    }
                }
            }

            // Welcome App Banner
            Text(
                text = "Grade 7 Quiz Challenge",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = textColor,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(bottom = 4.dp)
                    .semantics { contentDescription = "Grade 7 Quiz Challenge Heading" }
            )

            Text(
                text = "Show off your skills in South African Grade 7 subjects! Earn high scores!",
                fontSize = 14.sp,
                color = subTextColor,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 20.dp)
            )

            // Name Input Section
            Card(
                colors = CardDefaults.cardColors(containerColor = cardBgColor),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 500.dp)
                    .padding(bottom = 20.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Enter Your Name:",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = textColor,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .semantics { contentDescription = "Input prompt: Enter player name" }
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = playerName,
                        onValueChange = { viewModel.setPlayerName(it) },
                        placeholder = { Text("e.g. Sipho, Emily, Thabo...") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("player_name_input")
                            .semantics { contentDescription = "Name text entry box" },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF2196F3),
                            unfocusedBorderColor = subTextColor.copy(alpha = 0.5f)
                        ),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null,
                                tint = Color(0xFF2196F3)
                            )
                        }
                    )
                }
            }

            // Subject Selection Header
            Text(
                text = "Choose Your Challenge Subject",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = textColor,
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 12.dp, start = 4.dp)
                    .semantics { contentDescription = "Header: Selection grid of subjects" }
            )

            // Dynamic Subject Grid
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 140.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .widthIn(max = 600.dp)
            ) {
                items(Subject.values()) { subject ->
                    val isSelected = selectedSubject == subject
                    val cardBorderColor = if (isSelected) Color(subject.colorHex) else Color.Transparent
                    val cardBorderWidth = if (isSelected) 3.dp else 0.dp
                    
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isSelected) Color(subject.colorHex).copy(alpha = 0.15f) else cardBgColor
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 6.dp else 2.dp),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(0.95f)
                            .shadow(
                                elevation = if (isSelected) 6.dp else 2.dp,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .clickable { viewModel.selectSubject(subject) }
                            .testTag("subject_card_${subject.name.lowercase()}")
                            .semantics {
                                contentDescription = "${subject.displayName} subject. ${subject.description}. ${if (isSelected) "Selected" else "Click to select"}"
                            }
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = subject.icon,
                                fontSize = 42.sp,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                            Text(
                                text = subject.displayName,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = textColor,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = subject.description,
                                fontSize = 10.sp,
                                color = subTextColor,
                                textAlign = TextAlign.Center,
                                maxLines = 2
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Action Start Button
            Button(
                onClick = { viewModel.startQuiz() },
                enabled = selectedSubject != null,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(selectedSubject?.colorHex ?: 0xFF9E9E9E)
                ),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 450.dp)
                    .height(56.dp)
                    .testTag("start_quiz_button")
                    .shadow(elevation = 6.dp, shape = RoundedCornerShape(14.dp))
                    .semantics {
                        contentDescription = if (selectedSubject != null) "Start Quiz on ${selectedSubject!!.displayName}" else "Select a subject above to enable the Start Quiz Button"
                    }
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "START QUIZ NOW!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }

        // Custom Bottom Sheet for Leaderboard Scores
        if (showLeaderboardSheet) {
            ModalBottomSheet(
                onDismissRequest = { showLeaderboardSheet = false },
                containerColor = cardBgColor,
                dragHandle = { BottomSheetDefaults.DragHandle() },
                modifier = Modifier.fillMaxHeight(0.85f)
            ) {
                LeaderboardViewContent(
                    leaderboardScores = leaderboardScores,
                    isDarkMode = isDarkMode,
                    activeFilter = activeFilter,
                    onFilterChange = { viewModel.setLeaderboardFilter(it) },
                    onClearScores = { viewModel.clearStatsOnLeaderboard() }
                )
            }
        }
    }
}

@Composable
fun LeaderboardViewContent(
    leaderboardScores: List<LeaderboardEntry>,
    isDarkMode: Boolean,
    activeFilter: String,
    onFilterChange: (String) -> Unit,
    onClearScores: () -> Unit
) {
    val textColor = if (isDarkMode) Color.White else Color(0xFF2C3E50)
    val subTextColor = if (isDarkMode) Color(0xFFB0B0B0) else Color(0xFF7F8C8D)
    val dividerColor = if (isDarkMode) Color(0xFF333333) else Color(0xFFE2E8F0)

    val dateFormat = remember { SimpleDateFormat("dd MMM hh:mm a", Locale.getDefault()) }

    var showClearConfirmation by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp)
    ) {
        // Leaderboard Title
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "🏆",
                    fontSize = 28.sp,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Text(
                    text = "High Score Leaderboard",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
            }

            IconButton(
                onClick = { showClearConfirmation = true },
                modifier = Modifier
                    .testTag("leaderboard_clear_button")
                    .semantics { contentDescription = "Clear all leaderboard history" }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Clear scores",
                    tint = Color.Red
                )
            }
        }

        // Horizontal filter buttons
        val filterOptions = listOf("All", "Mathematics", "Natural Sciences", "English", "Social Sciences", "Technology")
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            for (option in filterOptions) {
                val isSelected = activeFilter == option
                val btnColor = if (isSelected) Color(0xFF2196F3) else if (isDarkMode) Color(0xFF2C2C2C) else Color(0xFFE0E0E0)
                val textBtnColor = if (isSelected) Color.White else textColor
                
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(btnColor)
                        .clickable { onFilterChange(option) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                        .testTag("leaderboard_filter_$option")
                        .semantics { contentDescription = "Filter leaderboard by $option" }
                ) {
                    Text(
                        text = option,
                        color = textBtnColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Leaderboard Lists
        if (leaderboardScores.isEmpty()) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "📝",
                    fontSize = 50.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "No records found yet!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = textColor
                )
                Text(
                    text = "Start a quiz to set the very first record score on the board!",
                    fontSize = 13.sp,
                    color = subTextColor,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(horizontal = 24.dp)
                        .padding(top = 4.dp)
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .testTag("leaderboard_score_list"),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                itemsIndexed(leaderboardScores) { index, entry ->
                    val rankColor = when (index) {
                        0 -> Color(0xFFFFD700) // Gold
                        1 -> Color(0xFFC0C0C0) // Silver
                        2 -> Color(0xFFCD7F32) // Bronze
                        else -> Colors.Transparent
                    }

                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (isDarkMode) Color(0xFF252525) else Color(0xFFF1F5F9)
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .semantics {
                                contentDescription = "Rank ${index + 1}: ${entry.playerName}, Score: ${entry.score} out of ${entry.totalQuestions}, Percentage: ${entry.percentage}%"
                            }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Rank Number badge
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(
                                        if (rankColor != Colors.Transparent) rankColor else subTextColor.copy(
                                            alpha = 0.2f
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = if (index < 3) "🏆" else "${index + 1}",
                                    fontSize = if (index < 3) 14.sp else 16.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (index < 3) Color.Unspecified else textColor
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            // Player and stats
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = entry.playerName,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textColor
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = entry.subjectName,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = Color(0xFF2196F3)
                                    )
                                    Text(
                                        text = dateFormat.format(Date(entry.timestamp)),
                                        fontSize = 10.sp,
                                        color = subTextColor
                                    )
                                }
                            }

                            // Score Percentage
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "${entry.percentage}%",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Black,
                                    color = if (entry.percentage >= 50) Color(0xFF4CAF50) else Color(0xFFF44336)
                                )
                                Text(
                                    text = "Score: ${entry.score}/${entry.totalQuestions}",
                                    fontSize = 11.sp,
                                    color = subTextColor
                                )
                            }
                        }
                    }
                }
            }
        }

        // Actions confirmation alert
        if (showClearConfirmation) {
            AlertDialog(
                onDismissRequest = { showClearConfirmation = false },
                title = { Text("Reset Leaderboard") },
                text = { Text("Are you absolute sure you want to delete all historical quiz scores? This cannot be undone.") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            onClearScores()
                            showClearConfirmation = false
                        }
                    ) {
                        Text("Delete", color = Color.Red)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showClearConfirmation = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}

// Quick helper to prevent type unresolved on standard Transparent color
object Colors {
    val Transparent = Color.Transparent
}
