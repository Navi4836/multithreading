package concurrency;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchExample {
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);

        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                // simulate task
                latch.countDown();
                System.out.println(latch.getCount());
            }).start();
        }

        latch.await();
        System.out.println("Awaiting all");
    }
}


