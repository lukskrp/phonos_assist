package com.phonosassist.domain

import org.junit.Assert.assertTrue
import org.junit.Test

class SystemPromptTest {

    @Test
    fun `auto matches the user language`() {
        val prompt = SystemPrompt.build(AssistantLanguages.AUTO)
        assertTrue(prompt.contains("same language"))
    }

    @Test
    fun `null behaves like auto`() {
        assertTrue(SystemPrompt.build(null).contains("same language"))
    }

    @Test
    fun `explicit language is named in the prompt`() {
        val prompt = SystemPrompt.build("fi")
        assertTrue(prompt.contains("Finnish"))
    }

    @Test
    fun `default persona is used when none given`() {
        val prompt = SystemPrompt.build(AssistantLanguages.AUTO)
        assertTrue(prompt.contains("Infer the topic"))
    }

    @Test
    fun `selected persona overrides the prompt intro`() {
        val personas = listOf(
            AssistantPersona(id = "custom", displayName = "Custom", prompt = "CUSTOM PERSONA TEXT"),
        )
        val prompt = SystemPrompt.build(AssistantLanguages.AUTO, "custom", personas)
        assertTrue(prompt.contains("CUSTOM PERSONA TEXT"))
    }

    @Test
    fun `unknown persona falls back to the default`() {
        val prompt = SystemPrompt.build(AssistantLanguages.AUTO, "does-not-exist")
        assertTrue(prompt.contains("Infer the topic"))
    }
}
