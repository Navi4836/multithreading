package Volatile;


public class VolatileExample {
    private static volatile boolean running = true;

    public static void main(String[] args) {
        new Thread(() -> {
            while (running) {
                // busy work
            }
            System.out.println("Stopped");
        }).start();

        try { Thread.sleep(1000); } catch (Exception e) {}
        running = false; // main thread updates
    }
}
