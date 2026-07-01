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
            title = "Section 1: Data Structures & Algorithms",
            description = "Explain time complexity, recursion, and core data structures clearly in English.",
            colorHex = "#7C3AED",
            nodes = listOf(
                CourseNode(
                    id = "s1_n1",
                    title = "Big-O Notation",
                    nodeType = NodeType.NORMAL,
                    iconName = "text_fields",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "When explaining time complexity, how do you describe a Binary Search's optimal Big-O?",
                            options = listOf("Linear time O(N)", "Constant time O(1)", "Logarithmic time O(log N)", "Quadratic time O(N^2)"),
                            correctAnswer = "Logarithmic time O(log N)",
                            phoneticHint = "/ˌlɒɡ.əˈrɪð.mɪk/"
                        ),
                        Challenge(
                            id = "s1_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "A HashTable has an average-case search time complexity of O(______).",
                            options = listOf("1", "N", "log N", "N^2"),
                            correctAnswer = "1"
                        ),
                        Challenge(
                            id = "s1_n1_c3",
                            type = ChallengeType.SPEAK_AI,
                            question = "Pronounce clearly: 'This algorithm runs in O(N log N) time complexity because we divide the array recursively.'",
                            prompt = "Ph makes the 'F' sound, like /f/.",
                            correctAnswer = "this algorithm runs in o n log n time complexity because we divide the array recursively"
                        )
                    )
                ),
                CourseNode(
                    id = "s1_n2",
                    title = "Interview Perks",
                    nodeType = NodeType.TREASURE,
                    iconName = "card_giftcard",
                    challenges = emptyList()
                ),
                CourseNode(
                    id = "s1_n3",
                    title = "Arrays & Linked Lists",
                    nodeType = NodeType.NORMAL,
                    iconName = "volume_up",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n3_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Which of the following is a key advantage of a Linked List over a standard Dynamic Array?",
                            options = listOf("Constant time random access", "Contiguous memory allocation", "O(1) insertion at the head without resizing", "Lower memory overhead per element"),
                            correctAnswer = "O(1) insertion at the head without resizing"
                        ),
                        Challenge(
                            id = "s1_n3_c2",
                            type = ChallengeType.WORD_MATCH,
                            question = "Match the data structures with their optimal use-cases:",
                            matchPairs = mapOf(
                                "Queue" to "Breadth-First Search (BFS)",
                                "Stack" to "Undo operation or DFS recursion",
                                "BST" to "Dynamic sorted search",
                                "Graph" to "Social network mapping"
                            )
                        )
                    )
                ),
                CourseNode(
                    id = "s1_n4",
                    title = "Algorithmic Checkpoint",
                    nodeType = NodeType.CHECKPOINT,
                    iconName = "flag",
                    challenges = listOf(
                        Challenge(
                            id = "s1_n4_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Arrange the words to explain recursion base cases:",
                            options = listOf("recursive", "A", "function", "must", "have", "a", "base", "case", "to", "prevent", "stack", "overflow"),
                            correctAnswer = "A recursive function must have a base case to prevent stack overflow"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 1,
            title = "Section 2: Object-Oriented Programming (OOP)",
            description = "Master how to present Inheritance, Polymorphism, Abstraction, and Encapsulation to boards.",
            colorHex = "#8B5CF6",
            nodes = listOf(
                CourseNode(
                    id = "s2_n1",
                    title = "Pillars of OOP",
                    nodeType = NodeType.NORMAL,
                    iconName = "waving_hand",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "What allows method overloading and method overriding to behave differently at compile-time vs run-time?",
                            options = listOf("Encapsulation", "Polymorphism", "Garbage Collection", "Pointers"),
                            correctAnswer = "Polymorphism"
                        ),
                        Challenge(
                            id = "s2_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "Hiding direct variable access and exposing them via public getters/setters is called ______.",
                            options = listOf("Inheritance", "Polymorphism", "Encapsulation", "Abstraction"),
                            correctAnswer = "Encapsulation"
                        )
                    )
                ),
                CourseNode(
                    id = "s2_n2",
                    title = "SOLID Design Principles",
                    nodeType = NodeType.NORMAL,
                    iconName = "palette",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n2_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "What does the 'S' stand for in SOLID design principles?",
                            options = listOf("System design pattern", "Single Responsibility Principle", "Static code compilation", "Superclass abstraction"),
                            correctAnswer = "Single Responsibility Principle"
                        ),
                        Challenge(
                            id = "s2_n2_c2",
                            type = ChallengeType.WORD_MATCH,
                            question = "Match SOLID principles with their primary goal:",
                            matchPairs = mapOf(
                                "Single Responsibility" to "A class has one reason to change",
                                "Open-Closed" to "Open for extension, closed for editing",
                                "Liskov Substitution" to "Subtypes replaceable by base types",
                                "Interface Segregation" to "Avoid forcing unused dependencies"
                            )
                        )
                    )
                ),
                CourseNode(
                    id = "s2_n3",
                    title = "Boss: OOP & Design Presentation",
                    nodeType = NodeType.BOSS,
                    iconName = "groups",
                    challenges = listOf(
                        Challenge(
                            id = "s2_n3_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Assemble the architectural statement:",
                            options = listOf("Interface", "contracts", "decouple", "implementation", "details", "from", "client", "code"),
                            correctAnswer = "Interface contracts decouple implementation details from client code"
                        ),
                        Challenge(
                            id = "s2_n3_c2",
                            type = ChallengeType.SPEAK_AI,
                            question = "Say clearly: 'I prefer using interfaces over concrete classes to ensure better testability and loose coupling.'",
                            prompt = "Read clearly in a friendly tone",
                            correctAnswer = "i prefer using interfaces over concrete classes to ensure better testability and loose coupling"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 2,
            title = "Section 3: System Design & Databases",
            description = "Describe normalization, index trade-offs, and scaling parameters in technical rounds.",
            colorHex = "#D946EF",
            nodes = listOf(
                CourseNode(
                    id = "s3_n1",
                    title = "SQL Joins & Indexes",
                    nodeType = NodeType.NORMAL,
                    iconName = "help",
                    challenges = listOf(
                        Challenge(
                            id = "s3_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Which SQL Join returns all records from the left table and matching records from the right table?",
                            options = listOf("INNER JOIN", "RIGHT JOIN", "LEFT JOIN", "FULL JOIN"),
                            correctAnswer = "LEFT JOIN"
                        ),
                        Challenge(
                            id = "s3_n1_c2",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Build the database trade-off statement:",
                            options = listOf("An", "index", "improves", "query", "speed", "but", "increases", "write", "latency"),
                            correctAnswer = "An index improves query speed but increases write latency"
                        )
                    )
                ),
                CourseNode(
                    id = "s3_n2",
                    title = "Mock Board Interview",
                    nodeType = NodeType.NORMAL,
                    iconName = "auto_stories",
                    challenges = listOf(
                        Challenge(
                            id = "s3_n2_c1",
                            type = ChallengeType.STORY_MODE,
                            question = "B.Tech Board Interview Panel",
                            storyLines = listOf(
                                StoryLine("Interviewer", "Welcome, candidate! Let's start. Can you explain why we normalize databases?", "Welcome, candidate! Let's start. Can you explain why we normalize databases?"),
                                StoryLine("You", "Database normalization reduces redundancy and ensures data integrity.", "Database normalization reduces redundancy and ensures data integrity.", isUserTurn = true, options = listOf("Normalization makes tables look cool.", "Database normalization reduces redundancy and ensures data integrity.", "I don't know SQL, I only use Excel."), correctAnswer = "Database normalization reduces redundancy and ensures data integrity."),
                                StoryLine("Interviewer", "Excellent answer. Now, what's the trade-off of having too many indexes?", "Excellent answer. Now, what's the trade-off of having too many indexes?"),
                                StoryLine("You", "Too many indexes slow down write operations because indexes must be updated.", "Too many indexes slow down write operations because indexes must be updated.", isUserTurn = true, options = listOf("Too many indexes slow down write operations because indexes must be updated.", "Indexes make hard drives catch fire.", "There are no trade-offs; they are always perfect."), correctAnswer = "Too many indexes slow down write operations because indexes must be updated."),
                                StoryLine("Interviewer", "Spot on! You exhibit strong technical and communicative competence.", "Spot on! You exhibit strong technical and communicative competence.")
                            )
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 3,
            title = "Section 4: Behavioral & HR Communication",
            description = "Draft structured self-introductions, handling conflict or failure with the STAR method.",
            colorHex = "#3B82F6",
            nodes = listOf(
                CourseNode(
                    id = "s4_n1",
                    title = "Tell Me About Yourself",
                    nodeType = NodeType.NORMAL,
                    iconName = "trending_flat",
                    challenges = listOf(
                        Challenge(
                            id = "s4_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "Which of the following is the best opening structure when asked 'Tell me about yourself'?",
                            options = listOf("Talk about childhood hobbies and family pets", "Provide a brief personal elevator pitch highlighting coding passions, academic projects, and future B.Tech CS goals", "Recite your entire 10th and 12th standard marksheets from start to finish", "Say you are too nervous to speak"),
                            correctAnswer = "Provide a brief personal elevator pitch highlighting coding passions, academic projects, and future B.Tech CS goals"
                        ),
                        Challenge(
                            id = "s4_n1_c2",
                            type = ChallengeType.FILL_IN_BLANK,
                            question = "In the STAR behavioral interview method, the letter 'R' stands for ______.",
                            options = listOf("Review", "Recite", "Result", "React"),
                            correctAnswer = "Result"
                        )
                    )
                ),
                CourseNode(
                    id = "s4_n2",
                    title = "STAR Method Scenarios",
                    nodeType = NodeType.NORMAL,
                    iconName = "description",
                    challenges = listOf(
                        Challenge(
                            id = "s4_n2_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "How do you explain a mistake you made in a school group coding project?",
                            options = listOf("Blame other team members or the teacher", "Hide it and hope the interviewer doesn't find out", "Explain the mistake objectively, what you did to fix it, and the engineering lesson you learned", "Claim that you never make any mistakes"),
                            correctAnswer = "Explain the mistake objectively, what you did to fix it, and the engineering lesson you learned"
                        )
                    )
                )
            )
        ),
        CourseSection(
            index = 4,
            title = "Section 5: Mock Technical Capstone",
            description = "Synthesize all technical English, live debugging speech, and interview decorum.",
            colorHex = "#EF4444",
            nodes = listOf(
                CourseNode(
                    id = "s5_n1",
                    title = "Admitting Technical Gaps",
                    nodeType = NodeType.NORMAL,
                    iconName = "restaurant",
                    challenges = listOf(
                        Challenge(
                            id = "s5_n1_c1",
                            type = ChallengeType.MULTIPLE_CHOICE,
                            question = "If you don't know the answer to a tricky technical question in the interview, what should you say?",
                            options = listOf("Say nothing and sit in silence", "Pretend you know and make up an incorrect definition", "Honestly admit you don't know the exact answer, but explain your thought process and how you would research it", "Tell the interviewer the question is unfair"),
                            correctAnswer = "Honestly admit you don't know the exact answer, but explain your thought process and how you would research it"
                        ),
                        Challenge(
                            id = "s5_n1_c2",
                            type = ChallengeType.SPEAK_AI,
                            question = "Say: 'While I haven't implemented microservices in production yet, I understand they decouple services to improve scalability and fault isolation.'",
                            prompt = "Polite request in a restaurant",
                            correctAnswer = "while i haven't implemented microservices in production yet i understand they decouple services to improve scalability and fault isolation"
                        )
                    )
                ),
                CourseNode(
                    id = "s5_n2",
                    title = "Boss: Panel Finale Round",
                    nodeType = NodeType.BOSS,
                    iconName = "flight_takeoff",
                    challenges = listOf(
                        Challenge(
                            id = "s5_n2_c1",
                            type = ChallengeType.SENTENCE_BUILDER,
                            question = "Assemble the final mindset key statement:",
                            options = listOf("Consistent", "practice", "and", "clean", "logic", "are", "the", "keys", "to", "a", "successful", "B.Tech", "interview"),
                            correctAnswer = "Consistent practice and clean logic are the keys to a successful B.Tech interview"
                        )
                    )
                )
            )
        )
    )

    // Fallback dictionary for Vocabulary Section (B.Tech Computer Science & Interview words)
    val defaultVocabulary = listOf(
        VocabularyWord("Abstraction", "Hiding implementation details and exposing only essential functionality.", "Using OOP abstraction makes engineering systems much more maintainable.", "/æbˈstræk.ʃən/", false),
        VocabularyWord("Algorithm", "A step-by-step mathematical procedure to solve a computational problem.", "We need an efficient sorting algorithm with O(N log N) time complexity.", "/ˈæl.ɡə.rɪ.ðəm/", false),
        VocabularyWord("Complexity", "The amount of computational resources (time or space) required by an algorithm.", "Analyzing time complexity is standard in every technical board round.", "/kəmˈplek.sə.ti/", false),
        VocabularyWord("Concurrency", "The simultaneous execution of multiple computing tasks or processes.", "Java and Kotlin offer robust concurrency tools like coroutines.", "/kənˈkʌr.ən.si/", false),
        VocabularyWord("Idempotent", "An operation that produces the exact same result no matter how many times it is executed.", "HTTP GET and PUT API methods are designed to be idempotent.", "/ˌaɪ.dəmˈpoʊ.tənt/", false),
        VocabularyWord("Polymorphism", "The ability of a programming interface to present multiple forms under different contexts.", "Method overloading is a classic example of compile-time polymorphism.", "/ˌpɒl.ɪˈmɔː.fɪ.zəm/", false),
        VocabularyWord("Heuristic", "A practical problem-solving approach that is not guaranteed to be optimal but is sufficient.", "A heuristic search can find a near-optimal solution in fraction of the time.", "/hjuːˈrɪs.tɪk/", false),
        VocabularyWord("Paradigm", "A distinct conceptual model or architectural pattern of programming.", "Functional programming is a highly expressive paradigm.", "/ˈpær.ə.daɪm/", false),
        VocabularyWord("Refactoring", "Restructuring existing computer code to improve internal design without changing external behavior.", "Continuous code refactoring prevents technical debt.", "/ˌriːˈfæk.tər.ɪŋ/", false),
        VocabularyWord("Scalability", "The capacity of a computer system or architecture to handle an increasing volume of work.", "Designing for scalability is the core of modern system design rounds.", "/ˌskeɪ.ləˈbɪl.ə.ti/", false)
    )
}

