# Flexible Constructor Bodies

Java 25 allows a constructor to run certain statements before an explicit
`super(...)` or `this(...)` invocation. This example validates a constructor
argument before passing it to the superclass.

Run from the repository root with JDK 25 or newer:

```powershell
.\gradlew.bat :java25-flexible-constructor-bodies:run
```
