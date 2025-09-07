package ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerLock {
    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public ProducerConsumerLock(int capacity) {
        this.capacity = capacity;
    }

    // Producer
    public void produce(int value) throws InterruptedException {
        lock.lock();
        try {
            while (buffer.size() == capacity) {
                notFull.await(); // wait if buffer full
            }
            buffer.add(value);
            System.out.println("Produced: " + value);
            notEmpty.signalAll(); // wake up consumers
        } finally {
            lock.unlock();
        }
    }

    // Consumer
    public int consume() throws InterruptedException {
        lock.lock();
        try {
            while (buffer.isEmpty()) {
                notEmpty.await(); // wait if buffer empty
            }
            int value = buffer.poll();
            System.out.println("Consumed: " + value);
            notFull.signalAll(); // wake up producers
            return value;
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        ProducerConsumerLock pc = new ProducerConsumerLock(5);

        Runnable producerTask = () -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    pc.produce(i);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable consumerTask = () -> {
            for (int i = 1; i <= 10; i++) {
                try {
                    pc.consume();
                    Thread.sleep(150);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        new Thread(producerTask, "Producer").start();
        new Thread(consumerTask, "Consumer").start();
    }
}

