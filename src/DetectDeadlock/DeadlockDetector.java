package DetectDeadlock;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class DeadlockDetector {
    public static void main(String[] args) throws InterruptedException {
        ThreadMXBean bean = ManagementFactory.getThreadMXBean();

        while (true) {
            long[] deadlockedThreads = bean.findDeadlockedThreads();
            if (deadlockedThreads != null) {
                System.out.println("Deadlock detected!");
                for (long id : deadlockedThreads) {
                    System.out.println("Thread ID: " + id);
                }
                break;
            }
            Thread.sleep(1000);
        }
    }
}

