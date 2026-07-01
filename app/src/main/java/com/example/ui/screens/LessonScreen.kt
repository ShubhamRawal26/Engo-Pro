package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Challenge
import com.example.data.ChallengeType
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.components.OrangeGradientButton
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.LockedGrey
import com.example.ui.theme.LockedText
import com.example.ui.theme.ErrorRed

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonScreen(
    viewModel: MainViewModel,
    onBackToLearn: () -> Unit
) {
    val node by viewModel.activeNode.collectAsState()
    val challengeIdx by viewModel.currentChallengeIndex.collectAsState()
    val selectedOption by viewModel.selectedOption.collectAsState()
    val checked by viewModel.challengeChecked.collectAsState()
    val correct by viewModel.isCorrect.collectAsState()
    val assembledSentence by viewModel.assembledSentence.collectAsState()
    val matchedPairs by viewModel.matchedPairs.collectAsState()
    val matchLeft by viewModel.matchingSelectedLeft.collectAsState()
    val matchRight by viewModel.matchingSelectedRight.collectAsState()
    val lessonCompletedReward by viewModel.lessonJustCompleted.collectAsState()
    val profile by viewModel.userProfile.collectAsState()

    val safeNode = node ?: return
    val totalChallenges = safeNode.challenges.size

    // Handle celebratory completion page
    if (lessonCompletedReward != null) {
        LessonCompleteOverlay(
            xp = lessonCompletedReward?.first ?: 15,
            coins = lessonCompletedReward?.second ?: 5,
            onClose = onBackToLearn
        )
        return
    }

    val currentChallenge = safeNode.challenges.getOrNull(challengeIdx)
    if (currentChallenge == null) {
        onBackToLearn()
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .testTag("lesson_root")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 120.dp) // Space for bottom verification drawer
        ) {
            // --- TOP HEADER ROW ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Exit button
                IconButton(
                    onClick = onBackToLearn,
                    modifier = Modifier.testTag("lesson_exit")
                ) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Exit Lesson",
                        tint = TextPrimary
                    )
                }

                // Progress Bar
                val progressFraction = (challengeIdx) / totalChallenges.toFloat()
                LinearProgressIndicator(
                    progress = { progressFraction },
                    color = AccentOrange,
                    trackColor = Color(0x223A98FC),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 16.dp)
                        .height(10.dp)
                        .clip(CircleShape)
                )

                // Hearts
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = "Hearts",
                        tint = ErrorRed,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${profile?.hearts ?: 5}",
                        color = ErrorRed,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }

            // --- CHALLENGE BODY ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Topic Type Label
                Text(
                    text = currentChallenge.type.name.replace("_", " "),
                    color = AccentOrange,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Primary Question Prompt
                Text(
                    text = currentChallenge.question,
                    color = TextPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                if (currentChallenge.phoneticHint != null) {
                    Text(
                        text = currentChallenge.phoneticHint,
                        color = AccentYellow,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Light,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Render respective input UI depending on ChallengeType
                when (currentChallenge.type) {
                    ChallengeType.MULTIPLE_CHOICE, ChallengeType.RAPID_FIRE -> {
                        // Options cards
                        currentChallenge.options.forEach { option ->
                            val isSelected = selectedOption == option
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(if (isSelected) Color(0x33FF7A00) else CardGlass)
                                    .border(
                                        1.dp,
                                        if (isSelected) AccentOrange else CardGlassBorder,
                                        RoundedCornerShape(16.dp)
                                    )
                                    .clickable(enabled = !checked) { viewModel.selectOption(option) }
                                    .padding(18.dp)
                            ) {
                                Text(
                                    text = option,
                                    color = if (isSelected) Color.White else TextPrimary,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    ChallengeType.FILL_IN_BLANK -> {
                        // Choice grid
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            currentChallenge.options.forEach { option ->
                                val isSelected = selectedOption == option
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 6.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSelected) AccentOrange else CardGlass)
                                        .border(1.dp, CardGlassBorder, RoundedCornerShape(12.dp))
                                        .clickable(enabled = !checked) { viewModel.selectOption(option) }
                                        .padding(horizontal = 18.dp, vertical = 12.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = if (isSelected) Color.White else TextPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                }
                            }
                        }
                    }

                    ChallengeType.SENTENCE_BUILDER -> {
                        // Display Assembled Sentence Box
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(CardGlass)
                                .border(1.dp, CardGlassBorder, RoundedCornerShape(16.dp))
                                .padding(12.dp)
                        ) {
                            if (assembledSentence.isEmpty()) {
                                Text(
                                    "Click words below to arrange here...",
                                    color = TextSecondary,
                                    fontSize = 13.sp,
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            } else {
                                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    assembledSentence.forEach { word ->
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(AccentOrange.copy(alpha = 0.2f))
                                                .border(1.dp, AccentOrange, RoundedCornerShape(8.dp))
                                                .clickable(enabled = !checked) { viewModel.removeWordFromSentence(word) }
                                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                        ) {
                                            Text(word, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // Word options bank
                        FlowRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            currentChallenge.options.forEach { option ->
                                val isUsed = assembledSentence.contains(option)
                                Box(
                                    modifier = Modifier
                                        .padding(horizontal = 4.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isUsed) LockedGrey else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isUsed) Color.Transparent else CardGlassBorder,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable(enabled = !isUsed && !checked) { viewModel.addWordToSentence(option) }
                                        .padding(horizontal = 16.dp, vertical = 10.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = if (isUsed) LockedText else TextPrimary,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }

                    ChallengeType.SPEAK_AI -> {
                        // Glowing Mic Sphere
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = currentChallenge.prompt ?: "Say the sentence aloud.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 24.dp)
                            )

                            Box(
                                modifier = Modifier
                                    .size(90.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            colors = listOf(AccentOrange, AccentOrange.copy(alpha = 0.4f))
                                        )
                                    )
                                    .border(2.dp, Color.White, CircleShape)
                                    .clickable(enabled = !checked) {
                                        viewModel.selectOption("Spoke")
                                        viewModel.checkAnswer()
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🎙️", fontSize = 38.sp)
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Text(
                                text = "TAP MICROPHONE TO RECOGNIZE",
                                color = AccentYellow,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                        }
                    }

                    ChallengeType.WORD_MATCH -> {
                        // Two columns side by side
                        val leftKeys = currentChallenge.matchPairs.keys.toList()
                        val rightValues = currentChallenge.matchPairs.values.shuffled() // Shuffle right list for gameplay

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            // Left column
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                leftKeys.forEach { key ->
                                    val isMatched = matchedPairs.containsKey(key)
                                    val isSelected = matchLeft == key
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                if (isMatched) SuccessGreen.copy(alpha = 0.15f)
                                                else if (isSelected) AccentOrange.copy(alpha = 0.15f)
                                                else CardGlass
                                            )
                                            .border(
                                                1.dp,
                                                if (isMatched) SuccessGreen
                                                else if (isSelected) AccentOrange
                                                else CardGlassBorder,
                                                RoundedCornerShape(12.dp)
                                            )
                                            .clickable(enabled = !isMatched && !checked) { viewModel.onMatchSelectLeft(key) }
                                            .padding(14.dp)
                                    ) {
                                        Text(key, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    }
                                }
                            }

                            // Right column
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                rightValues.forEach { valStr ->
                                    val isMatched = matchedPairs.values.contains(valStr)
                                    val isSelected = matchRight == valStr
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                if (isMatched) SuccessGreen.copy(alpha = 0.15f)
                                                else if (isSelected) AccentOrange.copy(alpha = 0.15f)
                                                else CardGlass
                                            )
                                            .border(
                                                1.dp,
                                                if (isMatched) SuccessGreen
                                                else if (isSelected) AccentOrange
                                                else CardGlassBorder,
                                                RoundedCornerShape(12.dp)
                                            )
                                            .clickable(enabled = !isMatched && !checked) { viewModel.onMatchSelectRight(valStr) }
                                            .padding(14.dp)
                                    ) {
                                        Text(valStr, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                    }
                                }
                            }
                        }
                    }

                    ChallengeType.STORY_MODE -> {
                        // Conversation flow
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            currentChallenge.storyLines.forEach { line ->
                                val isUser = line.isUserTurn
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(
                                                RoundedCornerShape(
                                                    topStart = 16.dp,
                                                    topEnd = 16.dp,
                                                    bottomStart = if (isUser) 16.dp else 4.dp,
                                                    bottomEnd = if (isUser) 4.dp else 16.dp
                                                )
                                            )
                                            .background(if (isUser) AccentOrange.copy(alpha = 0.15f) else CardGlass)
                                            .border(
                                                1.dp,
                                                if (isUser) AccentOrange else CardGlassBorder,
                                                RoundedCornerShape(
                                                    topStart = 16.dp,
                                                    topEnd = 16.dp,
                                                    bottomStart = if (isUser) 16.dp else 4.dp,
                                                    bottomEnd = if (isUser) 4.dp else 16.dp
                                                )
                                            )
                                            .padding(12.dp)
                                            .widthIn(max = 240.dp)
                                    ) {
                                        Column {
                                            Text(
                                                text = line.character.uppercase(),
                                                color = if (isUser) AccentOrange else TextPrimary,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                text = line.text,
                                                color = TextPrimary,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Medium,
                                                modifier = Modifier.padding(top = 2.dp)
                                            )
                                            Text(
                                                text = line.translation,
                                                color = TextSecondary,
                                                fontSize = 11.sp,
                                                modifier = Modifier.padding(top = 2.dp)
                                            )
                                        }
                                    }
                                }
                            }

                            // Automatically passes for prototype demo!
                            LaunchedEffect(Unit) {
                                viewModel.selectOption("DialogueComplete")
                                viewModel.checkAnswer()
                            }
                        }
                    }
                }
            }
        }

        // --- BOTTOM DRAWER PANEL (VERIFICATION & NEXT STEPS) ---
        AnimatedVisibility(
            visible = true,
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (checked) {
                            if (correct) Color(0xFFE8F5E9) else Color(0xFFFFEBEE)
                        } else {
                            CardGlass
                        }
                    )
                    .border(1.dp, CardGlassBorder, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .padding(24.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (checked) {
                        // Feedback text (Correct / Wrong)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (correct) "🎉 Excellent work! Correct!" else "⚠️ Correct answer is:",
                                color = if (correct) SuccessGreen else ErrorRed,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        if (!correct) {
                            Text(
                                text = currentChallenge.correctAnswer,
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { viewModel.nextChallenge() },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (correct) SuccessGreen else ErrorRed,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("lesson_next_challenge")
                        ) {
                            Text("CONTINUE", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
                        }
                    } else {
                        // Unchecked verify button
                        val isInputEnabled = when (currentChallenge.type) {
                            ChallengeType.MULTIPLE_CHOICE, ChallengeType.FILL_IN_BLANK -> selectedOption != null
                            ChallengeType.SENTENCE_BUILDER -> assembledSentence.isNotEmpty()
                            ChallengeType.WORD_MATCH -> true
                            ChallengeType.SPEAK_AI -> true
                            ChallengeType.STORY_MODE -> true
                            ChallengeType.RAPID_FIRE -> selectedOption != null
                        }

                        Button(
                            onClick = { viewModel.checkAnswer() },
                            enabled = isInputEnabled,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AccentOrange,
                                disabledContainerColor = Color(0xFFE5E7EB)
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("lesson_verify")
                        ) {
                            Text(
                                "VERIFY ANSWER",
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = if (isInputEnabled) Color.White else Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LessonCompleteOverlay(
    xp: Int,
    coins: Int,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Glowing gold circle
        Box(
            modifier = Modifier
                .size(130.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Gold.copy(alpha = 0.3f), Color.Transparent)
                    )
                )
                .border(2.dp, Gold, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = "Trophy",
                tint = Gold,
                modifier = Modifier.size(64.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Lesson Perfected!",
            color = TextPrimary,
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center
        )

        Text(
            text = "You are taking magnificent steps towards high English fluency. Keep it up!",
            color = TextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 8.dp, bottom = 32.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // XP Card
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("XP EARNED", color = AccentOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("+$xp XP", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Coins Card
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("REWARDS", color = AccentYellow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("+$coins Coins", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        OrangeGradientButton(
            onClick = onClose,
            text = "CONTINUE ROADMAP",
            modifier = Modifier
                .fillMaxWidth()
                .testTag("lesson_completed_dismiss")
        )
    }
}
