package concurrency.correctness;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicVariablesDemo {

    private static AtomicInteger counter = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                counter.getAndIncrement();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                counter.getAndIncrement();
            }
        });


        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected Value 2000:: "+ counter);

    }

}
