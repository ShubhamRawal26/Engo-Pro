package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    fun getUserProfile(): Flow<UserProfile?>

    @Query("SELECT * FROM user_profile WHERE id = 1 LIMIT 1")
    suspend fun getUserProfileDirect(): UserProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserProfile(profile: UserProfile)
}

@Dao
interface VocabularyDao {
    @Query("SELECT * FROM vocabulary_word ORDER BY word ASC")
    fun getAllVocabulary(): Flow<List<VocabularyWord>>

    @Query("SELECT COUNT(*) FROM vocabulary_word")
    suspend fun getVocabularyCount(): Int

    @Query("SELECT * FROM vocabulary_word WHERE isFavorite = 1 ORDER BY word ASC")
    fun getFavoriteVocabulary(): Flow<List<VocabularyWord>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabulary(word: VocabularyWord)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVocabularyList(words: List<VocabularyWord>)

    @Query("UPDATE vocabulary_word SET isFavorite = :isFavorite WHERE word = :word")
    suspend fun updateVocabularyFavorite(word: String, isFavorite: Boolean)
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chat_message ORDER BY id ASC")
    fun getChatMessages(): Flow<List<ChatMessage>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChatMessage(message: ChatMessage)

    @Query("DELETE FROM chat_message")
    suspend fun clearChatHistory()
}

@Database(
    entities = [UserProfile::class, VocabularyWord::class, ChatMessage::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun chatDao(): ChatDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "fluentx_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
