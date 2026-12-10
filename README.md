# Java Features

Small, standalone examples of features introduced in Java 21 and Java 25. Each
feature lives in its own directory and is an independent Gradle application,
so you can run it without building the other examples.

## Requirements

- JDK 25 or newer to build and run all examples with Gradle.
- No separate Gradle installation is needed; use the included Gradle Wrapper.

Each example compiles against the Java release matching its directory. The
Java 21 examples use `--release 21`, and the Java 25 examples use `--release
25`.

## Run examples

From the repository root, run an individual example:

```powershell
.\gradlew.bat :java21-sequenced-collections:run
.\gradlew.bat :java25-compact-source-files:run
```

Use the corresponding task name from the feature tables below to run another
example. To compile and test every example, run:

```powershell
.\gradlew.bat build
```

In IntelliJ IDEA, open the repository as a Gradle project, set the Gradle JVM
to JDK 25, then run an example's `run` task from the Gradle tool window.

## Examples

### Java 21

See [Java 21 examples](java21/README.md) for run commands and feature notes.

| Feature | Example |
| --- | --- |
| Sequenced Collections | `:java21-sequenced-collections:run` - [guide](java21/sequenced-collections/README.md) |
| Record Patterns | `:java21-record-patterns:run` - [guide](java21/record-patterns/README.md) |
| Pattern Matching for `switch` | `:java21-pattern-matching-switch:run` - [guide](java21/pattern-matching-switch/README.md) |
| Virtual Threads | `:java21-virtual-threads:run` - [guide](java21/virtual-threads/README.md) |

### Java 25

See [Java 25 examples](java25/README.md) for run commands and feature notes.

| Feature | Example |
| --- | --- |
| Compact Source Files and Instance `main` Methods | `:java25-compact-source-files:run` - [guide](java25/compact-source-files/README.md) |
| Module Imports | `:java25-module-imports:run` - [guide](java25/module-imports/README.md) |
| Flexible Constructor Bodies | `:java25-flexible-constructor-bodies:run` - [guide](java25/flexible-constructor-bodies/README.md) |
| Scoped Values | `:java25-scoped-values:run` - [guide](java25/scoped-values/README.md) |

Each feature's README introduces the concept and gives its exact run command.
The Java sources include brief comments to explain the feature-specific parts.
