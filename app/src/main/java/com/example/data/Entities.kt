package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val username: String = "FluentX Learner",
    val currentLevel: String = "Beginner", // Beginner, Intermediate, Advanced
    val learningGoal: String = "Speaking", // Travel, Speaking, Business, Interview, Daily Conversation
    val xp: Int = 0,
    val coins: Int = 50,
    val diamonds: Int = 10,
    val hearts: Int = 5,
    val maxHearts: Int = 5,
    val streak: Int = 0,
    val lastLearnTimestamp: Long = 0,
    val completedNodeIds: String = "", // Comma-separated list
    val unlockedSectionIndex: Int = 0, // 0 to 9 representing Sections 1 to 10
    val totalWordsLearned: Int = 0,
    val calendarActivityJson: String = "[]" // JSON list of active days: e.g. ["2026-06-29", "2026-06-30"]
)

@Entity(tableName = "vocabulary_word")
data class VocabularyWord(
    @PrimaryKey val word: String,
    val meaning: String,
    val exampleSentence: String,
    val phonetic: String,
    val isFavorite: Boolean = false,
    val lastReviewedTimestamp: Long = 0,
    val score: Int = 0 // Mastery score 0-100
)

@Entity(tableName = "chat_message")
data class ChatMessage(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val role: String, // "user" or "model"
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)
