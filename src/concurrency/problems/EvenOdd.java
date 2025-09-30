package concurrency.problems;

import java.lang.invoke.VarHandle;

public class EvenOdd {
    private int n;
    private int value;

    public EvenOdd(int n) {
        this.n = n;
        this.value = 1;
    }

    public synchronized void printEven() throws InterruptedException {
        while (value <= n) {
            if (value % 2 == 1) {
                wait();
            } else {
                System.out.println("Even: " + value);
                value++;
                notify();
            }
        }
    }


    public synchronized void printOdd() throws InterruptedException {
        while (value <= n) {
            if (value % 2 == 0) {
                wait();
            } else {
                System.out.println("Odd: " + value);
                value++;
                notify();
            }
        }
    }


    public static void main(String[] args) {

        EvenOdd evenOdd = new EvenOdd(10);

        Thread t1 = new Thread(() -> {
            try {
                evenOdd.printEven();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                evenOdd.printOdd();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();
    }
}

