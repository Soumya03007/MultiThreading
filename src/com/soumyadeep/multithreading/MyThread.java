package com.soumyadeep.multithreading;

public class MyThread extends Thread{

    @Override
    public void run() {
        System.out.println(Thread.currentThread().threadId());
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().getState());
    }

    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread();
        System.out.println(t1.getState()); // NEW
        t1.start(); // RUNNABLE
        //t1.join(); // the main thread waits for t1 to complete
        //Thread.yield(); // this hints the main thread is willing to pause briefly, allowing the child to run.
        //Thread.sleep(2000); // Pause main thread briefly to let child threads run first
        System.out.println(Thread.currentThread().getName());
        System.out.println(Thread.currentThread().threadId());
        System.out.println(Thread.currentThread().getState());
        System.out.println(t1.getState()); // TERMINATED
    }
}
