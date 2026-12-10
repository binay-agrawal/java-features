import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Virtual threads are lightweight threads implemented by the Java runtime.
 *
 * They support high-throughput, thread-per-task designs, especially for
 * workloads that spend much of their time waiting. They are not intended to
 * make CPU-bound work execute faster, and do not replace platform threads for
 * every use case.
 *
 * They are especially useful for servers that handle many concurrent
 * blocking operations, such as waiting for database queries or HTTP calls,
 * while retaining straightforward thread-per-request code.
 */
class Main {
    public static void main(String[] args) throws Exception {
        // This executor creates a virtual thread for each submitted task.
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<String> first = executor.submit(Main::describeCurrentThread);
            Future<String> second = executor.submit(Main::describeCurrentThread);

            System.out.println(first.get());
            System.out.println(second.get());
        }
    }

    private static String describeCurrentThread() {
        // isVirtual() distinguishes virtual threads from platform threads.
        return Thread.currentThread() + " (virtual: "
                + Thread.currentThread().isVirtual() + ")";
    }
}
