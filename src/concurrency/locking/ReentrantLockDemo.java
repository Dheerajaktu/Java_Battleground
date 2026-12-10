package concurrency.locking;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockDemo {
    public static void main(String[] args) {

    }

}

class BankAccount {
    // Basically, in synchronise if thread doesn't get lock
    // then it can wait till infinite so this scenario may lead to system slow and
    // deadlock condition
    // So, problem is solved by ReentrantLock basically tryLock(timeout) provide
    // time out.
    //IMP: Same thread can aquire lock multiple times, without blocking itself. 

    private String id;
    private double balance;

    // true = Fair Lock (Jo thread pehle aaya usko pehle lock milega)
    private ReentrantLock lock = new ReentrantLock(true);

    public BankAccount(String id, double balance) {
        this.id = id;
        this.balance = balance;
    }

    public boolean transferMoney(BankAccount target, double amount) throws InterruptedException {
        if (this.lock.tryLock(1, TimeUnit.SECONDS)) {
            try {
                if (this.lock.tryLock(1, TimeUnit.SECONDS)) {
                    try {
                        if (this.balance >= amount) {
                            this.balance -= amount;
                            target.balance += amount;
                            System.out.println("Success: " + amount + " transferred!");
                            return true;
                        }
                    } finally {
                        target.lock.unlock(); // Compulsory!
                    }
                }
            } finally {
                this.lock.unlock();
            }
        }

        System.out.println("Deadlock avoided / Timeout: Try again later.");
        return false;

    }

}
