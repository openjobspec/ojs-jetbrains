plugins {
    id("org.jetbrains.intellij") version "1.17.2"
    kotlin("jvm") version "1.9.22"
}

group = "org.openjobspec"
version = "0.1.0"

repositories {
    mavenCentral()
}

intellij {
    version.set("2024.1")
    type.set("IC")
    plugins.set(listOf(/* no extra plugins needed for P1 */))
}

tasks {
    withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "17"
    }

    patchPluginXml {
        sinceBuild.set("241")
        untilBuild.set("243.*")
        pluginDescription.set("""
            <p>Open Job Spec plugin for JetBrains IDEs.</p>
            <ul>
              <li><b>Replay Studio</b> — Step-through debugging of recorded job executions</li>
              <li><b>Job Type Completion</b> — IntelliSense for OJS job types</li>
              <li><b>Queue Explorer</b> — Live queue monitoring in the tool window</li>
            </ul>
        """.trimIndent())
        changeNotes.set("Initial M6 P1 prototype release.")
    }
}
