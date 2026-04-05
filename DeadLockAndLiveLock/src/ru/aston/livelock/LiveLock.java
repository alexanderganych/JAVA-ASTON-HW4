package ru.aston.livelock;

public class LiveLock {
    private static final Object LOCK = new Object();
    private static volatile boolean thread1Active = true;

    public Thread createThread1() {
        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (!thread1Active) {
                        try {
                            System.out.println("Thread1 уступает место потоку 2");
                            LOCK.wait();
                        } catch (InterruptedException e) {
                        }
                    }
                    System.out.println("Thread1 работает");
                    thread1Active = false;
                    LOCK.notify();
                }
            }
        });
        return thread1;
    }

    public Thread createThread2() {
        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (thread1Active) {
                        try {
                            System.out.println("Thread2 уступает место потоку 1");
                            LOCK.wait();
                        } catch (InterruptedException e) {
                        }
                    }
                    System.out.println("Thread2: работает");
                    thread1Active = true;
                    LOCK.notify();
                }
            }
        });
        return thread2;
    }
}
