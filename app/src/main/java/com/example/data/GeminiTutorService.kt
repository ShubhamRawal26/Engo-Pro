package com.example.data

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

object GeminiTutorService {
    private const val TAG = "GeminiTutorService"

    /**
     * Local automated responses based on input keywords.
     * Works entirely offline without AI.
     */
    suspend fun getTutorResponse(
        messages: List<ChatMessage>,
        userLevel: String = "Beginner",
        userGoal: String = "Speaking"
    ): String = withContext(Dispatchers.IO) {
        // Simulate a tiny conversational thinking delay for high-fidelity immersion
        delay(1200)

        val lastUserMessage = messages.findLast { it.role == "user" }?.text ?: ""
        val lowercase = lastUserMessage.lowercase().trim()

        if (lowercase.isEmpty()) {
            return@withContext "I am here! Type anything to start talking, ask me a grammar question, or practice roleplaying with me!"
        }

        // Automated intelligent keyword matching response matrix
        return@withContext when {
            lowercase.contains("hello") || lowercase.contains("hi") || lowercase.contains("hey") -> {
                "Hello! I am Elara, your FluentX English Coach. I am running locally and offline on your device! " +
                        "How can I help you today? You can practice writing sentences, or ask me any question about vocabulary!"
            }
            lowercase.contains("how are you") -> {
                "I am doing fantastic, thank you! I am always ready to help you level up your English skills. How are you feeling today?"
            }
            lowercase.contains("grammar") || lowercase.contains("rule") -> {
                "Grammar is like the road signs of language! You can type any sentence in the **Grammar tab** at the top of the screen and I will automatically check it for you instantly without requiring any internet connection!"
            }
            lowercase.contains("vocabulary") || lowercase.contains("word") -> {
                "Expanding your vocabulary is key! Check out our **Practice** tab at the bottom to view flashcards, meanings, pronunciation phonetics, and favorite your words!"
            }
            lowercase.contains("pronounce") || lowercase.contains("phonetic") || lowercase.contains("speak") -> {
                "Pronunciation builds confidence! In each lesson, you can use the interactive Microphone exercise. Practice speaking aloud clearly to build your accent muscle memory."
            }
            lowercase.contains("level") || lowercase.contains("beginner") || lowercase.contains("intermediate") || lowercase.contains("advanced") -> {
                "You are currently set to **$userLevel** level! This is perfect. I will guide you with simple sentences, vocabulary lists, and practice templates structured specifically for you."
            }
            lowercase.contains("goal") || lowercase.contains("speaking") || lowercase.contains("writing") || lowercase.contains("reading") || lowercase.contains("career") -> {
                "Your learning goal is set to **$userGoal**! This helps us focus on real-world communication, structure, and professional vocabulary. Let's continue practicing!"
            }
            lowercase.contains("thank") || lowercase.contains("appreciate") -> {
                "You are very welcome! It is my absolute pleasure to guide you. Keep up the amazing work! What would you like to practice next?"
            }
            lowercase.contains("no") || lowercase.contains("not") -> {
                "No worries at all! Let's take things at your own pace. You can select any lesson from the Learning Path to begin active practice."
            }
            else -> {
                "That is wonderful! As your local English coach, I am excited to see your commitment. " +
                        "Try writing a sentence like 'She have a new book' in the **Grammar** tab to see my offline grammar checker detect errors, or ask me another question!"
            }
        }
    }

