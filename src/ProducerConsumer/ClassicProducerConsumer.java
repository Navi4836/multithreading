package ProducerConsumer;

import java.util.LinkedList;
import java.util.Queue;


public class ClassicProducerConsumer {
    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;

    public ClassicProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    // Producer
    public void produce(int value) throws InterruptedException {
        synchronized (this) {
            while (buffer.size() == capacity) {
                wait(); // buffer full → wait
            }
            buffer.add(value);
            System.out.println("Produced: " + value);
            notifyAll(); // wake up consumers
        }
    }

    // Consumer
    public int consume() throws InterruptedException {
        synchronized (this) {
            while (buffer.isEmpty()) {
                wait(); // buffer empty → wait
            }
            int value = buffer.poll();
            System.out.println("Consumed: " + value);
            notifyAll(); // wake up producers
            return value;
        }
    }

    public static void main(String[] args) {
        ClassicProducerConsumer pc = new ClassicProducerConsumer(5);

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
                    Thread.sleep(150);
                    pc.consume();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        new Thread(producerTask, "Producer").start();
        new Thread(consumerTask, "Consumer").start();
    }
}

