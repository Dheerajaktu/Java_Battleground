package threadingAndConcurrency.threadLocal;

public class ThreadLocalDemo {

    public static ThreadLocal<Integer> tl = ThreadLocal.withInitial(() -> 100);

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {
            tl.set(10);
            System.out.println("Thread 1: " + tl.get());
        });

        Thread t2 = new Thread(() -> {
            // tl.set(20);
            System.out.println("Thread 2: " + tl.get());
        });

        t1.start();
        t2.start();

        System.out.println("Main Thread: " + tl.get());

    }

}
