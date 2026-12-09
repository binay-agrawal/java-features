# Flexible Constructor Bodies

Java 25 allows a constructor to run certain statements before an explicit
`super(...)` or `this(...)` invocation. This example validates a constructor
argument before passing it to the superclass.

Run from the repository root:

```powershell
java --source 25 java25\flexible-constructor-bodies\Main.java
```
