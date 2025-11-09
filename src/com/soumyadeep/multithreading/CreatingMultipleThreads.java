package com.soumyadeep.multithreading;

public class CreatingMultipleThreads {

    public void createThreads()
    {
        for (int i = 0; i < 20; i++) {
            new MyThread().start();
        }
    }

    public static void main(String[] args) {
        new CreatingMultipleThreads().createThreads();
    }

}
