package concurrency.correctness;

public class CoarseGrainLockingDemo {
    private static int counter = 0;


    private synchronized static void incrementCount(){
        System.out.println("Increameting Counter Via ::"+ Thread.currentThread().getName());
        counter++;
         System.out.println("Increameted Counter ::"+ Thread.currentThread().getName());
    }

    public static void main(String[] args) throws InterruptedException{
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                // counter++;
                incrementCount();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                // counter++;
                incrementCount();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected Value 2000:: " + counter);
    }

}
