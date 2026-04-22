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
            <p>Experimental OJS Labs prototype for JetBrains IDEs.</p>
            <p>The current source contains a Replay Studio action stub that
            displays the URL a future embedded viewer would open. Embedded
            replay, job completion, and queue exploration are not implemented.</p>
        """.trimIndent())
        changeNotes.set("M6 P1 experimental source stub; no stable API or support commitment.")
    }
}
