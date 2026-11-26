package javaDesignPatterns;

public class SingletonPatternDemo {

}

/* Eager Initlization */
class DemoEager {
    private static DemoEager instance = new DemoEager();

    private DemoEager() {
    }

    public static DemoEager getInstance() {
        if (instance == null) {
            instance = new DemoEager();
        }
        return instance;
    }
}

/* Lazy Initlization */
class DemoLazy {
    private static DemoLazy instance = null;

    private DemoLazy() {
    }

    public static DemoLazy getInstance() {
        if (instance == null) {
            instance = new DemoLazy();
        }
        return instance;
    }
}

/*
 * Followups
 * 1 - What if getInstance() method call by two thread at same time.
 * Answer - So handle this we can create thread safe singleton class
 */

class ThreadSafeDemo {
    private static ThreadSafeDemo instance = null;

    private ThreadSafeDemo() {
    };

    public static synchronized ThreadSafeDemo getInstance() {
        if (instance == null) {
            instance = new ThreadSafeDemo();
        }
        return instance;
    }
}

/* Double Checked Locking -- */

class DoubleCheckedLockingDemo {
    private static volatile DoubleCheckedLockingDemo instance;

    private DoubleCheckedLockingDemo() {
    };

    public static DoubleCheckedLockingDemo getInstance() {

        if (instance == null) {
            synchronized (DoubleCheckedLockingDemo.class) {
                if (instance == null) {
                    instance = new DoubleCheckedLockingDemo();
                }
            }
        }
        return instance;
    }
}

/* Bil Pugh (Static Holder) */
// Here - JVM class initialization guarantees thread safety.
class ConfigManagerDemo {

    private ConfigManagerDemo() {
    };

    private static class Holder {
        private static final ConfigManagerDemo INSTANCE = new ConfigManagerDemo();
    }

    public static ConfigManagerDemo getInstance() {
        return Holder.INSTANCE;
    }

}
