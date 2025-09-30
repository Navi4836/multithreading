package concurrency.problems;

public class FooBarWaitNotify {

    private int n;
    private boolean fooTurn = true;

    public FooBarWaitNotify(int n) {
        this.n = n;
    }

    // Not work as thread A is fast after barrier B releases so it prints foofoobarbar

    public synchronized void foo(Runnable printFoo) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            while (!fooTurn) {
                wait();
            }
            printFoo.run();   // print "foo"
            fooTurn = false;  // switch to bar
            notifyAll();
        }
    }

    public synchronized void bar(Runnable printBar) throws InterruptedException {
        for (int i = 0; i < n; i++) {
            while (fooTurn) {
                wait();
            }
            printBar.run();   // print "bar"
            fooTurn = true;   // switch to foo
            notifyAll();
        }
    }

    public static void main(String[] args) {
        FooBarWaitNotify fooBarAlternate = new FooBarWaitNotify(2);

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
