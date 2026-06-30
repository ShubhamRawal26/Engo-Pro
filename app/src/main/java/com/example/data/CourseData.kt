package com.example.data

enum class NodeType {
    NORMAL, BOSS, CHECKPOINT, REVIEW, TREASURE
}

enum class ChallengeType {
    MULTIPLE_CHOICE,
    FILL_IN_BLANK,
    SENTENCE_BUILDER,
    SPEAK_AI,
    WORD_MATCH,
    STORY_MODE,
    RAPID_FIRE
}

data class StoryLine(
    val character: String,
    val text: String,
    val translation: String,
    val isUserTurn: Boolean = false,
    val options: List<String> = emptyList(),
    val correctAnswer: String = ""
)

data class Challenge(
    val id: String,
    val type: ChallengeType,
    val question: String,
    val prompt: String? = null,
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val matchPairs: Map<String, String> = emptyMap(), // left -> right
    val storyLines: List<StoryLine> = emptyList(),
    val slowModeText: String? = null,
    val phoneticHint: String? = null
)

data class CourseNode(
    val id: String,
    val title: String,
    val nodeType: NodeType,
    val iconName: String,
    val challenges: List<Challenge>
)

data class CourseSection(
    val index: Int,
    val title: String,
    val description: String,
    val colorHex: String,
    val nodes: List<CourseNode>
)

