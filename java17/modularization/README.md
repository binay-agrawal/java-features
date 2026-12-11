# Java Platform Module System

The Java Platform Module System (JPMS), introduced in Java 9, lets an
application declare which packages it exposes and which other modules it
depends on. This example has a `com.example.greetings` library module that
exports its public API and a `com.example.app` module that requires and uses
that API. The library's unexported packages remain inaccessible to the app.

Run the app module from the repository root with JDK 17 or newer:

```powershell
.\gradlew.bat :java17-modularization-app:run
```

The Gradle app task resolves both modules and launches the app on the module
path. For a practical use case, modules help keep a larger application divided
into components with explicit APIs, such as a service module that exposes
operations to a separate command-line or web application.
