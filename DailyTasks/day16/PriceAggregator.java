
import java.util.*;
import java.util.concurrent.*;

public class PriceAggregator {

    // Simulate slow supplier
    static String fetchPrice(String supplier, int delay,
                             boolean shouldFail) throws Exception {

        Thread.sleep(delay);

        if (shouldFail) {
            throw new RuntimeException(supplier + " failed!");
        }

        return supplier + " price: Rs. 1000";
    }

    public static void main(String[] args) throws Exception {

        // 1. Sequential execution
        System.out.println("1. Sequential Execution");

        long start = System.currentTimeMillis();

        String[] suppliers = {"Supplier 1", "Supplier 2", "Supplier 3"};
        int[] delays = {1000, 2000, 1500};

        for (int i = 0; i < suppliers.length; i++) {
            try {
                String result = fetchPrice(
                        suppliers[i], delays[i], i == 2
                );
                System.out.println(result);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("Time: " +
                (System.currentTimeMillis() - start) + " ms");


        // 2. ExecutorService + Callable
        System.out.println("\n2. ExecutorService + Callable");

        start = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Callable<String>> tasks = new ArrayList<>();

        for (int i = 0; i < suppliers.length; i++) {
            final int index = i;

            tasks.add(() -> fetchPrice(
                    suppliers[index], delays[index], index == 2
            ));
        }

        List<Future<String>> futures = executor.invokeAll(tasks);

        for (Future<String> future : futures) {
            try {
                System.out.println(future.get());
            } catch (ExecutionException e) {
                System.out.println(e.getCause().getMessage());
            }
        }

        executor.shutdown();

        System.out.println("Time: " +
                (System.currentTimeMillis() - start) + " ms");


        // 3. CompletableFuture.allOf()
        System.out.println("\n3. CompletableFuture.allOf()");

        start = System.currentTimeMillis();

        CompletableFuture<String>[] results = new CompletableFuture[3];

        for (int i = 0; i < suppliers.length; i++) {
            final int index = i;

            results[i] = CompletableFuture.supplyAsync(() -> {
                try {
                    return fetchPrice(
                            suppliers[index], delays[index], index == 2
                    );
                } catch (Exception e) {
                    throw new CompletionException(e);
                }
            }).exceptionally(e -> {
                return suppliers[index] + " unavailable";
            });
        }

        CompletableFuture.allOf(results).join();

        for (CompletableFuture<String> result : results) {
            System.out.println(result.join());
        }

        System.out.println("Time: " +
                (System.currentTimeMillis() - start) + " ms");
    }
}

