package Volatile;

class SharedData {
    volatile int data = 0;
}

class Writer extends Thread {
    private SharedData shared;

    Writer(SharedData shared) {
        this.shared = shared;
    }

    public void run() {
        shared.data = 10; // Write
        System.out.println("Value updated to 10");
    }
}

class Reader extends Thread {
    private SharedData shared;

    Reader(SharedData shared) {
        this.shared = shared;
    }

    public void run() {
        while (shared.data == 0) {
            // Waiting for update
        }
        System.out.println("Read value: " + shared.data);
    }
}

public class HappensBeforeExample {
    public static void main(String[] args) throws InterruptedException {
        SharedData shared = new SharedData();
        Reader reader = new Reader(shared);
        reader.start();
        Thread.sleep(100);
        new Writer(shared).start();
    }
}
