rootProject.name = "java-features"

val examples = mapOf(
    "java17-sealed-classes" to "java17/sealed-classes",
    "java17-pattern-matching-instanceof" to "java17/pattern-matching-instanceof",
    "java17-records" to "java17/records",
    "java17-random-generator" to "java17/random-generator",
    "java17-modularization-library" to "java17/modularization/library",
    "java17-modularization-app" to "java17/modularization/app",
    "java21-sequenced-collections" to "java21/sequenced-collections",
    "java21-record-patterns" to "java21/record-patterns",
    "java21-pattern-matching-switch" to "java21/pattern-matching-switch",
    "java21-virtual-threads" to "java21/virtual-threads",
    "java25-compact-source-files" to "java25/compact-source-files",
    "java25-module-imports" to "java25/module-imports",
    "java25-flexible-constructor-bodies" to "java25/flexible-constructor-bodies",
    "java25-scoped-values" to "java25/scoped-values",
)

examples.forEach { (projectName, directory) ->
    include(projectName)
    project(":$projectName").projectDir = file(directory)
}