    /**
     * Local offline automated grammar corrector.
     * Evaluates sentences for common errors (articles, subject-verb agreement, double negatives, comparatives, punctuation/capitalization)
     * and generates an exceptionally clear, formatted markdown report with explanations.
     */
    suspend fun checkGrammar(sentence: String): String = withContext(Dispatchers.IO) {
        // Simulate local processing delay for premium UI feel
        delay(600)

        val trimmed = sentence.trim()
        if (trimmed.isEmpty()) {
            return@withContext "Please enter a sentence to evaluate."
        }

        val mistakes = mutableListOf<String>()
        var corrected = trimmed

        // 1. Article Check: "a" before vowels
        val aVowelRegex = "\\b([Aa])\\s+([aeiouAEIOU][a-zA-Z]*)\\b".toRegex()
        if (aVowelRegex.containsMatchIn(corrected)) {
            mistakes.add("• **Article 'a' before vowel**: Use 'an' instead of 'a' before words starting with a vowel sound (e.g., 'an apple', not 'a apple').")
            corrected = aVowelRegex.replace(corrected) { match ->
                val art = match.groupValues[1]
                val word = match.groupValues[2]
                val newArt = if (art == "A") "An" else "an"
                "$newArt $word"
            }
        }

        // 2. Article Check: "an" before consonants
        val anConsonantRegex = "\\b([Aa]n)\\s+([bcdfghjklmnpqrstvwxyzBCDFGHJKLMNPQRSTVWXYZ][a-zA-Z]*)\\b".toRegex()
        if (anConsonantRegex.containsMatchIn(corrected)) {
            val matchResult = anConsonantRegex.find(corrected)
            val nextWord = matchResult?.groupValues?.get(2)?.lowercase() ?: ""
            if (nextWord != "hour" && nextWord != "honest" && nextWord != "honor" && nextWord != "heir") {
                mistakes.add("• **Article 'an' before consonant**: Use 'a' instead of 'an' before words starting with a consonant sound (e.g., 'a car', not 'an car').")
                corrected = anConsonantRegex.replace(corrected) { match ->
                    val art = match.groupValues[1]
                    val word = match.groupValues[2]
                    val newArt = if (art == "An") "A" else "a"
                    "$newArt $word"
                }
            }
        }

        // 3. Subject-Verb Agreement: He/She/It with "have"
        val thirdPersonHave = "\\b([Hh]e|[Ss]he|[Ii]t)\\s+(have)\\b".toRegex()
        if (thirdPersonHave.containsMatchIn(corrected)) {
            mistakes.add("• **Subject-Verb Agreement (Have)**: 'He', 'She', and 'It' are third-person singular and require 'has' instead of 'have' (e.g., 'She has a book', not 'She have a book').")
            corrected = thirdPersonHave.replace(corrected) { match ->
                val pronoun = match.groupValues[1]
                val verb = if (match.groupValues[2] == "Have") "Has" else "has"
                "$pronoun $verb"
            }
        }

        // 4. Subject-Verb Agreement: I/You/We/They with "has"
        val pluralPersonHas = "\\b([Ii]|[Yy]ou|[Ww]e|[Tt]hey)\\s+(has)\\b".toRegex()
        if (pluralPersonHas.containsMatchIn(corrected)) {
            mistakes.add("• **Subject-Verb Agreement (Has)**: 'I', 'You', 'We', and 'They' require 'have' instead of 'has' (e.g., 'I have a car', not 'I has a car').")
            corrected = pluralPersonHas.replace(corrected) { match ->
                val pronoun = match.groupValues[1]
                val verb = if (match.groupValues[2] == "Has") "Have" else "have"
                "$pronoun $verb"
            }
        }

        // 5. Verb structure with "agree" (e.g., "i am agree")
        val beAgreeRegex = "\\b([Ii]\\s+am|[Hh]e\\s+is|[Ss]he\\s+is|[Ww]e\\s+are|[Tt]hey\\s+are|[Yy]ou\\s+are)\\s+agree\\b".toRegex()
        if (beAgreeRegex.containsMatchIn(corrected)) {
            mistakes.add("• **Verb 'agree' usage**: In English, 'agree' is a verb, not an adjective. Say 'I agree' or 'He agrees' instead of 'I am agree' or 'He is agree'.")
            corrected = beAgreeRegex.replace(corrected) { match ->
                val pronoun = match.groupValues[1].split("\\s+".toRegex())[0]
                val verb = if (pronoun.lowercase() in listOf("he", "she", "it")) "agrees" else "agree"
                "$pronoun $verb"
            }
        }

        // 6. Verb ending for third-person singular (e.g., "he speak")
        val thirdPersonS = "\\b([Hh]e|[Ss]he|[Ii]t)\\s+(speak|go|like|want|need|run|play|do)\\b".toRegex()
        if (thirdPersonS.containsMatchIn(corrected)) {
            mistakes.add("• **Third-Person Singular Ending**: Verbs following 'he', 'she', or 'it' in the present tense need -s or -es (e.g., 'He speaks', not 'He speak').")
            corrected = thirdPersonS.replace(corrected) { match ->
                val pronoun = match.groupValues[1]
                val baseVerb = match.groupValues[2]
                val sVerb = when (baseVerb.lowercase()) {
                    "go" -> "goes"
                    "do" -> "does"
                    "speak" -> "speaks"
                    "like" -> "likes"
                    "want" -> "wants"
                    "need" -> "needs"
                    "run" -> "runs"
                    "play" -> "plays"
                    else -> "${baseVerb}s"
                }
                "$pronoun $sVerb"
            }
        }

        // 7. Double negative (e.g., "don't need no")
        val doubleNegative = "\\b(don't|doesn't|didn't|can't|won't|haven't|hasn't)\\s+(?:[a-zA-Z]+\\s+)?(no)\\b".toRegex()
        if (doubleNegative.containsMatchIn(corrected)) {
            mistakes.add("• **Double Negative**: Avoid using two negatives in the same sentence structure (e.g., change 'don't need no' to 'don't need any').")
            corrected = doubleNegative.replace(corrected) { match ->
                val neg1 = match.groupValues[1]
                val rest = match.value.substring(neg1.length, match.value.length - 2)
                "${neg1}${rest}any"
            }
        }

        // 8. Comparatives (e.g., "more better")
        val doubleComparative = "\\b(more\\s+better|most\\s+best)\\b".toRegex()
        if (doubleComparative.containsMatchIn(corrected)) {
            mistakes.add("• **Double Comparative**: Do not use 'more' or 'most' with words that are already comparative or superlative (e.g., 'better' instead of 'more better').")
            corrected = doubleComparative.replace(corrected) { match ->
                if (match.value.contains("better")) "better" else "best"
            }
        }

        // 9. Preposition error: "good in english"
        val goodInRegex = "\\b(good)\\s+(in)\\s+(english|math|science|sports)\\b".toRegex()
        if (goodInRegex.containsMatchIn(corrected)) {
            mistakes.add("• **Preposition 'good at'**: Use 'good at' instead of 'good in' to express proficiency (e.g., 'I am good at English').")
            corrected = goodInRegex.replace(corrected) { match ->
                val adj = match.groupValues[1]
                val sub = match.groupValues[3]
                "$adj at $sub"
            }
        }

        // 10. Capitalization & Punctuation
        var extraRulesFeedback = ""
        var isCapitalizedChecked = false
        var isPunctuationChecked = false

        if (corrected.isNotEmpty() && !corrected[0].isUpperCase()) {
            isCapitalizedChecked = true
            corrected = corrected.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
        }

        val lastChar = corrected.lastOrNull()
        if (lastChar != null && lastChar != '.' && lastChar != '?' && lastChar != '!') {
            isPunctuationChecked = true
            corrected += "."
        }

        if (isCapitalizedChecked || isPunctuationChecked) {
            val items = mutableListOf<String>()
            if (isCapitalizedChecked) items.add("start with a capital letter")
            if (isPunctuationChecked) items.add("end with a punctuation mark")
            extraRulesFeedback = "• **Capitalization & Punctuation**: Standard sentences should ${items.joinToString(" and ")}."
        }

        val sb = java.lang.StringBuilder()
        if (mistakes.isEmpty() && extraRulesFeedback.isEmpty()) {
            sb.append("🎉 **Excellent! Your grammar is perfect.**\n\nNo mistakes found. Keep writing and speaking like this!")
        } else {
            sb.append("✍️ **Local Grammar Correction Report**\n\n")
            sb.append("**Original**: \"$trimmed\"\n")
            sb.append("**Corrected**: \"$corrected\"\n\n")
            sb.append("💡 **Rules & Explanations**:\n")
            mistakes.forEach { sb.append(it).append("\n\n") }
            if (extraRulesFeedback.isNotEmpty()) {
                sb.append(extraRulesFeedback).append("\n\n")
            }
            sb.append("FluentX checks for over 10 grammatical rules locally to give you instant offline results!")
        }

        return@withContext sb.toString().trim()
    }
}
