package fr.stp.architecture

import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.readText
import kotlin.streams.asSequence

/**
 * Clean architecture tests
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class CleanArchitectureTest {

    /**
     * Check that the 'domain' layer does not depend on Android-specific classes
     * The domain layer must be pure Kotlin to remain platform-independent
     */
    @Test
    fun domainMustNotDependOnAndroid() {
        val root = projectSourceRoot("domain")
        val kotlinFiles = collectKotlinFiles(root)
        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            content.contains("import android.")
        }

        assertTrue(
            "Forbidden Android imports in domain/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Check that the 'domain' layer does not depend on external frameworks (Retrofit, OkHttp, Room, etc.)
     */
    @Test
    fun domainMustNotDependOnExternalFrameworks() {
        val root = projectSourceRoot("domain")
        val kotlinFiles = collectKotlinFiles(root)
        val forbiddenFrameworks = listOf("retrofit2", "okhttp3", "androidx.room", "com.google.gson")

        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            forbiddenFrameworks.any { content.contains(it) }
        }

        assertTrue(
            "Forbidden framework imports in domain/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Ensure the domain layer never references the data implementation package
     */
    @Test
    fun domainMustNotDependOnData() {
        val root = projectSourceRoot("domain")
        val kotlinFiles = collectKotlinFiles(root)
        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            content.contains("import fr.stp.data.")
        }

        assertTrue(
            "Forbidden data imports in domain/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Ensure the domain layer never references the presentation layer
     */
    @Test
    fun domainMustNotDependOnPresentation() {
        val root = projectSourceRoot("domain")
        val kotlinFiles = collectKotlinFiles(root)
        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            content.contains("import fr.stp.presentation.")
        }

        assertTrue(
            "Forbidden presentation imports in domain/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Check that the 'presentation' layer does not depend on the 'data' layer
     * It should only interact with the 'domain' layer (Use Cases & Models)
     */
    @Test
    fun presentationMustNotDependOnData() {
        val root = projectSourceRoot("presentation")
        val kotlinFiles = collectKotlinFiles(root)
        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            content.contains("import fr.stp.data.")
        }

        assertTrue(
            "Forbidden data imports in presentation/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Check that the 'data' layer does not depend on the 'presentation' layer
     * This prevents circular dependencies and ensures a clear separation of concerns
     */
    @Test
    fun dataMustNotDependOnPresentation() {
        val root = projectSourceRoot("data")
        val kotlinFiles = collectKotlinFiles(root)
        val violations = kotlinFiles.filter { file ->
            val content = file.readText()
            content.contains("import fr.stp.presentation.")
        }

        assertTrue(
            "Forbidden imports in data/**: ${violations.joinToString { it.toString() }}",
            violations.isEmpty()
        )
    }

    /**
     * Build the absolute path to the source root of a specific module
     *
     * @param relativePath String
     * @return Path
     */
    private fun projectSourceRoot(relativePath: String): Path {
        val root =
            Path.of("src", "main", "java", "fr", "stp", *relativePath.split("/").toTypedArray())
        check(root.exists() && root.isDirectory()) {
            "Path does not exist: $root"
        }
        return root
    }

    /**
     * Recursively collect all Kotlin files (.kt) starting from a root directory
     *
     * @param root Path
     * @return List<Path>
     */
    private fun collectKotlinFiles(root: Path): List<Path> =
        Files.walk(root).use { stream ->
            stream
                .asSequence()
                .filter { Files.isRegularFile(it) && it.toString().endsWith(".kt") }
                .toList()
        }
}
