package concurrency.locking;

public class SynchronisedLockingDemo {

}


class SimpleAccount {
    private double balance = 100;

        // Object-level lock ('this' par lock lagta hai)
        public synchronized void withdraw(double amount){
            if(balance >= amount){
                balance -= amount;
                System.out.println("Withdrawn: " + amount + ", Left: " + balance);
            }
        }


}