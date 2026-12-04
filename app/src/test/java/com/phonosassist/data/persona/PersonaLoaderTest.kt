package com.phonosassist.data.persona

import com.phonosassist.domain.AssistantPersonas
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File

class PersonaLoaderTest {

    @get:Rule
    val tmp = TemporaryFolder()

    @Test
    fun `missing folder falls back to built-in personas`() {
        val missing = File(tmp.root, "does-not-exist")
        assertEquals(AssistantPersonas.builtIn, PersonaLoader.load(missing))
    }

    @Test
    fun `empty folder falls back to built-in personas`() {
        assertEquals(AssistantPersonas.builtIn, PersonaLoader.load(tmp.root))
    }

    @Test
    fun `txt and md files are added to the built-in personas`() {
        File(tmp.root, "coach.txt").writeText("  Be a coach.  \n")
        File(tmp.root, "writer.md").writeText("Be a writer.")
        File(tmp.root, "ignored.json").writeText("nope")
        File(tmp.root, "empty.txt").writeText("   ")

        val personas = PersonaLoader.load(tmp.root)

        assertEquals(AssistantPersonas.builtIn.map { it.id } + listOf("coach", "writer"), personas.map { it.id })
        assertEquals("Be a coach.", personas.first { it.id == "coach" }.prompt)
        assertEquals("Be a writer.", personas.first { it.id == "writer" }.prompt)
    }

    @Test
    fun `file with a built-in id replaces that persona in place`() {
        File(tmp.root, "${AssistantPersonas.DEFAULT}.txt").writeText("Custom general.")

        val personas = PersonaLoader.load(tmp.root)

        assertEquals(AssistantPersonas.builtIn.size, personas.size)
        assertEquals("Custom general.", personas.first().prompt)
    }
}
