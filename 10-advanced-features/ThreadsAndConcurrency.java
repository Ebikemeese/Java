/**
 * W3Schools Java Tutorial: Java Threads and Concurrency
 * Threads allow a program to operate more efficiently by doing multiple things at the same time.
 * Threads can be used to perform complicated tasks in the background without stopping the main program.
 *
 * Two ways to create a thread:
 * 1. Extending the Thread class and overriding its run() method.
 * 2. Implementing the Runnable interface and passing it to a Thread object.
 */

// Method 1: Extending Thread class
class ThreadByExtension extends Thread {
    @Override
    public void run() {
        System.out.println("Thread running (Extending Thread): " + Thread.currentThread().getName());
    }
}

// Method 2: Implementing Runnable interface
class ThreadByRunnable implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread running (Implementing Runnable): " + Thread.currentThread().getName());
    }
}

// Synchronized Counter to avoid Concurrency problems
class SynchronizedCounter {
    private int count = 0;

    public synchronized void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

public class ThreadsAndConcurrency {
    public static void main(String[] args) throws InterruptedException {
        // 1. Running Thread by Extension
        ThreadByExtension thread1 = new ThreadByExtension();
        thread1.start(); // start() invokes run() in a separate call stack

        // 2. Running Thread by Runnable
        ThreadByRunnable runnable = new ThreadByRunnable();
        Thread thread2 = new Thread(runnable);
        thread2.start();

        // 3. Thread Methods: isAlive(), sleep(), join()
        System.out.println("Is thread1 alive? " + thread1.isAlive());

        // Wait for thread1 and thread2 to finish
        thread1.join();
        thread2.join();

        // 4. Concurrency & Synchronization Demonstration
        SynchronizedCounter counter = new SynchronizedCounter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nFinal synchronized counter value (Expected 2000): " + counter.getCount());
    }
}
