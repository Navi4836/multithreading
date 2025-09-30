package concurrency.problems;

import org.w3c.dom.ls.LSOutput;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class FirstSecondThirdLock {
    private int stage = 1;
    private Lock lock = new ReentrantLock();
    private Condition cond = lock.newCondition();

    public FirstSecondThirdLock() {
    }

    public void first(Runnable printFirst) throws InterruptedException {
        //if(lock.tryLock()) System.out.println("lock acquired first");
        lock.lock();
        System.out.println("First Obtained lock");
        try {
            while (stage != 1) {
                cond.await();
            }
            Thread.sleep(1000);
            printFirst.run();
            stage = 2;
            cond.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void second(Runnable printSecond) throws InterruptedException {
        System.out.println("Second Waiting");
        lock.lock();
        System.out.println(lock.tryLock());
        System.out.println("2 Obtained lock");
        try {
            while (stage != 2) {
                cond.await();
            }
            printSecond.run();
            stage = 3;
            cond.signalAll();
        } finally {
            lock.unlock();
            lock.unlock();
        }
    }

    public void third(Runnable printThird) throws InterruptedException {
        System.out.println("Third Waiting");
        lock.lock();
        System.out.println("3 Obtained lock");
        try {
            while (stage != 3) {
                cond.await();
            }
            printThird.run();
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        FirstSecondThirdLock fstLock = new FirstSecondThirdLock();

        Thread t1 = new Thread( () -> {
            try {
                Runnable print = () -> System.out.println("First");
                fstLock.first(print);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread( () -> {
            try {
                Runnable print = () -> System.out.println("Second");
                fstLock.second(print);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t3 = new Thread( () -> {
            try {
                Runnable print = () -> System.out.println("Third");
                fstLock.third(print);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();
        t3.start();
    }
}
