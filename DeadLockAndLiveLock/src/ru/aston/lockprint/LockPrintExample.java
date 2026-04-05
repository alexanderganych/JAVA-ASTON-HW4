package ru.aston.lockprint;

public class LockPrintExample {
    public static void main(String[] args) {
        LockPrint lockPrint = new LockPrint();

        Thread thread1 = lockPrint.createThread1();
        Thread thread2 = lockPrint.createThread2();

        thread1.start();
        thread2.start();
    }
}
