package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import com.example.ui.theme.Bronze
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.LockedGrey
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SecondaryBackground
import com.example.ui.theme.Silver
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LeaderboardScreen(
    viewModel: MainViewModel
) {
    val profile by viewModel.userProfile.collectAsState()
    val safeProfile = profile ?: return

    val scrollState = rememberScrollState()

    // Mock league players list
    val players = listOf(
        MockPlayer(1, "Aria Vance 👑", 560, "🇺🇸", true),
        MockPlayer(2, "Kenji Sato", 490, "🇯🇵", false),
        MockPlayer(3, "Lucas Dupont", 410, "🇫🇷", false),
        MockPlayer(4, safeProfile.username + " (You)", safeProfile.xp, "🇧🇷", false, isUser = true),
        MockPlayer(5, "Sofia Rossi", 380, "🇮🇹", false),
        MockPlayer(6, "Amara Okafor", 320, "🇳🇬", false),
        MockPlayer(7, "Mateo Silva", 280, "🇦🇷", false),
        MockPlayer(8, "Ivan Petrov", 210, "🇷🇺", false),
        MockPlayer(9, "Zhang Wei", 150, "🇨🇳", false),
        MockPlayer(10, "Elena Torres", 90, "🇪🇸", false)
    ).sortedByDescending { it.xp } // Ensure dynamic sorting so user moves up when they earn XP!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .testTag("leaderboard_root")
    ) {
        // --- HEADER ---
        Text(
            text = "DIAMOND LEAGUE",
            color = AccentYellow,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Text(
            text = "Global Rankings",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // --- TOP 3 PODIUM DISPLAY ---
        val firstPlace = players.getOrNull(0)
        val secondPlace = players.getOrNull(1)
        val thirdPlace = players.getOrNull(2)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            // 2nd Place Podium
            secondPlace?.let { p ->
                PodiumColumn(
                    player = p,
                    place = 2,
                    color = Silver,
                    height = 90.dp,
                    emoji = "🥈"
                )
            }

            // 1st Place Podium (Centered, Tallest)
            firstPlace?.let { p ->
                PodiumColumn(
                    player = p,
                    place = 1,
                    color = Gold,
                    height = 120.dp,
                    emoji = "👑"
                )
            }

            // 3rd Place Podium
            thirdPlace?.let { p ->
                PodiumColumn(
                    player = p,
                    place = 3,
                    color = Bronze,
                    height = 70.dp,
                    emoji = "🥉"
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- LEAGUE PROMOTION WARNING ZONE ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0x1100E676))
                .border(1.dp, Color(0x3300E676), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Text(
                text = "⚡ TOP 3 PLAYERS move to the Legendary Grand Champions bracket in 2d 14h!",
                color = Color(0xFF00E676),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- LEADERBOARD COMPLETE LIST ---
        players.forEachIndexed { sortedIdx, player ->
            val rank = sortedIdx + 1
            val isUser = player.isUser

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isUser) AccentOrange.copy(alpha = 0.15f) else CardGlass)
                    .border(
                        1.dp,
                        if (isUser) AccentOrange else CardGlassBorder,
                        RoundedCornerShape(16.dp)
                    )
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Rank Number / Medal
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(
                                when (rank) {
                                    1 -> Gold
                                    2 -> Silver
                                    3 -> Bronze
                                    else -> LockedGrey
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "$rank",
                            color = if (rank in 1..3) Color.White else Color.Gray,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Player Name
                    Text(
                        text = player.username,
                        color = if (isUser) AccentOrange else TextPrimary,
                        fontWeight = if (isUser) FontWeight.Bold else FontWeight.Medium,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    // Country Flag
                    Text(text = player.flag, fontSize = 14.sp)
                }

                // XP Points
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${player.xp} XP",
                        color = if (isUser) AccentOrange else TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun PodiumColumn(
    player: MockPlayer,
    place: Int,
    color: Color,
    height: androidx.compose.ui.unit.Dp,
    emoji: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        // Player Avatar Initial
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(LockedGrey)
                .border(2.dp, color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = player.username.take(2).uppercase(),
                color = color,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Username
        Text(
            text = player.username.split(" ").first(),
            color = TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1
        )

        // XP
        Text(
            text = "${player.xp} XP",
            color = color,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Podium Column
        Box(
            modifier = Modifier
                .width(66.dp)
                .height(height)
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(color.copy(alpha = 0.5f), CardGlass)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 24.sp
            )
        }
    }
}

data class MockPlayer(
    val id: Int,
    val username: String,
    val xp: Int,
    val flag: String,
    val isPro: Boolean,
    val isUser: Boolean = false
)
