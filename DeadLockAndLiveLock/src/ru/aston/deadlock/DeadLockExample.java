package ru.aston.deadlock;

public class DeadLockExample {
    public static void main(String[] args) {
        DeadLock deadLock = new DeadLock();

        Thread thread1 = deadLock.createThread1();
        Thread thread2 = deadLock.createThread2();

        thread1.start();
        thread2.start();
    }
}
