package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.components.OrangeGradientButton
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.LockedGrey
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    onLogout: () -> Unit
) {
    val scrollState = rememberScrollState()

    val soundsEnabled by viewModel.settingSoundEffects.collectAsState()
    val hapticEnabled by viewModel.settingHapticFeedback.collectAsState()
    val speechSpeed by viewModel.settingSpeechSpeed.collectAsState()
    val textSize by viewModel.settingTextSize.collectAsState()

    var feedbackText by remember { mutableStateOf("") }
    var feedbackSubmitted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .testTag("settings_root")
    ) {
        // --- HEADER ---
        Text(
            text = "SYSTEM CONFIGURATION",
            color = AccentOrange,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Text(
            text = "FluentX Settings",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // --- AUDIO & HAPTIC PREFERENCES ---
        Text(
            text = "Audio & Interaction",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Sound Effects Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Sound Effects", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Text("Correct/Incorrect audio cues", color = TextSecondary, fontSize = 11.sp)
                    }
                    Switch(
                        checked = soundsEnabled,
                        onCheckedChange = { viewModel.settingSoundEffects.value = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = AccentOrange
                        )
                    )
                }

                // Haptic Feedback Toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Haptic Vibration", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        Text("Tactile response on click", color = TextSecondary, fontSize = 11.sp)
                    }
                    Switch(
                        checked = hapticEnabled,
                        onCheckedChange = { viewModel.settingHapticFeedback.value = it },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = AccentOrange
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- ACCESSIBILITY & SPEED CODES ---
        Text(
            text = "Speech & Accessibility",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // Speech Speed Selector
                Column {
                    Text("AI Tutor Speed", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("Controls spoken sentence pacing", color = TextSecondary, fontSize = 11.sp, modifier = Modifier.padding(bottom = 8.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(LockedGrey)
                            .padding(2.dp)
                    ) {
                        listOf("Slow", "Normal", "Fast").forEach { speed ->
                            val isSelected = speechSpeed == speed
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isSelected) AccentOrange else Color.Transparent)
                                    .clickable { viewModel.settingSpeechSpeed.value = speed }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = speed,
                                    color = if (isSelected) Color.White else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }

                // Text Size Selector
                Column {
                    Text("Interface Font Size", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    Text("Scales application reading layout", color = TextSecondary, fontSize = 11.sp, modifier = Modifier.padding(bottom = 8.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(LockedGrey)
                            .padding(2.dp)
                    ) {
                        listOf("Small", "Medium", "Large").forEach { size ->
                            val isSelected = textSize == size
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isSelected) AccentOrange else Color.Transparent)
                                    .clickable { viewModel.settingTextSize.value = size }
                                    .padding(vertical = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = size,
                                    color = if (isSelected) Color.White else TextSecondary,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // --- SUBMIT FEEDBACK REPORT PANEL ---
        Text(
            text = "Anonymous Feedback",
            color = TextPrimary,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        GlassCard(modifier = Modifier.fillMaxWidth()) {
            Column {
                Text(
                    text = "TELL US HOW TO IMPROVE FLUENTX",
                    color = TextSecondary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                TextField(
                    value = feedbackText,
                    onValueChange = { feedbackText = it },
                    placeholder = { Text("E.g. add more phrasal verbs challenges...", color = Color.Gray, fontSize = 13.sp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = CardGlass,
                        unfocusedContainerColor = CardGlass,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (feedbackSubmitted) {
                    Text("Thank you! Feedback received safely.", color = SuccessGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                } else {
                    OrangeGradientButton(
                        onClick = {
                            feedbackSubmitted = true
                            feedbackText = ""
                        },
                        text = "SUBMIT SUGGESTION",
                        enabled = feedbackText.isNotBlank()
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- DANGER RESET SYSTEM BUTTON ---
        Button(
            onClick = onLogout,
            colors = ButtonDefaults.buttonColors(
                containerColor = ErrorRed
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .testTag("reset_progress_button")
        ) {
            Text("RESET ALL PROGRESS & LOGOUT", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}
