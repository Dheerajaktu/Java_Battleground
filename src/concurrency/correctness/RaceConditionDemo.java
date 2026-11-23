package concurrency.correctness;

public class RaceConditionDemo {
    private static int counter = 0;// shared data 

    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                counter++;
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 1000; i++) {
                counter++;
            }
        });


        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected Value 2000:: "+ counter);

    }

}
