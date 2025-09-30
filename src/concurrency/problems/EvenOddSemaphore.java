package concurrency.problems;

import java.util.concurrent.Semaphore;

public class EvenOddSemaphore {
    private int n;
    private int value;
    private Semaphore even;
    private Semaphore odd;

    public EvenOddSemaphore(int n) {
        this.n = n;
        this.value = 1;
        odd = new Semaphore(1);
        even = new Semaphore(0);
    }

    public void printEven() throws InterruptedException {
        while (value <= n) {
            even.acquire();
            if (value <= n) {
                System.out.println("Even: " + value++);
            }
            odd.release();
        }
    }


    public void printOdd() throws InterruptedException {
        while (value <= n) {
            odd.acquire();
            if (value <= n) {
                System.out.println("Odd: " + value++);
            }
            even.release();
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


