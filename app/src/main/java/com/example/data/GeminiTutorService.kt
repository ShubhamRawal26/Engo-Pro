package com.example.data

import android.util.Log
import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiTutorService {
    private const val TAG = "GeminiTutorService"
    private const val MODEL_NAME = "gemini-3.5-flash"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/$MODEL_NAME:generateContent"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    /**
     * Call Gemini API to get tutor response.
     * Passes the entire message history and system instructions.
     */
    suspend fun getTutorResponse(
        messages: List<ChatMessage>,
        userLevel: String = "Beginner",
        userGoal: String = "Speaking"
    ): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            Log.e(TAG, "Gemini API key is not configured or placeholder.")
            return@withContext "Hi there! I am your FluentX AI Tutor. To start chatting, please make sure you configure your GEMINI_API_KEY in the AI Studio Secrets panel. This is a local demo running with helpful offline tips!"
        }

        try {
            // Build the request body using Android JSONObject/JSONArray
            val rootObj = JSONObject()
            
            // System instructions
            val systemInstructionObj = JSONObject()
            val sysPartsArray = JSONArray()
            val sysPartTextObj = JSONObject()
            sysPartTextObj.put("text", """
                You are FluentX's Premium AI English Tutor, named Elara.
                Your goal is to help the user learn English dynamically, acting as a conversation partner, corrector, and coach.
                The user has the following settings:
                - Level: $userLevel
                - Learning Goal: $userGoal
                
                Please adjust your vocabulary complexity, speech speed descriptions, and explanations to match their $userLevel level.
                If they make grammatical mistakes, politely point them out in a luxury premium coaching style (clear, helpful, with bullet points if helpful).
                Encourage them and give actionable feedback. Keep responses concise (under 120 words) and interactive.
            """.trimIndent())
            sysPartsArray.put(sysPartTextObj)
            systemInstructionObj.put("parts", sysPartsArray)
            rootObj.put("systemInstruction", systemInstructionObj)

            // Conversation content
            val contentsArray = JSONArray()
            for (msg in messages) {
                val contentObj = JSONObject()
                // Map local roles to gemini compatible roles: "user" and "model" (not "assistant")
                val apiRole = if (msg.role == "user") "user" else "model"
                contentObj.put("role", apiRole)
                
                val partsArray = JSONArray()
                val partTextObj = JSONObject()
                partTextObj.put("text", msg.text)
                partsArray.put(partTextObj)
                contentObj.put("parts", partsArray)
                
                contentsArray.put(contentObj)
            }
            rootObj.put("contents", contentsArray)

            // Optional generation configuration
            val genConfigObj = JSONObject()
            genConfigObj.put("temperature", 0.7)
            rootObj.put("generationConfig", genConfigObj)

            val mediaType = "application/json; charset=utf-8".toMediaType()
            val requestBody = rootObj.toString().toRequestBody(mediaType)

            val url = "$BASE_URL?key=$apiKey"
            val request = Request.Builder()
                .url(url)
                .post(requestBody)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errBody = response.body?.string() ?: ""
                    Log.e(TAG, "Gemini API call failed with code ${response.code}: $errBody")
                    return@withContext "I'm having a brief issue connecting to my AI core (Error ${response.code}). Let's continue practicing, and I will be back in a moment!"
                }

                val responseBody = response.body?.string() ?: ""
                val responseJson = JSONObject(responseBody)
                val candidates = responseJson.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val content = firstCandidate.optJSONObject("content")
                    if (content != null) {
                        val parts = content.optJSONArray("parts")
                        if (parts != null && parts.length() > 0) {
                            return@withContext parts.getJSONObject(0).optString("text", "I'm here to listen. Let's keep practicing!")
                        }
                    }
                }
                
                return@withContext "I received your message! Let's continue speaking and improving."
            }

        } catch (e: Exception) {
            Log.e(TAG, "Exception during Gemini API call", e)
            return@withContext "We are in offline mode. Let's keep practicing! Your level is $userLevel. Try saying: 'I am excited to learn English with FluentX!'"
        }
    }

    /**
     * AI Grammar Checker function.
     * Takes an input text and evaluates it for grammatical mistakes, suggesting corrections.
     */
    suspend fun checkGrammar(sentence: String): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            return@withContext "No active AI. Offline Tip: Make sure your sentence ends with a period and subject-verb agreement is correct!"
        }

        try {
            val prompt = """
                Check the grammar of the following English sentence: "$sentence"
                If it is correct, respond with: "Excellent! Your grammar is perfect. Keep it up!"
                If there are mistakes, provide:
                1. The corrected version.
                2. A simple, easy-to-understand explanation of the rule(s) broken.
                Keep your response polite, highly encouraging, and very short.
            """.trimIndent()

            val rootObj = JSONObject()
            val contentsArray = JSONArray()
            val contentObj = JSONObject()
            contentObj.put("role", "user")
            val partsArray = JSONArray()
            val partTextObj = JSONObject()
            partTextObj.put("text", prompt)
            partsArray.put(partTextObj)
            contentObj.put("parts", partsArray)
            contentsArray.put(contentObj)
            rootObj.put("contents", contentsArray)

            val mediaType = "application/json; charset=utf-8".toMediaType()
            val requestBody = rootObj.toString().toRequestBody(mediaType)

            val url = "$BASE_URL?key=$apiKey"
            val request = Request.Builder().url(url).post(requestBody).build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return@withContext "Grammar check failed. Ensure internet connection."
                val responseBody = response.body?.string() ?: ""
                val responseJson = JSONObject(responseBody)
                val candidates = responseJson.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val parts = candidates.getJSONObject(0).optJSONObject("content")?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        return@withContext parts.getJSONObject(0).optString("text")
                    }
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Grammar check exception", e)
        }
        return@withContext "Offline Tip: Check if the verb agrees with the subject (e.g., 'He speaks' not 'He speak')."
    }
}
