package concurrency.correctness;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ThreadConfinmentDemo {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService exectors = Executors.newFixedThreadPool(2);

        Future<Integer> result1 = exectors.submit(() -> {
            int counter = 0;
            for (int i = 1; i <= 1000; i++) {
                counter++;
            }
            return counter;
        });

        Future<Integer> result2 = exectors.submit(() -> {
            int counter = 0;
            for (int i = 1; i <= 1000; i++) {
                counter++;
            }
            return counter;
        });

        int mainCounter = result1.get() + result2.get();
        exectors.shutdown();

        System.out.println("Expected Value 2000:: " + mainCounter);
    }

}
