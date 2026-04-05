package ru.aston.lockprint;

public class LockPrint {
    private static final Object LOCK = new Object();
    private static volatile boolean isThread1Turn = true;

    public Thread createThread1() {
        return new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (!isThread1Turn) {
                        try {
                            LOCK.wait();
                        } catch (InterruptedException e) {}
                    }
                    System.out.print("1 ");
                    isThread1Turn = false;
                    LOCK.notify();
                }
            }
        });
    }

    public Thread createThread2() {
        return new Thread(() -> {
            while (true) {
                synchronized (LOCK) {
                    while (isThread1Turn) {
                        try {
                            LOCK.wait();
                        } catch (InterruptedException e) {}
                    }
                    System.out.print("2 ");
                    isThread1Turn = true;
                    LOCK.notify();
                }
            }
        });
    }
}
