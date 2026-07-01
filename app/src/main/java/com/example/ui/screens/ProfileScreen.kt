package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.ui.components.GlassTextField
import androidx.compose.runtime.Composable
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
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.LockedGrey
import com.example.ui.theme.LockedText
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun ProfileScreen(
    viewModel: MainViewModel
) {
    val profile by viewModel.userProfile.collectAsState()
    val scrollState = rememberScrollState()

    val safeProfile = profile ?: return

    var isEditing by remember { mutableStateOf(false) }
    var editName by remember(safeProfile) { mutableStateOf(safeProfile.username) }
    var editLevel by remember(safeProfile) { mutableStateOf(safeProfile.currentLevel) }
    var editGoal by remember(safeProfile) { mutableStateOf(safeProfile.learningGoal) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .testTag("profile_root")
    ) {
        // --- HERO USER PROFILE HEADER ---
        if (!isEditing) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Big Avatar Orb
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(AccentOrange, AccentYellow)
                            )
                        )
                        .border(2.dp, CardGlass, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = safeProfile.username.take(2).uppercase(),
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {
                    Text(
                        text = safeProfile.username,
                        color = TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        modifier = Modifier.padding(top = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(CardGlass)
                                .border(1.dp, CardGlassBorder, RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = safeProfile.currentLevel,
                                color = AccentOrange,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(CardGlass)
                                .border(1.dp, CardGlassBorder, RoundedCornerShape(6.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "Goal: " + safeProfile.learningGoal,
                                color = AccentYellow,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Edit Profile CTA button
            Button(
                onClick = { isEditing = true },
                colors = ButtonDefaults.buttonColors(containerColor = CardGlass),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, CardGlassBorder, RoundedCornerShape(12.dp))
                    .padding(bottom = 12.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit Profile",
                        tint = AccentOrange,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "EDIT PROFILE DETAILS",
                        color = TextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }
        } else {
            // Edit Profile Form Cards
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Edit Profile Details",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    GlassTextField(
                        value = editName,
                        onValueChange = { editName = it },
                        label = "Profile Name",
                        placeholder = "E.g. Arthur Pendragon"
                    )

                    // Level Select
                    Column {
                        Text(
                            text = "Learning Level",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf("Beginner", "Intermediate", "Advanced").forEach { lvl ->
                                val isSelected = editLevel == lvl
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (isSelected) SecondaryBackground else CardGlass)
                                        .border(
                                            1.dp,
                                            if (isSelected) AccentOrange else CardGlassBorder,
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable { editLevel = lvl }
                                        .padding(vertical = 10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = lvl,
                                        color = if (isSelected) AccentOrange else TextPrimary,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Goal Select
                    Column {
                        Text(
                            text = "Learning Goal",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 6.dp)
                        )
                        val goals = listOf(
                            "Speaking",
                            "Career",
                            "Travel",
                            "Academic",
                            "Self-Improvement"
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            goals.chunked(2).forEach { rowGoals ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    rowGoals.forEach { goal ->
                                        val isSelected = editGoal.contains(goal) || editGoal == goal
                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clip(RoundedCornerShape(8.dp))
                                                .background(if (isSelected) SecondaryBackground else CardGlass)
                                                .border(
                                                    1.dp,
                                                    if (isSelected) AccentYellow else CardGlassBorder,
                                                    RoundedCornerShape(8.dp)
                                                )
                                                .clickable { editGoal = goal }
                                                .padding(vertical = 10.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = goal,
                                                color = if (isSelected) AccentYellow else TextPrimary,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                    // Handle odd elements in grid row
                                    if (rowGoals.size < 2) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { isEditing = false },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            modifier = Modifier
                                .weight(1f)
                                .border(1.dp, Color.Gray, RoundedCornerShape(8.dp))
                        ) {
                            Text("Cancel", color = TextPrimary)
                        }

                        Button(
                            onClick = {
                                viewModel.updateProfileDetails(editName, editLevel, editGoal)
                                isEditing = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentOrange),
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Save", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- STATS GRID CODES ---
        Text(
            text = "Accomplishment Metrics",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // XP
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("⚡ TOTAL XP", color = AccentOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("${safeProfile.xp} XP", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Streak
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("🔥 ACTIVE STREAK", color = AccentYellow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("${safeProfile.streak} Days", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Words learned
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("📖 WORDS VAULT", color = AccentOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("${safeProfile.totalWordsLearned}", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Completed sections count
            GlassCard(modifier = Modifier.weight(1f)) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("🎯 SECTIONS UNLOCKED", color = SuccessGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("${safeProfile.unlockedSectionIndex + 1} / 10", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- CALENDAR STREAK HEATMAP GRID ---
        Text(
            text = "Streak Activity Heatmap",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                Text(
                    text = "STREAK CONSISTENCY OVER THE LAST 35 DAYS",
                    color = TextSecondary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Render a gorgeous 5x7 grid mimicking github heatmap board
                // Safe check calendarDays from json database
                val calendarActiveDays = try {
                    val array = org.json.JSONArray(safeProfile.calendarActivityJson)
                    val list = mutableListOf<String>()
                    for (i in 0 until array.length()) {
                        list.add(array.getString(i))
                    }
                    list.toSet()
                } catch (e: Exception) {
                    emptySet()
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (week in 0 until 5) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            for (day in 0 until 7) {
                                // Simulate mock days, mark some as active
                                val isDayActive = (week == 4 && day in 3..5) || (week == 3 && day in 1..4) || (week == 2 && day == 6)

                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .background(
                                            if (isDayActive) {
                                                Brush.horizontalGradient(listOf(AccentOrange, AccentYellow))
                                            } else {
                                                Brush.linearGradient(listOf(LockedGrey, LockedGrey))
                                            }
                                        )
                                        .border(
                                            1.dp,
                                            if (isDayActive) AccentOrange else Color.Transparent,
                                            RoundedCornerShape(4.dp)
                                        )
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Less", color = TextSecondary, fontSize = 11.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(LockedGrey))
                        Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(AccentOrange.copy(alpha = 0.4f)))
                        Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(AccentOrange))
                    }
                    Text("More Active", color = TextSecondary, fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- UNLOCKED ACHIEVEMENT BADGES ---
        Text(
            text = "Achievements Wall",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            val achievements = listOf(
                BadgeItem("First Ignite", "Maintain a 3-day streak.", true, "🏆"),
                BadgeItem("Vocab Explorer", "Learn 10 essential terms.", true, "🎓"),
                BadgeItem("Speed Runner", "Earn 100 XP points.", true, "🚀"),
                BadgeItem("Diamond Challenger", "Get promoted to Diamond league.", false, "💎")
            )

            achievements.forEach { badge ->
                val badgeIcon = when (badge.emoji) {
                    "🏆" -> Icons.Default.Star
                    "🎓" -> Icons.Default.Face
                    "🚀" -> Icons.Default.PlayArrow
                    else -> Icons.Default.Info
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(if (badge.unlocked) CardGlass else Color.Transparent)
                        .border(
                            1.dp,
                            if (badge.unlocked) CardGlassBorder else Color.LightGray.copy(alpha = 0.3f),
                            RoundedCornerShape(16.dp)
                        )
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(if (badge.unlocked) AccentOrange.copy(alpha = 0.15f) else LockedGrey),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = badgeIcon,
                            contentDescription = badge.title,
                            tint = if (badge.unlocked) AccentOrange else LockedText,
                            modifier = Modifier.size(22.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Column {
                        Text(
                            text = badge.title,
                            color = if (badge.unlocked) TextPrimary else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = badge.desc,
                            color = if (badge.unlocked) TextSecondary else LockedText,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

data class BadgeItem(
    val title: String,
    val desc: String,
    val unlocked: Boolean,
    val emoji: String
)
