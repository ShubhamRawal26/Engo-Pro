package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class AppRepository(private val db: AppDatabase) {
    val userProfile: Flow<UserProfile?> = db.userDao().getUserProfile()
    val allVocabulary: Flow<List<VocabularyWord>> = db.vocabularyDao().getAllVocabulary()
    val favoriteVocabulary: Flow<List<VocabularyWord>> = db.vocabularyDao().getFavoriteVocabulary()
    val chatMessages: Flow<List<ChatMessage>> = db.chatDao().getChatMessages()

    suspend fun updateUserProfile(profile: UserProfile) {
        db.userDao().insertUserProfile(profile)
    }

    suspend fun updateVocabularyFavorite(word: String, isFavorite: Boolean) {
        db.vocabularyDao().updateVocabularyFavorite(word, isFavorite)
    }

    suspend fun insertVocabulary(word: VocabularyWord) {
        db.vocabularyDao().insertVocabulary(word)
    }

    suspend fun insertChatMessage(message: ChatMessage) {
        db.chatDao().insertChatMessage(message)
    }

    suspend fun clearChatHistory() {
        db.chatDao().clearChatHistory()
    }

    /**
     * Seed initial database values if they don't exist yet
     */
    suspend fun initializeDatabase() {
        val currentProfile = db.userDao().getUserProfile().firstOrNull()
        if (currentProfile == null) {
            // Seed a default profile
            db.userDao().insertUserProfile(
                UserProfile(
                    id = 1,
                    username = "FluentX Guest",
                    currentLevel = "Beginner",
                    learningGoal = "Speaking",
                    xp = 120, // Start with some encouraging XP
                    coins = 150,
                    diamonds = 25,
                    hearts = 5,
                    streak = 3, // Encouraging streak
                    lastLearnTimestamp = System.currentTimeMillis() - 86400000, // Yesterday
                    completedNodeIds = "",
                    unlockedSectionIndex = 0,
                    totalWordsLearned = CourseData.defaultVocabulary.size,
                    calendarActivityJson = "[\"2026-06-27\", \"2026-06-28\", \"2026-06-29\"]"
                )
            )
        }

        // Check if vocabulary is empty
        val currentVocab = db.vocabularyDao().getAllVocabulary().firstOrNull()
        if (currentVocab.isNullOrEmpty()) {
            db.vocabularyDao().insertVocabularyList(CourseData.defaultVocabulary)
        }
    }
}
