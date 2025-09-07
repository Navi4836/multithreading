package concurrency;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierExample {

    public static void main(String[] args) {
        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("All threads reached barrier!"));

        for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                // stage 1 work
                try {
                    Thread.sleep(1000);
                    System.out.println("Stage 1 completed ! Waiting for other to complete");
                    barrier.await();
                    System.out.println("Game 2 Start stage 2");
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }
            }).start();
        }


       /* for (int i = 0; i < 3; i++) {
            new Thread(() -> {
                // stage 1 work
                try {
                    Thread.sleep(1000);
                    System.out.println("Game 2 Stage 1 completed ! Waiting for other to complete");
                    barrier.await();
                    System.out.println("Game 2 Start stage 2");
                } catch (InterruptedException | BrokenBarrierException e) {
                    throw new RuntimeException(e);
                }

            }).start();
        }*/
    }
}
