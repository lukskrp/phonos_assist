package com.phonosassist.data.persona

import android.os.Build
import android.os.Environment
import com.phonosassist.domain.AssistantPersona
import com.phonosassist.domain.AssistantPersonas
import java.io.File

/**
 * Loads personas from user-editable .txt/.md files. The file name (without
 * extension) is used as persona id and display name; the file content is the prompt.
 * Files are added to [AssistantPersonas.builtIn].
 */
object PersonaLoader {

    private val EXTENSIONS = setOf("txt", "md")

    /** Folder the user places persona files in: Documents/PhonosAssist/personas. */
    val directory: File
        get() = File(Environment.getExternalStorageDirectory(), "Documents/PhonosAssist/personas")

    /** Android 11+: needed to read files in the shared Documents folder. Older versions use READ_EXTERNAL_STORAGE. */
    fun hasFileAccess(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.R || Environment.isExternalStorageManager()

    /** Creates the persona folder if missing. Returns false (never throws) if that is not possible. */
    fun ensureDirectory(dir: File = directory): Boolean =
        runCatching { dir.isDirectory || dir.mkdirs() || dir.isDirectory }.getOrDefault(false)

    /**
     * Built-in personas plus one persona per usable file. A file with the same id
     * as a built-in persona replaces that persona in place.
     */
    fun load(dir: File = directory): List<AssistantPersona> {
        val filePersonas = dir.listFiles()
            .orEmpty()
            .filter { it.isFile && it.extension.lowercase() in EXTENSIONS }
            .sortedBy { it.name.lowercase() }
            .mapNotNull { file ->
                val prompt = runCatching { file.readText().trim() }.getOrNull()
                if (prompt.isNullOrEmpty()) {
                    null
                } else {
                    val name = file.nameWithoutExtension
                    AssistantPersona(id = name, displayName = name, prompt = prompt)
                }
            }

        val merged = LinkedHashMap<String, AssistantPersona>()
        AssistantPersonas.builtIn.forEach { merged[it.id] = it }
        filePersonas.forEach { merged[it.id] = it }
        return merged.values.toList()
    }
}
