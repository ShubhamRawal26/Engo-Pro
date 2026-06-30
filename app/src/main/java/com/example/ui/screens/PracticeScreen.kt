package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.VocabularyWord
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.components.GlassTextField
import com.example.ui.components.OrangeGradientButton
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeScreen(
    viewModel: MainViewModel
) {
    val words by viewModel.allVocabulary.collectAsState()
    val checkResult by viewModel.grammarCheckResult.collectAsState()
    val checking by viewModel.checkingGrammar.collectAsState()

    var activeTab by remember { mutableStateOf("AI_GRAMMAR") } // AI_GRAMMAR, DICTIONARY, ADD_WORD
    val scrollState = rememberScrollState()

    // Input state for grammar coach
    var grammarInput by remember { mutableStateOf("") }

    // Inputs for Add Custom Word
    var addWord by remember { mutableStateOf("") }
    var addMeaning by remember { mutableStateOf("") }
    var addPhonetic by remember { mutableStateOf("") }
    var addSentence by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
            .testTag("practice_root")
    ) {
        // --- SCREEN HEADER ---
        Text(
            text = "PRACTICE ENGINE",
            color = AccentOrange,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Text(
            text = "Bite-Sized Exercises",
            color = TextPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // --- SUB TABS ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(CardGlass)
                .border(1.dp, CardGlassBorder, RoundedCornerShape(12.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val tabs = listOf("AI_GRAMMAR" to "AI Coach", "DICTIONARY" to "Favorites", "ADD_WORD" to "Custom Word")
            tabs.forEach { (key, title) ->
                val isActive = activeTab == key
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isActive) AccentOrange else Color.Transparent)
                        .clickable { activeTab = key }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = title,
                        color = if (isActive) Color.White else TextSecondary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        when (activeTab) {
            "AI_GRAMMAR" -> {
                // --- AI GRAMMAR COACH INTERFACE ---
                Text(
                    text = "Elara Grammar Checker",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Type any sentence in English. Our AI engine will analyze it for any errors, offer full corrections, and explain grammatical rules.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                )

                // Input box
                TextField(
                    value = grammarInput,
                    onValueChange = { grammarInput = it },
                    placeholder = { Text("Write e.g. 'He do not speaks English very well.'", color = Color.Gray, fontSize = 14.sp) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .border(1.dp, CardGlassBorder, RoundedCornerShape(16.dp))
                        .testTag("grammar_input_field"),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = CardGlass,
                        unfocusedContainerColor = CardGlass,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                if (checking) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(color = AccentOrange, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Analyzing sentence...", color = AccentYellow, fontSize = 12.sp)
                    }
                } else {
                    OrangeGradientButton(
                        onClick = {
                            viewModel.checkGrammar(grammarInput)
                        },
                        text = "ANALYZE GRAMMAR",
                        modifier = Modifier.testTag("grammar_analyze_button"),
                        enabled = grammarInput.isNotBlank()
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Feedback result card
                AnimatedVisibility(visible = checkResult != null) {
                    checkResult?.let { result ->
                        GlassCard(modifier = Modifier.fillMaxWidth().testTag("grammar_result_card")) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Face,
                                        contentDescription = "AI",
                                        tint = AccentYellow,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("AI FEEDBACK REPORT", color = AccentYellow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = result,
                                    color = TextPrimary,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    lineHeight = 20.sp
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text(
                                    text = "Click to Clear Analysis",
                                    color = TextSecondary,
                                    fontSize = 10.sp,
                                    modifier = Modifier
                                        .align(Alignment.End)
                                        .clickable { viewModel.clearGrammarCheck() }
                                )
                            }
                        }
                    }
                }
            }

            "DICTIONARY" -> {
                // --- VOCABULARY FAVORITES SCREEN ---
                Text(
                    text = "Your Vocabulary Vault",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Tap stars to favorite words from lessons for offline flashcard practice.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                )

                if (words.isEmpty()) {
                    Text("No words in dictionary.", color = TextSecondary)
                } else {
                    words.forEach { word ->
                        VocabularyCardItem(
                            wordObj = word,
                            onToggleFavorite = { viewModel.toggleVocabularyFavorite(word) }
                        )
                    }
                }
            }

            "ADD_WORD" -> {
                // --- ADD CUSTOM VOCABULARY WORD ---
                Text(
                    text = "Add Custom Phrase",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Record new words you learn from outside the course directly into your FluentX Vault.",
                    color = TextSecondary,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
                )

                GlassTextField(value = addWord, onValueChange = { addWord = it }, label = "New Word / Phrase")
                Spacer(modifier = Modifier.height(12.dp))
                GlassTextField(value = addPhonetic, onValueChange = { addPhonetic = it }, label = "Phonetic Spelling (e.g. /haʊ/)")
                Spacer(modifier = Modifier.height(12.dp))
                GlassTextField(value = addMeaning, onValueChange = { addMeaning = it }, label = "Definition")
                Spacer(modifier = Modifier.height(12.dp))
                GlassTextField(value = addSentence, onValueChange = { addSentence = it }, label = "Example Sentence")

                Spacer(modifier = Modifier.height(24.dp))

                var showSuccess by remember { mutableStateOf(false) }

                if (showSuccess) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFE8F5E9))
                            .border(1.dp, SuccessGreen.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = "Success", tint = SuccessGreen)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Word recorded successfully!", color = TextPrimary, fontSize = 13.sp)
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OrangeGradientButton(
                    onClick = {
                        viewModel.addNewVocabulary(addWord, addMeaning, addSentence, addPhonetic)
                        addWord = ""
                        addPhonetic = ""
                        addMeaning = ""
                        addSentence = ""
                        showSuccess = true
                    },
                    text = "SAVE PHRASE",
                    enabled = addWord.isNotBlank() && addMeaning.isNotBlank(),
                    modifier = Modifier.testTag("add_custom_word_btn")
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun VocabularyCardItem(
    wordObj: VocabularyWord,
    onToggleFavorite: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(CardGlass)
            .border(1.dp, CardGlassBorder, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = wordObj.word,
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = wordObj.phonetic,
                        color = AccentOrange,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Light
                    )
                }

                Text(
                    text = wordObj.meaning,
                    color = TextSecondary,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Text(
                    text = "“${wordObj.exampleSentence}”",
                    color = TextSecondary,
                    fontSize = 11.sp,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }

            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Toggle Favorite",
                    tint = if (wordObj.isFavorite) Gold else Color.LightGray
                )
            }
        }
    }
}
