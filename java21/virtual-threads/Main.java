import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Demonstrates starting one virtual thread per task with the JDK executor API.
 *
 * Virtual threads are lightweight threads managed by the Java runtime and
 * work well for tasks that spend time waiting. The example submits two tasks
 * and checks that each task runs on a virtual thread.
 */
class Main {
    public static void main(String[] args) throws Exception {
        // This executor starts a lightweight virtual thread for each submitted task.
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> first = executor.submit(Main::describeCurrentThread);
            Future<String> second = executor.submit(Main::describeCurrentThread);

            System.out.println(first.get());
            System.out.println(second.get());
        }
    }

    private static String describeCurrentThread() {
        // isVirtual() makes it clear these tasks are not platform threads.
        return Thread.currentThread() + " (virtual: "
                + Thread.currentThread().isVirtual() + ")";
    }
}
