# Java Features

Small, standalone examples of features introduced in Java 21 and Java 25. Each
feature lives in its own directory, so you can read and run it without building
the other examples or installing a project-wide build tool.

## Requirements

- A JDK 21 or newer for the `java21` examples.
- A JDK 25 or newer for the `java25` examples.

Use the JDK version named by the example directory when learning a feature.
Running a Java 21 example on a newer JDK is supported too.

## Run an example

From the repository root, run one source file at a time:

```powershell
java --source 21 java21\sequenced-collections\Main.java
java --source 25 java25\compact-source-files\Main.java
```

Replace the feature directory with any example listed below. On JDK 21, the
first command can also be written as `java java21\sequenced-collections\Main.java`.
The explicit `--source` option makes the language level clear and is useful
when using a newer JDK to run an older example.

## Examples

### Java 21

See [Java 21 examples](java21/README.md) for run commands and feature notes.

| Feature | Example |
| --- | --- |
| Sequenced Collections | [java21/sequenced-collections](java21/sequenced-collections/README.md) |
| Record Patterns | [java21/record-patterns](java21/record-patterns/README.md) |
| Pattern Matching for `switch` | [java21/pattern-matching-switch](java21/pattern-matching-switch/README.md) |
| Virtual Threads | [java21/virtual-threads](java21/virtual-threads/README.md) |

### Java 25

See [Java 25 examples](java25/README.md) for run commands and feature notes.

| Feature | Example |
| --- | --- |
| Compact Source Files and Instance `main` Methods | [java25/compact-source-files](java25/compact-source-files/README.md) |
| Module Imports | [java25/module-imports](java25/module-imports/README.md) |
| Flexible Constructor Bodies | [java25/flexible-constructor-bodies](java25/flexible-constructor-bodies/README.md) |
| Scoped Values | [java25/scoped-values](java25/scoped-values/README.md) |

Each feature's README introduces the concept and gives its exact run command.
The Java sources include brief comments to explain the feature-specific parts.
