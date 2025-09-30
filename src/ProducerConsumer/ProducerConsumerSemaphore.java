package ProducerConsumer;

import java.util.*;
import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class ProducerConsumerSemaphore {

    Semaphore full;
    Semaphore empty;
    Queue<Integer> buffer;
    ReentrantLock lock;

    public ProducerConsumerSemaphore(int capacity) {
        full = new Semaphore(0);
        empty = new Semaphore(capacity);
        buffer = new ArrayDeque<>(capacity);
        lock = new ReentrantLock();
    }

    public void produce(int value) throws InterruptedException {
        while (true) {
            empty.acquire();
            lock.lock();
            buffer.offer(value);
            System.out.println("Produced " + value);
            Thread.sleep(1000);
            lock.unlock();
            full.release();
        }
    }

    public void consume() throws InterruptedException {
        while (true) {
            full.acquire();
            lock.lock();
            Integer item = buffer.poll();
            System.out.println("Consumed " + item);
            // Thread.sleep(1000);
            lock.unlock();
            empty.release();
        }
    }

    public static void main(String[] args) {
        int capacity = 2;
        ProducerConsumerSemaphore semaphore = new ProducerConsumerSemaphore(capacity);

        int noOfProducers = capacity;
        int noOfConsumers = 2;
        Random random = new Random();

        List<Thread> producers = new ArrayList<>();
        List<Thread> consumers = new ArrayList<>();
        for (int i = 1; i <= noOfProducers; i++) {
            Thread producer = new Thread(() -> {
                try {
                    semaphore.produce(random.nextInt(1000));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            // producer.setDaemon(true);
            producers.add(producer);
        }

        for (int i = 1; i <= noOfConsumers; i++) {
            Thread consume = new Thread(() -> {
                try {
                    semaphore.consume();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            //consume.setDaemon(true);
            consumers.add(consume);
        }

        for (Thread t : producers) {
            t.start();
        }
        for (Thread t : consumers) {
            t.start();
        }
    }
}
