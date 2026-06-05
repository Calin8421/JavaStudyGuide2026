package studyguide.guide;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/** Demonstrates ExecutorService, Callable/Future, and ForkJoin in labeled blocks. */
public class ConcurrencyDemo {
    public static void run() throws InterruptedException, ExecutionException {
        StudyPrinter.section("CONCURRENCY + EXECUTORS + CALLABLE/FUTURE + FORKJOIN");

        demonstrateExecutorService();
        demonstrateCallableAndFuture();
        demonstrateForkJoin();
    }

    private static void demonstrateExecutorService() throws InterruptedException {
        System.out.println("\n[1] EXECUTORSERVICE = manages worker threads for you");

        /*
         * Executors.newFixedThreadPool(2) creates a pool with 2 worker threads.
         * We submit Runnable tasks to it instead of creating Thread objects manually.
         */
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            /// THREAD1
            pool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println("Runnable task executed on thread: " + Thread.currentThread().getName());
                }
            });
            /// THREAD2
            pool.submit(new Runnable() {
                @Override
                public void run() {
                    System.out.println("Runnable task executed on thread: " + Thread.currentThread().getName());
                }
            });
        } finally {
            pool.shutdown();
            pool.awaitTermination(1, TimeUnit.SECONDS);
        }

        System.out.println("Main idea: ExecutorService separates task submission from thread management.");
    }

    private static void demonstrateCallableAndFuture() throws InterruptedException, ExecutionException {
        System.out.println("\n[2] CALLABLE + FUTURE = background task that returns a value");

        ExecutorService pool = Executors.newFixedThreadPool(1);
        try {
            /*
             * Callable<Integer> is like Runnable, but it returns a value.
             */
            Callable<Integer> task = new Callable<Integer>() {
                @Override
                public Integer call() {
                    return 40 + 2;
                }
            };

            /*
             * submit(task) starts the task and returns a Future.
             * future.get() waits until the result is ready.
             */
            Future<Integer> future = pool.submit(task);
            System.out.println("future.get() waited and returned: " + future.get());
        } finally {
            pool.shutdown();
            pool.awaitTermination(1, TimeUnit.SECONDS);
        }

        System.out.println("Main idea: Future represents a result that will exist later.");
    }

    private static void demonstrateForkJoin() {
        System.out.println("\n[3] FORKJOIN = split a big task into smaller recursive tasks");

        /*
         * SumTask extends RecursiveTask<Integer>.
         * It splits an int array range into smaller parts, then combines results.
         */
        int[] values = { 1, 2, 3, 4, 5, 6, 7, 8 };
        int sum = ForkJoinPool.commonPool().invoke(new SumTask(values, 0, values.length));

        System.out.println("SumTask added array {1,2,3,4,5,6,7,8}; result = " + sum);
        System.out.println("Main idea: ForkJoin is useful for divide-and-conquer algorithms.");
    }
}

