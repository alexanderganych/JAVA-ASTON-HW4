package ru.aston.deadlock;

public class DeadLock {
    private static final Object LOCK1 = new Object();
    private static final Object LOCK2 = new Object();

    public Thread createThread1() {
        Thread thread1 = new Thread(() -> {
            synchronized (LOCK1) {
                System.out.println("Thread1 захватил LOCK1");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}

                synchronized (LOCK2) {
                    System.out.println("Thread1 захватил LOCK2");
                }
            }
        });
        return thread1;
    }

    public Thread createThread2() {
        Thread thread2 = new Thread(() -> {
            synchronized (LOCK2) {
                System.out.println("Thread2 захватил LOCK2");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}

                synchronized (LOCK1) {
                    System.out.println("Thread2 захватил LOCK1");
                }
            }
        });
        return thread2;
    }

}
