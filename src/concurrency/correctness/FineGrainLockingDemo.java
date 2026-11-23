package concurrency.correctness;

public class FineGrainLockingDemo {
    private static int accountA= 10;
    private static int accountB = 10;

    private final static Object lockA = new Object();
    private final static Object lockB = new Object();

    private synchronized static void updateAccount(String accountName, int newBalance) {
        System.out
                .println("Updating " + accountName + " to " + newBalance + " via " + Thread.currentThread().getName());
        if ("a".equals(accountName)) {
            synchronized (lockA) {
                accountA = newBalance;
            }
        } else {
            synchronized (lockB) {
                accountB = newBalance;
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                // counter++;
                updateAccount("a", 20);
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 5; i++) {
                // counter++;
                updateAccount("b", 30);
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Balance of accountA:: "+ accountA);
        System.out.println("Final Balance of accountB:: "+ accountB);

    }

}
