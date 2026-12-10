# Java 21

These examples demonstrate features available as final features in Java 21.
The Gradle build compiles them with `--release 21`. Run one from the repository
root with the included Gradle Wrapper and JDK 25 or newer:

```powershell
.\gradlew.bat :java21-sequenced-collections:run
.\gradlew.bat :java21-record-patterns:run
.\gradlew.bat :java21-pattern-matching-switch:run
.\gradlew.bat :java21-virtual-threads:run
```

Each task builds and runs only its own example.
