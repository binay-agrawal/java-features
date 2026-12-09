# Virtual Threads

Virtual threads are lightweight threads suited to tasks that spend time
waiting. This example starts a separate virtual thread for each task and
collects the results through `Future`.

Run from the repository root:

```powershell
java --source 21 java21\virtual-threads\Main.java
```
