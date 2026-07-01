package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassTextField
import com.example.ui.components.OrangeGradientButton
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashAndOnboardingScreen(
    viewModel: MainViewModel,
    onOnboardingComplete: () -> Unit
) {
    // 0 = Splash
    // 1 = Name/Welcome
    // 2 = Goal (Why are you learning English?)
    // 3 = Level Select
    // 4 = Placement Test Welcome
    // 5 = Placement Q1
    // 6 = Placement Q2
    // 7 = Placement Q3
    // 8 = Time Dedication
    // 9 = Plan Generation
    var step by remember { mutableIntStateOf(0) }

    val onboardingName by viewModel.onboardingName.collectAsState()
    val onboardingLevel by viewModel.onboardingLevel.collectAsState()
    val onboardingGoal by viewModel.onboardingGoal.collectAsState()

    // Placement test answers
    var q1Answer by remember { mutableStateOf<String?>(null) }
    var q2Answer by remember { mutableStateOf<String?>(null) }
    var q3Answer by remember { mutableStateOf<String?>(null) }

    // Dedicate time commitment
    var selectedTimeCommitment by remember { mutableStateOf("15 mins / day") }

    // Loading plan simulations
    var planProgress by remember { mutableStateOf(0f) }
    var planStatusText by remember { mutableStateOf("Analyzing your answers...") }

    // Splash screen delay
    LaunchedEffect(Unit) {
        if (step == 0) {
            delay(2200)
            step = 1
        }
    }

    // Recommended level computation based on test score
    val testScore = listOf(
        q1Answer == "goes",
        q2Answer == "Receive",
        q3Answer == "for"
    ).count { it }

    val recommendedLevel = when (testScore) {
        3 -> "Advanced"
        2 -> "Intermediate"
        else -> "Beginner"
    }

    // Progress simulations for the last step
    LaunchedEffect(step) {
        if (step == 9) {
            planProgress = 0.1f
            planStatusText = "Analyzing test results..."
            delay(1000)
            planProgress = 0.4f
            planStatusText = "Determined Recommended Level: $recommendedLevel"
            delay(1200)
            planProgress = 0.7f
            planStatusText = "Structuring dynamic grammar exercises..."
            delay(1000)
            planProgress = 1.0f
            planStatusText = "Personalized learning plan is ready!"
            // Automatically set level to the recommended placement level
            viewModel.onboardingLevel.value = recommendedLevel
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .padding(24.dp)
    ) {
        // Step 0: Splash Screen
        AnimatedVisibility(
            visible = step == 0,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // FluentX Glowing Blue Orb
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                colors = listOf(AccentOrange, Color.Transparent)
                            )
                        )
                        .border(
                            2.dp,
                            Brush.linearGradient(listOf(AccentOrange, AccentYellow)),
                            CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "FX",
                        color = Color.White,
                        fontSize = 44.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "FluentX",
                    color = TextPrimary,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )

                Text(
                    text = "THE ZENITH OF ENGLISH FLUENCY",
                    color = AccentOrange,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Spacer(modifier = Modifier.height(48.dp))

                CircularProgressIndicator(
                    color = AccentOrange,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        // Onboarding Navigation Back Button
        if (step in 2..8) {
            IconButton(
                onClick = { step-- },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .testTag("onboarding_back")
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
        }

        // Onboarding Pages
        AnimatedVisibility(
            visible = step > 0,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header spacing to align below Back Button if present
                Spacer(modifier = Modifier.height(48.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    when (step) {
                        1 -> {
                            // Name input welcome
                            Text(
                                text = "What is your name?",
                                color = TextPrimary,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Welcome to FluentX. Let's begin your personalized English learning path. What should we call you?",
                                color = TextSecondary,
                                fontSize = 15.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            Spacer(modifier = Modifier.height(32.dp))

                            GlassTextField(
                                value = onboardingName,
                                onValueChange = { viewModel.onboardingName.value = it },
                                label = "Your Name",
                                placeholder = "E.g. Arthur Pendragon",
                                modifier = Modifier.testTag("onboarding_name_input")
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                text = "By proceeding, you unlock dynamic customized lessons and premium AI Grammar coaching tools.",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 24.dp)
                            )
                        }

                        2 -> {
                            // "Why are you learning English?"
                            Text(
                                text = "Why are you learning English?",
                                color = TextPrimary,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "This helps us select the most relevant vocabulary and conversations.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp),
                                textAlign = TextAlign.Center
                            )

                            val goals = listOf(
                                "Career & Business Advancement",
                                "Travel & Exploring the World",
                                "Academic Studies & Exams",
                                "Conversing with Friends & Family",
                                "Self-Improvement & Brain Training"
                            )
                            goals.forEach { goal ->
                                val isSelected = onboardingGoal == goal
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(16.dp)
                                        )
                                        .clickable { viewModel.onboardingGoal.value = goal }
                                        .padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = goal,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 15.sp
                                        )
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = AccentOrange
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        3 -> {
                            // "What is your level?"
                            Text(
                                text = "What is your level?",
                                color = TextPrimary,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Choose your self-assessment, or confirm with our test next.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp),
                                textAlign = TextAlign.Center
                            )

                            val levels = listOf("Beginner", "Intermediate", "Advanced")
                            levels.forEach { lvl ->
                                val isSelected = onboardingLevel == lvl
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(16.dp)
                                        )
                                        .clickable { viewModel.onboardingLevel.value = lvl }
                                        .padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = lvl,
                                                color = TextPrimary,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 17.sp
                                            )
                                            val desc = when (lvl) {
                                                "Beginner" -> "Essential grammar, simple phrases & daily basic vocabulary"
                                                "Intermediate" -> "Fluent conversations, sentence building & common tenses"
                                                "Advanced" -> "Complex business speech, slang, tenses & audio mastery"
                                                else -> ""
                                            }
                                            Text(
                                                text = desc,
                                                color = TextSecondary,
                                                fontSize = 12.sp,
                                                modifier = Modifier.padding(top = 4.dp)
                                            )
                                        }
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = AccentOrange
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        4 -> {
                            // "Let's test your level with a short test."
                            Text(
                                text = "Let's test your level with a short test.",
                                color = TextPrimary,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Based on that, we will create personalized learning plans.",
                                color = TextSecondary,
                                fontSize = 15.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                            Spacer(modifier = Modifier.height(32.dp))

                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "⏱️ QUICK PLACEMENT TEST",
                                        color = AccentOrange,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        letterSpacing = 1.sp
                                    )
                                    Spacer(modifier = Modifier.height(16.dp))
                                    Text(
                                        text = "• 3 bite-sized multiple-choice questions\n" +
                                                "• Gauges grammar and structure\n" +
                                                "• Instantly customizes lesson pathways",
                                        color = TextPrimary,
                                        fontSize = 14.sp,
                                        lineHeight = 24.sp
                                    )
                                }
                            }
                        }

                        5 -> {
                            // Placement Test Question 1
                            Text(
                                text = "Placement Test: Q1 of 3",
                                color = AccentOrange,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Complete the sentence:\n\"She _______ to school every day.\"",
                                color = TextPrimary,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(24.dp))

                            val options = listOf("go", "goes", "going", "gone")
                            options.forEach { option ->
                                val isSelected = q1Answer == option
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { q1Answer = option }
                                        .padding(16.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 16.sp,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        6 -> {
                            // Placement Test Question 2
                            Text(
                                text = "Placement Test: Q2 of 3",
                                color = AccentOrange,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Which spelling is correct?",
                                color = TextPrimary,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(24.dp))

                            val options = listOf("Receve", "Receive", "Recieve", "Receeve")
                            options.forEach { option ->
                                val isSelected = q2Answer == option
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { q2Answer = option }
                                        .padding(16.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 16.sp,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        7 -> {
                            // Placement Test Question 3
                            Text(
                                text = "Placement Test: Q3 of 3",
                                color = AccentOrange,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Complete the sentence:\n\"I have been living here _______ five years.\"",
                                color = TextPrimary,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(24.dp))

                            val options = listOf("since", "for", "during", "at")
                            options.forEach { option ->
                                val isSelected = q3Answer == option
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable { q3Answer = option }
                                        .padding(16.dp)
                                ) {
                                    Text(
                                        text = option,
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Medium,
                                        fontSize = 16.sp,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        8 -> {
                            // "How much time are you willing to dedicate?"
                            Text(
                                text = "How much time are you willing to dedicate?",
                                color = TextPrimary,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Pick a comfortable learning rhythm. You can change this at any time.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp),
                                textAlign = TextAlign.Center
                            )

                            val commitments = listOf(
                                "Casual: 5 mins / day",
                                "Regular: 15 mins / day",
                                "Serious: 30 mins / day",
                                "Intense: 60 mins / day"
                            )
                            commitments.forEach { time ->
                                val isSelected = selectedTimeCommitment == time
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 8.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(16.dp)
                                        )
                                        .clickable { selectedTimeCommitment = time }
                                        .padding(18.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = time,
                                            color = TextPrimary,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp
                                        )
                                        if (isSelected) {
                                            Icon(
                                                imageVector = Icons.Default.Check,
                                                contentDescription = "Selected",
                                                tint = AccentOrange
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        9 -> {
                            // Personalized plan simulation
                            Text(
                                text = "Creating Personalized Learning Plans",
                                color = TextPrimary,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Based on that, we will create personalized learning plans.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 32.dp),
                                textAlign = TextAlign.Center
                            )

                            CircularProgressIndicator(
                                progress = { planProgress },
                                color = AccentOrange,
                                strokeWidth = 6.dp,
                                modifier = Modifier.size(80.dp)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            Text(
                                text = planStatusText,
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Plan checklist details
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Checked",
                                            tint = if (planProgress >= 0.1f) SuccessGreen else Color.LightGray,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Analyzing placement response profiles...", color = TextSecondary, fontSize = 13.sp)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Checked",
                                            tint = if (planProgress >= 0.4f) SuccessGreen else Color.LightGray,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Calculated Best Level: $recommendedLevel", color = TextSecondary, fontSize = 13.sp)
                                    }
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Check,
                                            contentDescription = "Checked",
                                            tint = if (planProgress >= 0.7f) SuccessGreen else Color.LightGray,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text("Compiling vocabulary & Elara tutor coach rules...", color = TextSecondary, fontSize = 13.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                // CTA Orange/Yellow Gradient Button (rebranded as glowing Blue gradient)
                val ctaEnabled = when (step) {
                    1 -> onboardingName.isNotBlank()
                    5 -> q1Answer != null
                    6 -> q2Answer != null
                    7 -> q3Answer != null
                    9 -> planProgress >= 1.0f
                    else -> true
                }

                if (step == 1) {
                    androidx.compose.material3.TextButton(
                        onClick = {
                            viewModel.onboardingName.value = "FluentX Learner"
                            viewModel.finishOnboarding()
                            onOnboardingComplete()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .testTag("skip_onboarding_button")
                    ) {
                        Text(
                            text = "Skip and Start Learning",
                            color = AccentOrange,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    }
                }

                OrangeGradientButton(
                    onClick = {
                        if (step == 9) {
                            viewModel.finishOnboarding()
                            onOnboardingComplete()
                        } else {
                            step++
                        }
                    },
                    text = if (step == 1) "GET STARTED" else if (step == 4) "START SHORT TEST" else if (step == 9) "LAUNCH MY PATHWAY" else "CONTINUE",
                    enabled = ctaEnabled,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .testTag("onboarding_continue")
                )
            }
        }
    }
}
