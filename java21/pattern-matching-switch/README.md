# Pattern Matching for `switch`

Java 21 makes pattern matching for `switch` a final feature. A switch can
dispatch on the runtime type, bind a matching value, and use a `when` guard.
The sealed hierarchy makes the switch exhaustive.

Run from the repository root:

```powershell
java --source 21 java21\pattern-matching-switch\Main.java
```
