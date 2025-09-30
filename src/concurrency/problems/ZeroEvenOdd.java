package concurrency.problems;

import java.util.function.IntConsumer;

class ZeroEvenOdd {
    private int n;
    private int value;

    public ZeroEvenOdd(int n) {
        this.n = n;
        this.value = 1;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public synchronized void zero(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            printNumber.accept(0);
            System.out.println("waiting");
            wait();
            System.out.println("Notified");
        }
    }

    public synchronized void even(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            if (value % 2 == 1) {
                wait();
            } else {
                printNumber.accept(value);
                value++;
                notifyAll();
            }
        }
    }

    public synchronized void odd(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            if (value % 2 == 0) {
                wait();
            } else {
                printNumber.accept(value);
                value++;
                notifyAll();
            }
        }
    }

    public static void main(String[] args) {
        ZeroEvenOdd zeroEvenOdd = new ZeroEvenOdd(10);
        IntConsumer printer = (n) -> System.out.println(n);

        Thread zero = new Thread(
                () -> {
                    try {
                        zeroEvenOdd.zero(printer);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        Thread even = new Thread(
                () -> {
                    try {
                        zeroEvenOdd.even(printer);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        Thread odd = new Thread(
                () -> {
                    try {
                        zeroEvenOdd.odd(printer);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
        );

        zero.start();
        odd.start();
        even.start();

    }
}
