package concurrency.problems;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Semaphore;
import java.util.function.IntConsumer;

public class ZeroEvenOddSemaphore {
    private int n;
    private int value;
    Semaphore zero;
    Semaphore even;
    Semaphore odd;

    public ZeroEvenOddSemaphore(int n) {
        this.n = n;
        this.value = 1;
        this.zero = new Semaphore(1);
        this.even = new Semaphore(0);
        this.odd = new Semaphore(0);
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public void zero(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            zero.acquire();
            if (value <= n) printNumber.accept(0);
            if (value % 2 == 0) {
                even.release();
            } else {
                odd.release();
            }
        }
    }

    public void even(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            even.acquire();
            if (value <= n && value % 2 == 0) {
                printNumber.accept(value);
                value++;
            }
            zero.release();
        }
    }

    public void odd(IntConsumer printNumber) throws InterruptedException {
        while (value <= n) {
            odd.acquire();
            if (value <= n && value % 2 == 1) {
                printNumber.accept(value);
                value++;
            }
            zero.release();
        }
    }

    public static void main(String[] args) {
        ZeroEvenOddSemaphore zeroEvenOdd = new ZeroEvenOddSemaphore(10);
        IntConsumer printer = (n) -> System.out.print(n);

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
