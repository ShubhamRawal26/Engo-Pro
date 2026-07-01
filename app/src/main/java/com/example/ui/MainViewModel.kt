package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.AppRepository
import com.example.data.Challenge
import com.example.data.ChallengeType
import com.example.data.ChatMessage
import com.example.data.CourseData
import com.example.data.CourseNode
import com.example.data.NodeType
import com.example.data.GeminiTutorService
import com.example.data.UserProfile
import com.example.data.VocabularyWord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AppRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = AppRepository(database)
        viewModelScope.launch {
            repository.initializeDatabase()
        }
    }

    // Expose flows from Repository
    val userProfile: StateFlow<UserProfile?> = repository.userProfile
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )

    val allVocabulary: StateFlow<List<VocabularyWord>> = repository.allVocabulary
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val favoriteVocabulary: StateFlow<List<VocabularyWord>> = repository.favoriteVocabulary
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val chatMessages: StateFlow<List<ChatMessage>> = repository.chatMessages
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Onboarding UI State
    val onboardingName = MutableStateFlow("")
    val onboardingLevel = MutableStateFlow("Beginner")
    val onboardingGoal = MutableStateFlow("Speaking")
    val onboardingDailyReminder = MutableStateFlow("20:00")

    // Active Lesson Flow State
    private val _activeNode = MutableStateFlow<CourseNode?>(null)
    val activeNode: StateFlow<CourseNode?> = _activeNode.asStateFlow()

    private val _currentChallengeIndex = MutableStateFlow(0)
    val currentChallengeIndex: StateFlow<Int> = _currentChallengeIndex.asStateFlow()

    private val _selectedOption = MutableStateFlow<String?>(null)
    val selectedOption: StateFlow<String?> = _selectedOption.asStateFlow()

    private val _challengeChecked = MutableStateFlow(false)
    val challengeChecked: StateFlow<Boolean> = _challengeChecked.asStateFlow()

    private val _isCorrect = MutableStateFlow(false)
    val isCorrect: StateFlow<Boolean> = _isCorrect.asStateFlow()

    // Drag-and-drop / Sentence builder active state
    private val _assembledSentence = MutableStateFlow<List<String>>(emptyList())
    val assembledSentence: StateFlow<List<String>> = _assembledSentence.asStateFlow()

    // Matching pairs progress state
    private val _matchedPairs = MutableStateFlow<Map<String, String>>(emptyMap())
    val matchedPairs: StateFlow<Map<String, String>> = _matchedPairs.asStateFlow()
    val matchingSelectedLeft = MutableStateFlow<String?>(null)
    val matchingSelectedRight = MutableStateFlow<String?>(null)

    // Lesson Complete celebration overlay state
    private val _lessonJustCompleted = MutableStateFlow<Pair<Int, Int>?>(null) // XP earned, Coins earned
    val lessonJustCompleted: StateFlow<Pair<Int, Int>?> = _lessonJustCompleted.asStateFlow()

    // AI Tutor state
    private val _tutorIsTyping = MutableStateFlow(false)
    val tutorIsTyping: StateFlow<TutorState> = _tutorIsTyping.asStateFlow().mapState { typing ->
        if (typing) TutorState.TYPING else TutorState.IDLE
    }

    // AI Grammar check state
    private val _grammarCheckResult = MutableStateFlow<String?>(null)
    val grammarCheckResult: StateFlow<String?> = _grammarCheckResult.asStateFlow()
    private val _checkingGrammar = MutableStateFlow(false)
    val checkingGrammar: StateFlow<Boolean> = _checkingGrammar.asStateFlow()

    // Practice Mode active selection
    val activePracticeType = MutableStateFlow("Unlimited") // Unlimited, Listening, Speaking, Grammar, Vocabulary

    // Settings States
    val settingSoundEffects = MutableStateFlow(true)
    val settingHapticFeedback = MutableStateFlow(true)
    val settingSpeechSpeed = MutableStateFlow("Normal") // Slow, Normal, Fast
    val settingTextSize = MutableStateFlow("Medium") // Small, Medium, Large

    // Custom helper for state mapping to avoid external library dependencies
    private fun <T, M> StateFlow<T>.mapState(transform: (T) -> M): StateFlow<M> {
        val mappedFlow = MutableStateFlow(transform(value))
        viewModelScope.launch {
            collect {
                mappedFlow.value = transform(it)
            }
        }
        return mappedFlow.asStateFlow()
    }

    enum class TutorState {
        IDLE, TYPING
    }

    // --- Onboarding & Auth Actions ---
    fun finishOnboarding() {
        val currentProfile = userProfile.value ?: UserProfile()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val todayStr = dateFormat.format(Date())
        viewModelScope.launch {
            repository.updateUserProfile(
                currentProfile.copy(
                    username = onboardingName.value.ifEmpty { "FluentX Learner" },
                    currentLevel = onboardingLevel.value,
                    learningGoal = onboardingGoal.value,
                    xp = 0,
                    coins = 100,
                    hearts = 5,
                    diamonds = 15,
                    streak = 1,
                    lastLearnTimestamp = System.currentTimeMillis(),
                    calendarActivityJson = "[\"$todayStr\"]"
                )
            )
        }
    }

    fun updateProfileDetails(name: String, level: String, goal: String) {
        val currentProfile = userProfile.value ?: return
        viewModelScope.launch {
            repository.updateUserProfile(
                currentProfile.copy(
                    username = name.ifEmpty { currentProfile.username },
                    currentLevel = level,
                    learningGoal = goal
                )
            )
        }
    }

    fun resetUserProfile() {
        viewModelScope.launch {
            repository.updateUserProfile(
                UserProfile(
                    id = 1,
                    username = "FluentX Guest",
                    currentLevel = "Beginner",
                    learningGoal = "Speaking",
                    xp = 0,
                    coins = 100,
                    diamonds = 15,
                    hearts = 5,
                    streak = 1,
                    lastLearnTimestamp = System.currentTimeMillis(),
                    completedNodeIds = "",
                    unlockedSectionIndex = 0,
                    totalWordsLearned = 0,
                    calendarActivityJson = "[]"
                )
            )
            onboardingName.value = ""
            onboardingLevel.value = "Beginner"
            onboardingGoal.value = "Speaking"
        }
    }

    // --- Lesson Logic ---
    fun startLesson(node: CourseNode) {
        _activeNode.value = node
        _currentChallengeIndex.value = 0
        _selectedOption.value = null
        _challengeChecked.value = false
        _isCorrect.value = false
        _assembledSentence.value = emptyList()
        _matchedPairs.value = emptyMap()
        matchingSelectedLeft.value = null
        matchingSelectedRight.value = null
        _lessonJustCompleted.value = null
    }

    fun selectOption(option: String) {
        if (_challengeChecked.value) return
        _selectedOption.value = option
    }

    // For sentence builder (drag / click words)
    fun addWordToSentence(word: String) {
        if (_challengeChecked.value) return
        val current = _assembledSentence.value.toMutableList()
        if (!current.contains(word)) {
            current.add(word)
            _assembledSentence.value = current
        }
    }

    fun removeWordFromSentence(word: String) {
        if (_challengeChecked.value) return
        val current = _assembledSentence.value.toMutableList()
        current.remove(word)
        _assembledSentence.value = current
    }

    fun checkAnswer() {
        val node = _activeNode.value ?: return
        val challenge = node.challenges.getOrNull(_currentChallengeIndex.value) ?: return

        var correct = false
        when (challenge.type) {
            ChallengeType.MULTIPLE_CHOICE, ChallengeType.FILL_IN_BLANK -> {
                correct = _selectedOption.value?.trim()?.lowercase() == challenge.correctAnswer.trim().lowercase()
            }
            ChallengeType.SENTENCE_BUILDER -> {
                val reconstructed = _assembledSentence.value.joinToString(" ")
                correct = reconstructed.trim().lowercase() == challenge.correctAnswer.trim().lowercase()
            }
            ChallengeType.SPEAK_AI -> {
                // Mock speech recognition success (or high pronunciation score)
                correct = true
            }
            ChallengeType.WORD_MATCH -> {
                correct = _matchedPairs.value.size == challenge.matchPairs.size
            }
            ChallengeType.STORY_MODE -> {
                // Handled internally in active story mode screen
                correct = true
            }
            ChallengeType.RAPID_FIRE -> {
                correct = _selectedOption.value?.trim()?.lowercase() == challenge.correctAnswer.trim().lowercase()
            }
        }

        _isCorrect.value = correct
        _challengeChecked.value = true

        if (!correct) {
            // Deduct a heart
            viewModelScope.launch {
                val current = userProfile.value ?: return@launch
                if (current.hearts > 0) {
                    repository.updateUserProfile(current.copy(hearts = current.hearts - 1))
                }
            }
        }
    }

    fun onMatchSelectLeft(left: String) {
        if (_challengeChecked.value) return
        matchingSelectedLeft.value = left
        checkMatchingPair()
    }

    fun onMatchSelectRight(right: String) {
        if (_challengeChecked.value) return
        matchingSelectedRight.value = right
        checkMatchingPair()
    }

    private fun checkMatchingPair() {
        val left = matchingSelectedLeft.value ?: return
        val right = matchingSelectedRight.value ?: return
        val node = _activeNode.value ?: return
        val challenge = node.challenges.getOrNull(_currentChallengeIndex.value) ?: return

        // Verify if it maps correctly
        if (challenge.matchPairs[left] == right) {
            // Correct pair
            val currentMatched = _matchedPairs.value.toMutableMap()
            currentMatched[left] = right
            _matchedPairs.value = currentMatched

            matchingSelectedLeft.value = null
            matchingSelectedRight.value = null

            // If all match, automatically check answer
            if (currentMatched.size == challenge.matchPairs.size) {
                _isCorrect.value = true
                _challengeChecked.value = true
            }
        } else {
            // Reset selection on wrong match
            matchingSelectedLeft.value = null
            matchingSelectedRight.value = null
        }
    }

    fun nextChallenge() {
        val node = _activeNode.value ?: return
        val nextIdx = _currentChallengeIndex.value + 1

        if (nextIdx < node.challenges.size) {
            _currentChallengeIndex.value = nextIdx
            _selectedOption.value = null
            _challengeChecked.value = false
            _isCorrect.value = false
            _assembledSentence.value = emptyList()
            _matchedPairs.value = emptyMap()
            matchingSelectedLeft.value = null
            matchingSelectedRight.value = null
        } else {
            // Lesson completed!
            completeLesson()
        }
    }

    private fun completeLesson() {
        val node = _activeNode.value ?: return
        val currentProfile = userProfile.value ?: return
        val xpEarned = 15
        val coinsEarned = 5

        // Save progress to database
        viewModelScope.launch {
            val updatedCompletedNodes = if (currentProfile.completedNodeIds.isEmpty()) {
                node.id
            } else if (!currentProfile.completedNodeIds.split(",").contains(node.id)) {
                "${currentProfile.completedNodeIds},${node.id}"
            } else {
                currentProfile.completedNodeIds
            }

            // Streak check
            val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val todayStr = dateFormat.format(Date())
            val calendarDays = try {
                val array = org.json.JSONArray(currentProfile.calendarActivityJson)
                val list = mutableListOf<String>()
                for (i in 0 until array.length()) {
                    list.add(array.getString(i))
                }
                if (!list.contains(todayStr)) {
                    list.add(todayStr)
                }
                list
            } catch (e: Exception) {
                listOf(todayStr)
            }

            val newStreak = if (calendarDays.size > 1) {
                currentProfile.streak + 1
            } else {
                currentProfile.streak
            }

            val newSectionIdx = if (node.nodeType == NodeType.CHECKPOINT && currentProfile.unlockedSectionIndex < CourseData.sections.size - 1) {
                currentProfile.unlockedSectionIndex + 1
            } else {
                currentProfile.unlockedSectionIndex
            }

            repository.updateUserProfile(
                currentProfile.copy(
                    xp = currentProfile.xp + xpEarned,
                    coins = currentProfile.coins + coinsEarned,
                    streak = newStreak,
                    completedNodeIds = updatedCompletedNodes,
                    unlockedSectionIndex = newSectionIdx,
                    lastLearnTimestamp = System.currentTimeMillis(),
                    calendarActivityJson = org.json.JSONArray(calendarDays).toString()
                )
            )

            _lessonJustCompleted.value = Pair(xpEarned, coinsEarned)
        }
    }

    fun claimTreasure(node: CourseNode) {
        val currentProfile = userProfile.value ?: return
        val coinsEarned = 25
        val diamondsEarned = 5
        viewModelScope.launch {
            val updatedCompletedNodes = if (currentProfile.completedNodeIds.isEmpty()) {
                node.id
            } else if (!currentProfile.completedNodeIds.split(",").contains(node.id)) {
                "${currentProfile.completedNodeIds},${node.id}"
            } else {
                currentProfile.completedNodeIds
            }

            repository.updateUserProfile(
                currentProfile.copy(
                    coins = currentProfile.coins + coinsEarned,
                    diamonds = currentProfile.diamonds + diamondsEarned,
                    completedNodeIds = updatedCompletedNodes
                )
            )
            _lessonJustCompleted.value = Pair(0, coinsEarned) // Indicate reward screen
        }
    }

    fun refuelHearts() {
        val currentProfile = userProfile.value ?: return
        if (currentProfile.coins >= 50) {
            viewModelScope.launch {
                repository.updateUserProfile(
                    currentProfile.copy(
                        coins = currentProfile.coins - 50,
                        hearts = 5
                    )
                )
            }
        }
    }

    // --- Vocabulary favorite toggle ---
    fun toggleVocabularyFavorite(word: VocabularyWord) {
        viewModelScope.launch {
            repository.updateVocabularyFavorite(word.word, !word.isFavorite)
        }
    }

    fun addNewVocabulary(word: String, meaning: String, sentence: String, phonetic: String) {
        viewModelScope.launch {
            repository.insertVocabulary(
                VocabularyWord(
                    word = word,
                    meaning = meaning,
                    exampleSentence = sentence,
                    phonetic = phonetic,
                    isFavorite = false,
                    lastReviewedTimestamp = System.currentTimeMillis()
                )
            )
        }
    }

    // --- AI English Tutor Chat logic ---
    fun sendMessageToTutor(text: String) {
        if (text.isBlank()) return
        val profile = userProfile.value ?: UserProfile()

        viewModelScope.launch {
            // Save user message to database
            val userMsg = ChatMessage(role = "user", text = text)
            repository.insertChatMessage(userMsg)

            // Trigger typing indicator
            _tutorIsTyping.value = true

            // Get all chat history to pass to Gemini API
            val history = chatMessages.value.toMutableList()
            history.add(userMsg)

            // Make Gemini call
            val aiResponseText = GeminiTutorService.getTutorResponse(
                messages = history,
                userLevel = profile.currentLevel,
                userGoal = profile.learningGoal
            )

            // Turn off typing indicator and save AI response
            _tutorIsTyping.value = false
            repository.insertChatMessage(ChatMessage(role = "model", text = aiResponseText))
        }
    }

    fun clearTutorChat() {
        viewModelScope.launch {
            repository.clearChatHistory()
            // Add greeting
            repository.insertChatMessage(
                ChatMessage(
                    role = "model",
                    text = "Hi! I am Elara, your FluentX English Local Coach (No remote AI servers required!). Type anything to start talking, ask me a grammar question, or practice roleplaying with me!"
                )
            )
        }
    }

    // --- AI Grammar checker logic ---
    fun checkGrammar(sentence: String) {
        if (sentence.isBlank()) return
        _checkingGrammar.value = true
        _grammarCheckResult.value = null
        viewModelScope.launch {
            val result = GeminiTutorService.checkGrammar(sentence)
            _grammarCheckResult.value = result
            _checkingGrammar.value = false
        }
    }

    fun clearGrammarCheck() {
        _grammarCheckResult.value = null
        _checkingGrammar.value = false
    }
}
