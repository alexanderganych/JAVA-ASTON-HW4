package ru.aston.livelock;

public class LiveLockExample {
    public static void main(String[] args) {
        LiveLock liveLock = new LiveLock();

        Thread thread1 = liveLock.createThread1();
        Thread thread2 = liveLock.createThread2();

        thread1.start();
        thread2.start();
    }
}
