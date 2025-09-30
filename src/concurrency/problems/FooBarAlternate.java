package concurrency.problems;

import java.util.concurrent.Semaphore;

public class FooBarAlternate {

    private int n;

    private Semaphore foo;
    private Semaphore bar;

    public FooBarAlternate(int n) {
        this.n = n;
        this.foo = new Semaphore(1);
        this.bar = new Semaphore(0);
    }

    public void foo(Runnable printFoo) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            foo.acquire();
            // printFoo.run() outputs "foo". Do not change or remove this line.
            printFoo.run();
            bar.release();
        }
    }

    public void bar(Runnable printBar) throws InterruptedException {

        for (int i = 0; i < n; i++) {
            bar.acquire();
            // printBar.run() outputs "bar". Do not change or remove this line.
            printBar.run();
            foo.release();
        }
    }

    public static void main(String[] args) {
        FooBarAlternate fooBarAlternate = new FooBarAlternate(2);

        Thread t1 = new Thread(() -> {
            try {
                fooBarAlternate.foo(() -> System.out.print("foo"));
            } catch (InterruptedException e) {
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                fooBarAlternate.bar(() -> System.out.print("bar"));
            } catch (InterruptedException e) {
            }
        });

        t1.start();
        t2.start();
    }

}