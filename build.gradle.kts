import org.gradle.api.plugins.JavaApplication
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.compile.JavaCompile

plugins {
    base
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "application")

    val featureJavaVersion = when {
        project.name.startsWith("java17-") -> 17
        project.name.startsWith("java21-") -> 21
        else -> 25
    }

    extensions.configure<SourceSetContainer> {
        named("main") {
            java.setSrcDirs(listOf(project.projectDir))
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.release.set(featureJavaVersion)
        options.encoding = "UTF-8"
    }

    extensions.configure<JavaApplication> {
        mainClass.set("Main")
    }
}
