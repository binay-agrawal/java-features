# Virtual Threads

Virtual threads are lightweight threads suited to tasks that spend time
waiting. This example starts a separate virtual thread for each task and
collects the results through `Future`.

Run from the repository root with JDK 25 or newer:

```powershell
.\gradlew.bat :java21-virtual-threads:run
```
