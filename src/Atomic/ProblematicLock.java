package Atomic;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

public class ProblematicLock {

    //private boolean locked = false;
    private AtomicBoolean locked = new AtomicBoolean(false);
    private AtomicLong counter = new AtomicLong(0);

    public void lock() {
        //counter.incrementAndGet()
        while (this.locked.compareAndSet(false, true)) {
            System.out.println(Thread.currentThread() + " waiting for other thread to unlock");
        }

        System.out.println(Thread.currentThread() + " obtained lock");
        //this.locked = true;
    }

    public void unlock() {
        this.locked.set(false);
        System.out.println(Thread.currentThread() + " released lock");
    }
}

class Main {

    public static void main(String[] args) {
        ProblematicLock lock = new ProblematicLock();
        Thread a = new Thread(() -> {
            try {
                lock.lock();
                Thread.sleep(3000);
                lock.unlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }, "A");
        Thread b = new Thread(() -> {
            try {
                lock.lock();
                Thread.sleep(3000);
                lock.unlock();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }, "B");
        a.start();
        b.start();
    }

}

