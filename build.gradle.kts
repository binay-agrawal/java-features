import org.gradle.api.plugins.JavaApplication
import org.gradle.api.tasks.SourceSetContainer
import org.gradle.api.tasks.compile.JavaCompile

plugins {
    base
}

subprojects {
    apply(plugin = "java")

    val isModularizationExample = project.name.startsWith("java17-modularization-")
    val isModularizationLibrary = project.name == "java17-modularization-library"
    if (!isModularizationLibrary) {
        apply(plugin = "application")
    }

    if (project.name == "java17-modularization-app") {
        dependencies.add(
            "implementation",
            project(":java17-modularization-library"),
        )
    }

    val featureJavaVersion = when {
        project.name.startsWith("java17-") -> 17
        project.name.startsWith("java21-") -> 21
        else -> 25
    }

    extensions.configure<SourceSetContainer> {
        named("main") {
            val sourceDirectory = if (isModularizationExample) {
                project.file("src/main/java")
            } else {
                project.projectDir
            }
            java.setSrcDirs(listOf(sourceDirectory))
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.release.set(featureJavaVersion)
        options.encoding = "UTF-8"
    }

    if (!isModularizationLibrary) {
        extensions.configure<JavaApplication> {
            mainClass.set(
                if (project.name == "java17-modularization-app") {
                    "com.example.app.Main"
                } else {
                    "Main"
                },
            )
        }
    }
}
