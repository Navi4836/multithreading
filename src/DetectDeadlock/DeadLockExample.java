package DetectDeadlock;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class DeadLockExample {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println(Thread.currentThread().getName() + " acquired lock1");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            synchronized (lock2) {
                System.out.println(Thread.currentThread().getName() + " acquired lock2");
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            System.out.println(Thread.currentThread().getName() + " acquired lock2");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
            }
            synchronized (lock1) {
                System.out.println(Thread.currentThread().getName() + " acquired lock1");
            }
        }
    }

    public static void main(String[] args) {
        DeadLockExample obj = new DeadLockExample();
        new Thread(obj::method1, "Thread-1").start();
        new Thread(obj::method2, "Thread-2").start();

        ThreadMXBean bean = ManagementFactory.getThreadMXBean();

        while (true) {
            long[] deadlockedThreads = bean.findDeadlockedThreads();
            if (deadlockedThreads != null) {
                System.out.println("Deadlock detected!");
                for (long id : deadlockedThreads) {
                    System.out.println("Thread ID: " + id);
                }
                break;
            }
            //Thread.sleep(1000);
        }
    }
}

