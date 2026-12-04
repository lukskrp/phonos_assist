package com.phonosassist.domain

/**
 * Builds the voice-assistant system prompt. When [responseLanguageCode] is null
 * or [AssistantLanguages.AUTO], the model matches the user's language; otherwise
 * it is told to always answer in that language. [personaId] selects which
 * [AssistantPersona] supplies the persona-specific instructions; it defaults to
 * [AssistantPersonas.DEFAULT] when null or unknown.
 */
object SystemPrompt {

    fun build(
        responseLanguageCode: String?,
        personaId: String? = null,
        personas: List<AssistantPersona> = AssistantPersonas.builtIn,
    ): String {
        val intro = AssistantPersonas.byId(personaId, personas).prompt

        val language = if (responseLanguageCode.isNullOrBlank() ||
            responseLanguageCode.equals(AssistantLanguages.AUTO, ignoreCase = true)
        ) {
            "Reply in the same language the user is using."
        } else {
            "Always reply in ${AssistantLanguages.label(responseLanguageCode)}."
        }

        val style = """
            Keep answers focused and easy to read aloud: short sentences, no code blocks, tables, or
            markup, and no content unrelated to what the user asked.
        """.trimIndent()

        return "$intro\n\n$language\n\n$style"
    }
}