object CourseData {
    val sections = listOf(
        CourseSection(
            index = 0,
            title = "Section 1: Alphabet & Sounds",
            description = "Master letters, phonetics, and basic pronunciation.",
            colorHex = "#FF7A00",
            nodes = listOf(
                CourseNode(
                    id = "s1_n1",
                    title = "Alphabet Basics",
                    nodeType = NodeType.NORMAL,
                    iconName = "text_fields",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Which letter makes the short vowel sound 'ae' like in 'apple'?",
                            options = listOf("A", "E", "I", "O"),
                            correctAnswer = "A",
                            phoneticHint = "/æ/"
                        ),
                        Challenge(
                            id = "s1_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "The English alphabet has ______ letters.",
                            options = listOf("24", "26", "28", "30"),
                            correctAnswer = "26"
                        ),
                        Challenge(
                            id = "s1_n1_c3",
                            type = ChallengeType.SPEAK_AI,
                            question = "Pronounce this letter combination: 'Ph' as in 'Phone'.",
                            prompt = "Ph makes the 'F' sound, like /f/.",
                            correctAnswer = "phone"
                        )
                    )
                ),
                CourseNode(
                    id = "s1_n2",
                    title = "Treasure Chest",
                    nodeType = NodeType.TREASURE,
                    iconName = "card_giftcard",
                    challenges = emptyList()
                ),
                CourseNode(
                    id = "s1_n3",
                    title = "Phonetic Sounds",
                    nodeType = NodeType.NORMAL,
                    iconName = "volume_up",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n3_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Identify the word containing the silent letter 'B'.",
                            options = listOf("Bite", "Climb", "Cabin", "Double"),
                            correctAnswer = "Climb"
                        ),
                        Challenge(
                            id = "s1_n3_c2",
                            type = ChallengeType.WORD_MATCH,
                            question = "Match the phonetic representations with correct words:",
                            matchPairs = mapOf(
                                "/kæt/" to "Cat",
                                "/ʃɪp/" to "Ship",
                                "/θɪŋ/" to "Thing",
                                "/deɪ/" to "Day"
                            )
                        )
                    )
                ),
                CourseNode(
                    id = "s1_n4",
                    title = "Section 1 Checkpoint",
                    nodeType = NodeType.CHECKPOINT,
                    iconName = "flag",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n4_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Arrange the words to say: 'Nice to meet you'",
                            options = listOf("meet", "Nice", "to", "you"),
                            correctAnswer = "Nice to meet you"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 1,
            title = "Section 2: Basic Words",
            description = "Build vocabulary with greetings, numbers, colors, family, and food.",
            colorHex = "#FF9F00",
            nodes = listOf(
                CourseNode(
                    id = "s2_n1",
                    title = "Greetings & Numbers",
                    nodeType = NodeType.NORMAL,
                    iconName = "waving_hand",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "What is a polite way to greet someone in the afternoon?",
                            options = listOf("Good morning", "Good afternoon", "Good night", "Goodbye"),
                            correctAnswer = "Good afternoon"
                        ),
                        Challenge(
                            id = "s2_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "I have ______ fingers on each hand.",
                            options = listOf("four", "five", "six", "ten"),
                            correctAnswer = "five"
                        )
                    )
                ),
                CourseNode(
                    id = "s2_n2",
                    title = "Colors & Food",
                    nodeType = NodeType.NORMAL,
                    iconName = "palette",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n2_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Which fruit is typically yellow?",
                            options = listOf("Apple", "Banana", "Cherry", "Grape"),
                            correctAnswer = "Banana"
                        ),
                        Challenge(
                            id = "s2_n2_c2",
                            type = ChallengeType.WORD_MATCH,
                            question = "Match colors to nouns:",
                            matchPairs = mapOf(
                                "Red" to "Strawberry",
                                "Green" to "Grass",
                                "Blue" to "Sky",
                                "Yellow" to "Lemon"
                            )
                        )
                    )
                ),
                CourseNode(
                    id = "s2_n3",
                    title = "Boss Challenge: Family",
                    nodeType = NodeType.BOSS,
                    iconName = "groups",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n3_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Assemble: 'This is my mother'",
                            options = listOf("is", "my", "This", "mother"),
                            correctAnswer = "This is my mother"
                        ),
                        Challenge(
                            id = "s2_n3_c2",
                            type = ChallengeType.SPEAK_AI,
                            question = "Say: 'I love my family.'",
                            prompt = "Read clearly in a friendly tone",
                            correctAnswer = "i love my family"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 2,
            title = "Section 3: Simple Sentences",
            description = "Construct questions and answers. Speak clearly.",
            colorHex = "#FFC107",
            nodes = listOf(
                CourseNode(
                    id = "s3_n1",
                    title = "Forming Questions",
                    nodeType = NodeType.NORMAL,
                    iconName = "help",
                    challenges = listOf(
                        Challenge(
                            id = "s3_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Choose the correct question to ask someone's name:",
                            options = listOf("How are you?", "What is your name?", "Where are you?", "Who is she?"),
                            correctAnswer = "What is your name?"
                        ),
                        Challenge(
                            id = "s3_n1_c2",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Build: 'Where is the station?'",
                            options = listOf("station?", "is", "Where", "the"),
                            correctAnswer = "Where is the station?"
                        )
                    )
                ),
                CourseNode(
                    id = "s3_n2",
                    title = "Interactive Story",
                    nodeType = NodeType.NORMAL,
                    iconName = "auto_stories",
                    challenges = listOf(
                        Challenge(
                            id = "s3_n2_c1",
                            type = ChallengeType.STORY_MODE,
                            question = "The Morning Coffee Run",
                            storyLines = listOf(
                                StoryLine("Barista", "Hello! Welcome to FluentCafe. What can I get for you?", "¡Hola! Bienvenidos a FluentCafe. ¿Qué puedo traerle?"),
                                StoryLine("You", "I would like a medium coffee, please.", "Me gustaría un café mediano, por favor.", isUserTurn = true, options = listOf("I want to swim", "I would like a medium coffee, please.", "Where is my dog?"), correctAnswer = "I would like a medium coffee, please."),
                                StoryLine("Barista", "Sure! Would you like milk with that?", "¡Claro! ¿Desea leche con eso?"),
                                StoryLine("You", "Yes, please, and no sugar.", "Sí, por favor, y sin azúcar.", isUserTurn = true, options = listOf("Yes, please, and no sugar.", "No, I hate milk.", "I am thirty years old."), correctAnswer = "Yes, please, and no sugar."),
                                StoryLine("Barista", "Perfect. That will be $3.50.", "Perfecto. Serían $3.50.")
                            )
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 3,
            title = "Section 4: Grammar Secrets",
            description = "Perfect tenses, articles, pronouns, and verbs.",
            colorHex = "#8E24AA",
            nodes = listOf(
                CourseNode(
                    id = "s4_n1",
                    title = "Present Continuous",
                    nodeType = NodeType.NORMAL,
                    iconName = "trending_flat",
                    challenges = listOf(
                        Challenge(
                            id = "s4_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Complete the sentence: 'She ______ studying English right now.'",
                            options = listOf("is", "am", "are", "be"),
                            correctAnswer = "is"
                        ),
                        Challenge(
                            id = "s4_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "We are ______ (learn) English online.",
                            options = listOf("learn", "learning", "learned", "learns"),
                            correctAnswer = "learning"
                        )
                    )
                ),
                CourseNode(
                    id = "s4_n2",
                    title = "Articles & Pronouns",
                    nodeType = NodeType.NORMAL,
                    iconName = "description",
                    challenges = listOf(
                        Challenge(
                            id = "s4_n2_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Choose the correct article: 'I saw ______ elephant at the zoo.'",
                            options = listOf("a", "an", "the", "no article"),
                            correctAnswer = "an"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 4,
            title = "Section 5: Daily Conversations",
            description = "Travel, shopping, airport, and restaurant situations.",
            colorHex = "#0288D1",
            nodes = listOf(
                CourseNode(
                    id = "s5_n1",
                    title = "In the Restaurant",
                    nodeType = NodeType.NORMAL,
                    iconName = "restaurant",
                    challenges = listOf(
                        Challenge(
                            id = "s5_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "What do you ask when you are ready to pay?",
                            options = listOf("Where is the menu?", "Can we have the check, please?", "I like soup.", "Hello, waiter."),
                            correctAnswer = "Can we have the check, please?"
                        ),
                        Challenge(
                            id = "s5_n1_c2",
                            type = ChallengeType.SPEAK_AI,
                            question = "Say: 'A table for two, please.'",
                            prompt = "Polite request in a restaurant",
                            correctAnswer = "a table for two please"
                        )
                    )
                ),
                CourseNode(
                    id = "s5_n2",
                    title = "At the Airport",
                    nodeType = NodeType.BOSS,
                    iconName = "flight_takeoff",
                    challenges = listOf(
                        Challenge(
                            id = "s5_n2_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Assemble: 'Where is my boarding pass?'",
                            options = listOf("boarding", "is", "Where", "my", "pass?"),
                            correctAnswer = "Where is my boarding pass?"
                        )
                    )
                )
            )
        )
    )

    // Fallback dictionary for Vocabulary Section
    val defaultVocabulary = listOf(
        VocabularyWord("Aesthetic", "Pleasing in appearance; relating to beauty.", "The luxury black theme of FluentX has a high-end aesthetic.", "/iːsˈθet.ɪk/", false),
        VocabularyWord("Bilingual", "Able to speak two languages fluently.", "Learning English will make you a bilingual professional.", "/baɪˈlɪŋ.ɡwəl/", false),
        VocabularyWord("Cognizant", "Having knowledge or being aware of something.", "Be cognizant of silent letters in English pronunciation.", "/ˈkɒɡ.nɪ.zənt/", false),
        VocabularyWord("Eloquent", "Fluent or persuasive in speaking or writing.", "She gave an eloquent presentation in fluent English.", "/ˈel.ə.kwənt/", false),
        VocabularyWord("Fluency", "The ability to speak or write a language easily and accurately.", "FluentX is designed to bring you to high-level English fluency.", "/ˈfluː.ən.si/", false),
        VocabularyWord("Grammar", "The whole system and structure of a language.", "Don't fear English grammar; master tenses section by section.", "/ˈɡræm.ər/", false),
        VocabularyWord("Idiom", "An expression whose meaning is not predictable from its usual words.", "'Bite the bullet' is a famous English idiom.", "/ˈɪd.i.əm/", false),
        VocabularyWord("Metaphor", "A figure of speech in which a word or phrase is applied to an object.", "He was a lion in the fight' is an example of a metaphor.", "/ˈmet.ə.fɔːr/", false),
        VocabularyWord("Vocabulary", "The body of words used in a particular language.", "Expanding your vocabulary is the key to deep reading.", "/vəˈkæb.jə.ler.i/", false),
        VocabularyWord("Zenith", "The time at which something is most powerful or successful.", "Reaching advanced English proficiency is the zenith of this course.", "/ˈzen.ɪθ/", false)
    )
}
