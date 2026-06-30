package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CourseData
import com.example.ui.MainViewModel
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LeaderboardScreen
import com.example.ui.screens.LearningPathScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashAndOnboardingScreen
import com.example.ui.screens.TutorScreen
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

enum class AppNavigationState {
    ONBOARDING,
    MAIN,
    ACTIVE_LESSON,
    SETTINGS
}

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val profile by viewModel.userProfile.collectAsState()

                // If user profile does not exist yet (or username is FluentX Guest and they reset), show onboarding
                var appState by remember { mutableStateOf(AppNavigationState.ONBOARDING) }

                LaunchedEffect(profile) {
                    if (profile != null) {
                        appState = AppNavigationState.MAIN
                    } else {
                        appState = AppNavigationState.ONBOARDING
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(PrimaryBackground)
                ) {
                    AnimatedContent(
                        targetState = appState,
                        transitionSpec = {
                            fadeIn().togetherWith(fadeOut())
                        },
                        label = "app_navigation_transition"
                    ) { targetState ->
                        when (targetState) {
                            AppNavigationState.ONBOARDING -> {
                                SplashAndOnboardingScreen(
                                    viewModel = viewModel,
                                    onOnboardingComplete = {
                                        appState = AppNavigationState.MAIN
                                    }
                                )
                            }

                            AppNavigationState.ACTIVE_LESSON -> {
                                LessonScreen(
                                    viewModel = viewModel,
                                    onBackToLearn = {
                                        appState = AppNavigationState.MAIN
                                    }
                                )
                            }

                            AppNavigationState.SETTINGS -> {
                                Column(modifier = Modifier.fillMaxSize()) {
                                    // Header with Back trigger
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(CardGlass)
                                            .statusBarsPadding()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "← Back to Profile",
                                            color = AccentOrange,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            modifier = Modifier.clickable { appState = AppNavigationState.MAIN }
                                        )
                                    }

                                    SettingsScreen(
                                        viewModel = viewModel,
                                        onLogout = {
                                            // Reset progress simulation
                                            appState = AppNavigationState.ONBOARDING
                                            viewModel.onboardingName.value = ""
                                        }
                                    )
                                }
                            }

                            AppNavigationState.MAIN -> {
                                MainContainer(
                                    viewModel = viewModel,
                                    onStartLesson = { node ->
                                        viewModel.startLesson(node)
                                        appState = AppNavigationState.ACTIVE_LESSON
                                    },
                                    onOpenSettings = {
                                        appState = AppNavigationState.SETTINGS
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainContainer(
    viewModel: MainViewModel,
    onStartLesson: (com.example.data.CourseNode) -> Unit,
    onOpenSettings: () -> Unit
) {
    var activeTab by remember { mutableStateOf("HOME") } // HOME, LEARN, TUTOR, LEADERBOARD, PROFILE, PRACTICE

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = PrimaryBackground,
        bottomBar = {
            // High-fidelity dynamic glassmorphism bottom navbar
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(CardGlass)
                        .border(1.dp, CardGlassBorder, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val navItems = listOf(
                        Triple("HOME", Icons.Default.Home, "Home"),
                        Triple("LEARN", Icons.Default.PlayArrow, "Learn"),
                        Triple("QUICK_PRACTICE", Icons.Default.Refresh, "Quick"), // Floating Center
                        Triple("PRACTICE", Icons.Default.Star, "Practice"),
                        Triple("TUTOR", Icons.Default.Person, "AI Tutor")
                    )

                    navItems.forEach { (tabId, icon, label) ->
                        if (tabId == "QUICK_PRACTICE") {
                            // High-end Glowing floating center trigger
                            Box(
                                modifier = Modifier
                                    .size(54.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(
                                            listOf(AccentOrange, AccentYellow)
                                        )
                                    )
                                    .clickable {
                                        // Instantly start Alphabet Basics Lesson (addictive gamified play)
                                        onStartLesson(CourseData.sections[0].nodes[0])
                                    }
                                    .testTag("floating_quick_practice"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.PlayArrow,
                                    contentDescription = "Quick Start",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        } else {
                            val isActive = activeTab == tabId
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { activeTab = tabId }
                                    .padding(vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = label,
                                    tint = if (isActive) AccentOrange else Color.Gray,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = label,
                                    color = if (isActive) AccentOrange else Color.Gray,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
        ) {
            AnimatedContent(
                targetState = activeTab,
                transitionSpec = { fadeIn().togetherWith(fadeOut()) },
                label = "bottom_tab_transition"
            ) { targetTab ->
                when (targetTab) {
                    "HOME" -> {
                        DashboardScreen(
                            viewModel = viewModel,
                            onNavigateToLearn = { activeTab = "LEARN" },
                            onNavigateToTutor = { activeTab = "TUTOR" },
                            onStartLesson = onStartLesson
                        )
                    }

                    "LEARN" -> {
                        LearningPathScreen(
                            viewModel = viewModel,
                            onStartLesson = onStartLesson
                        )
                    }

                    "PRACTICE" -> {
                        PracticeScreen(
                            viewModel = viewModel
                        )
                    }

                    "TUTOR" -> {
                        TutorScreen(
                            viewModel = viewModel
                        )
                    }

                    "PROFILE" -> {
                        // We will render profile with a beautiful Settings button
                        Column(modifier = Modifier.fillMaxSize()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                IconButton(onClick = onOpenSettings) {
                                    Icon(
                                        imageVector = Icons.Default.Settings,
                                        contentDescription = "Settings",
                                        tint = TextPrimary
                                    )
                                }
                            }
                            ProfileScreen(viewModel = viewModel)
                        }
                    }
                }
            }

            // Top-right header floating league switch shortcut on HOME page
            if (activeTab == "HOME") {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardGlass)
                        .border(1.dp, CardGlassBorder, RoundedCornerShape(12.dp))
                        .clickable { activeTab = "PROFILE" }
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "League",
                            tint = Gold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("LEAGUE", color = AccentOrange, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
