package concurrency.problems;

import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class FooBarAlternateCyclicBarrier {

    private int n;

    private CyclicBarrier barrier;

    public FooBarAlternateCyclicBarrier(int n) {
        this.n = n;
        this.barrier = new CyclicBarrier(2);
    }

    public void foo(Runnable printFoo) throws Exception {

        for (int i = 0; i < n; i++) {
            // printFoo.run() outputs "foo". Do not change or remove this line.
            printFoo.run();
            barrier.await();
        }
    }

    public void bar(Runnable printBar) throws Exception {

        for (int i = 0; i < n; i++) {
            barrier.await();
            // printBar.run() outputs "bar". Do not change or remove this line.
            printBar.run();
        }
    }

    public static void main(String[] args) {
        FooBarAlternateCyclicBarrier fooBarAlternate = new FooBarAlternateCyclicBarrier(2);

        Thread t1 = new Thread(() -> {
            try {
                fooBarAlternate.foo(() -> System.out.print("foo"));
            } catch (Exception e) {
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                fooBarAlternate.bar(() -> System.out.print("bar"));
            } catch (Exception e) {
            }
        });

        t1.start();
        t2.start();
    }
}
