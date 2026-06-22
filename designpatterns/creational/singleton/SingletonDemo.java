package designpatterns.creational.singleton;

/*
 * Singleton Design Pattern — six ways to build one in Java.
 *
 * Run: java SingletonDemo.java
 *
 * Each class below is one strategy, ordered from naive -> production-grade.
 * Read the theory in README.md for when to use which.
 */

// 1. Eager Initialization
//    Instance built at class-load time. Simple, thread-safe by the JVM.
//    Downside: created even if never used (wasted memory for heavy objects).
class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {}

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }
}

// 2. Lazy Initialization (NOT thread-safe)
//    Built on first call. Two threads can both see null and create two objects.
//    Fine for single-threaded code only.
class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {}

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

// 3. Synchronized method (thread-safe, slow)
//    Correct, but every call locks even after the instance exists.
class SingleLockSingleton {
    private static SingleLockSingleton instance;

    private SingleLockSingleton() {}

    public static synchronized SingleLockSingleton getInstance() {
        if (instance == null) {
            instance = new SingleLockSingleton();
        }
        return instance;
    }
}

// 4. Double-Checked Locking (thread-safe, fast)
//    Lock only on the first creation. `volatile` prevents returning a
//    half-constructed object due to instruction reordering.
class DoubleLockSingleton {
    private static volatile DoubleLockSingleton instance;

    private DoubleLockSingleton() {}

    public static DoubleLockSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleLockSingleton.class) {
                if (instance == null) {
                    instance = new DoubleLockSingleton();
                }
            }
        }
        return instance;
    }
}

// 5. Bill Pugh (Initialization-on-demand holder idiom) — recommended
//    Lazy AND thread-safe with no locking. The holder class loads only when
//    getInstance() is first called; class loading is thread-safe by spec.
class BillPughSingleton {
    private BillPughSingleton() {}

    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

// 6. Enum (most robust)
//    Thread-safe, serialization-safe, and reflection-proof for free.
//    Effective Java's preferred approach.
enum EnumSingleton {
    INSTANCE;

    public void doSomething() {
        System.out.println("EnumSingleton doing work...");
    }
}

public class SingletonDemo {
    public static void main(String[] args) {
        // Bill Pugh — the everyday recommendation
        BillPughSingleton bp1 = BillPughSingleton.getInstance();
        BillPughSingleton bp2 = BillPughSingleton.getInstance();
        System.out.println("BillPugh same instance? " + (bp1 == bp2));

        // Double-checked locking
        DoubleLockSingleton dcl = DoubleLockSingleton.getInstance();
        System.out.println("DoubleLock instance: " + dcl);

        // Enum — the most bullet-proof
        EnumSingleton.INSTANCE.doSomething();
    }
}