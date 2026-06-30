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
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun SplashAndOnboardingScreen(
    viewModel: MainViewModel,
    onOnboardingComplete: () -> Unit
) {
    var step by remember { mutableIntStateOf(0) } // 0 = Splash, 1 = Welcome, 2 = Choose Level, 3 = Goal, 4 = Time, 5 = Profile Name

    val onboardingName by viewModel.onboardingName.collectAsState()
    val onboardingLevel by viewModel.onboardingLevel.collectAsState()
    val onboardingGoal by viewModel.onboardingGoal.collectAsState()
    val onboardingDailyReminder by viewModel.onboardingDailyReminder.collectAsState()

    // Splash screen delay
    LaunchedEffect(Unit) {
        if (step == 0) {
            delay(2200) // Beautiful 2.2 second premium loader
            step = 1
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
                // FluentX Glowing Orange/Yellow Orb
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
                    color = Color.White,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )

                Text(
                    text = "THE ZENITH OF ENGLISH FLUENCY",
                    color = AccentOrange,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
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
        if (step in 2..5) {
            IconButton(
                onClick = { step-- },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .testTag("onboarding_back")
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White
                )
            }
        }

        // Onboarding Pages (Steps 1 to 5)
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
                            // Welcome Onboarding
                            Text(
                                text = "Welcome to FluentX",
                                color = Color.White,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "A luxurious, gamified pathway designed exclusively to elevate your English vocabulary, grammar, and pronunciation to native-level perfection.",
                                color = TextSecondary,
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                            Spacer(modifier = Modifier.height(32.dp))
                            GlassCard(modifier = Modifier.fillMaxWidth()) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "⚡ ADDICTIVE PROGRESSION",
                                        color = AccentOrange,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "Earn XP, preserve your Daily Streak, and compete in the legendary Diamond League.",
                                        color = TextSecondary,
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }

                        2 -> {
                            // Choose Level
                            Text(
                                text = "Your Current Level",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "We will tailor lessons to your exact language stage.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                            )

                            val levels = listOf("Beginner", "Intermediate", "Advanced")
                            levels.forEach { lvl ->
                                val isSelected = onboardingLevel == lvl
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
                                        .clickable { viewModel.onboardingLevel.value = lvl }
                                        .padding(20.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = lvl,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 18.sp
                                            )
                                            val desc = when (lvl) {
                                                "Beginner" -> "Essential grammar, letters & everyday vocabulary"
                                                "Intermediate" -> "Fluid daily conversational structures & tenses"
                                                "Advanced" -> "Business English, idioms & native audio mastery"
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

                        3 -> {
                            // Choose Goal
                            Text(
                                text = "What's Your Goal?",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Help us personalize your study materials.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                            )

                            val goals = listOf("Speaking", "Travel", "Business", "Interview", "Conversation")
                            goals.forEach { goal ->
                                val isSelected = onboardingGoal == goal
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 6.dp)
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(if (isSelected) Color(0x33FF7A00) else CardGlass)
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
                                            color = Color.White,
                                            fontWeight = FontWeight.SemiBold,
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

                        4 -> {
                            // Set Daily Reminder
                            Text(
                                text = "Set Daily Goal & Reminder",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Consistency is the key to speech perfection.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                            )

                            val reminders = listOf("08:00 AM" to "Morning Quick Review", "12:00 PM" to "Midday Spark", "08:00 PM" to "Evening Deep Focus")
                            reminders.forEach { (time, label) ->
                                val isSelected = onboardingDailyReminder == time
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
                                        .clickable { viewModel.onboardingDailyReminder.value = time }
                                        .padding(18.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = time,
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 20.sp
                                            )
                                            Text(
                                                text = label,
                                                color = TextSecondary,
                                                fontSize = 12.sp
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

                        5 -> {
                            // Create Profile
                            Text(
                                text = "Unlock Your Pathway",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Enter your name to initiate English learning game.",
                                color = TextSecondary,
                                fontSize = 14.sp,
                                modifier = Modifier.padding(top = 4.dp, bottom = 32.dp)
                            )

                            GlassTextField(
                                value = onboardingName,
                                onValueChange = { viewModel.onboardingName.value = it },
                                label = "Your Name",
                                placeholder = "E.g. Arthur Pendragon",
                                modifier = Modifier.testTag("onboarding_name_input")
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            Text(
                                text = "By proceeding, you unlock unlimited Offline Practice Mode and Guest Session. Welcome to luxury gamified education.",
                                color = Color.Gray,
                                fontSize = 11.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }

                // CTA Orange/Yellow Gradient Button
                OrangeGradientButton(
                    onClick = {
                        if (step == 5) {
                            viewModel.finishOnboarding()
                            onOnboardingComplete()
                        } else {
                            step++
                        }
                    },
                    text = if (step == 1) "GET STARTED" else if (step == 5) "CREATE PROFILE" else "CONTINUE",
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .testTag("onboarding_continue")
                )
            }
        }
    }
}
