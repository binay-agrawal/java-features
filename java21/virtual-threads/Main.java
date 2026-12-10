import java.util.concurrent.Executors;
import java.util.concurrent.Future;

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
