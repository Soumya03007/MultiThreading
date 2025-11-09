package com.soumyadeep.multithreading;

public class IndependentThreadExample {

    public static void main(String[] args) {
        Thread t = new Thread(() -> {

            System.out.println("Running a separate thread : " + Thread.currentThread().getName());
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Task Interrupted",e);
            }
                System.out.println("Even after main thread ended this thread running ");
        });

        t.start();
        System.out.println("Main Thread ending...");
    }

}
