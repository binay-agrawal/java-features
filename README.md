# Java Features

Small, standalone examples of features introduced in Java 17, Java 21, and
Java 25. Each feature lives in its own directory and can be run without
building the other examples. The JPMS sample uses a separate app and library
module to demonstrate module dependencies and encapsulation.

## Requirements

- JDK 25 or newer to build all examples with Gradle.
- JDK 17 or newer to run Java 17 examples; JDK 21 or newer for Java 21
  examples; JDK 25 or newer for Java 25 examples.
- No separate Gradle installation is needed; use the included Gradle Wrapper.

Each example compiles against the Java release matching its directory. The
Java 17 examples use `--release 17`, Java 21 examples use `--release 21`, and
Java 25 examples use `--release 25`.

## Run examples

From the repository root, run an individual example:

```powershell
.\gradlew.bat :java17-sealed-classes:run
.\gradlew.bat :java21-sequenced-collections:run
.\gradlew.bat :java25-compact-source-files:run
```

Use the corresponding task name from the feature tables below to run another
example. To compile and test every example, run:

```powershell
.\gradlew.bat build
```

In IntelliJ IDEA, open the repository as a Gradle project, set the Gradle JVM
to JDK 25 to build all examples (or JDK 17 when only running Java 17 examples),
then run an example's `run` task from the Gradle tool window.

## Examples

### Java 17

See [Java 17 examples](java17/README.md) for run commands and feature notes.

| Feature | Example |
| --- | --- |
| Sealed Classes | `:java17-sealed-classes:run` - [guide](java17/sealed-classes/README.md) |
| Pattern Matching for `instanceof` | `:java17-pattern-matching-instanceof:run` - [guide](java17/pattern-matching-instanceof/README.md) |
| Records | `:java17-records:run` - [guide](java17/records/README.md) |
| Random Generator API | `:java17-random-generator:run` - [guide](java17/random-generator/README.md) |
| Java Platform Module System (JPMS) | `:java17-modularization-app:run` - [guide](java17/modularization/README.md) |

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
