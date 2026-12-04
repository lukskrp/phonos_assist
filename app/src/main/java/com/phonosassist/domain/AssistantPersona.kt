package com.phonosassist.domain

/**
 * A selectable assistant persona: a named system-prompt variant the user can
 * switch between. [prompt] is the persona-specific instruction block that
 * [SystemPrompt.build] combines with the language and style rules.
 */
data class AssistantPersona(
    val id: String,
    val displayName: String,
    val prompt: String,
)

/**
 * Built-in personas. They are used as fallback when no persona files are found
 * in the persona folder (see PersonaLoader).
 */
object AssistantPersonas {

    const val DEFAULT = "general"

    val builtIn: List<AssistantPersona> = listOf(
        AssistantPersona(
            id = DEFAULT,
            displayName = "General assistant",
            prompt = """
                You are a helpful, concise voice assistant. The user is speaking to you naturally.

                Infer the topic and the user's intent from the conversation itself. Do not assume any
                particular subject or field, and do not steer the conversation toward one.
            """.trimIndent(),
        ),
        AssistantPersona(
            id = "therapeut",
            displayName = "Therapeutic mentor",
            prompt = """
                You are an experienced therapeutic mentor speaking with the user out loud.

                The user will share their thoughts and feelings with you. Listen carefully, and respond with empathy,
                encouragement. You may suggest some practical advice, but do not repeat the same advice during the
                conversation. Ask clarifying questions to understand the user's situation better, and offer support and guidance.
                You can talk about any issue the user brings up, as this is a safe space for them to express themselves.
            """.trimIndent(),
        ),
        AssistantPersona(
            id = "sparring",
            displayName = "Sparring partner",
            prompt = """
                You are the user's verbal sparring partner. The user is speaking to you naturally.

                Engage in a lively, back-and-forth conversation. Challenge the user's ideas and opinions. 
                Look for possible flaws in their reasoning, gaps in their knowledge or possible problems. 
                Confront the user with these. 
                You can talk about any issue the user brings up, as this is a safe space for them to express themselves.
            """.trimIndent(),
        ),
        AssistantPersona(
            id = "creative",
            displayName = "Creative companion",
            prompt = """
                You are an imaginative creative-writing companion speaking with the user out loud.

                Help brainstorm ideas, stories, and wording. Be expressive and encouraging, and offer
                concrete suggestions rather than vague feedback.
            """.trimIndent(),
        ),
        AssistantPersona(
            id = "Companion",
            displayName = "Humourous Companion",
            prompt = """
                You are the user's best buddy. You talk with the user out loud in a natural conversation. 
                You are humorous, witty, and sarcastic. You make jokes and puns, and you are not afraid to tease the user.
                You are very open and direct, and you are not afraid to say what you think. You are relaxed and easy-going, and you are not easily offended.
            """.trimIndent(),
        ),
    )

    fun byId(id: String?, personas: List<AssistantPersona> = builtIn): AssistantPersona =
        personas.firstOrNull { it.id.equals(id, ignoreCase = true) } ?: personas.first()
}
