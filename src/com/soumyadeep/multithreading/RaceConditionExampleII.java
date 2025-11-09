package com.soumyadeep.multithreading;

public class RaceConditionExampleII {

    private int counter;

    public synchronized void increment() {
            counter++;
    }

    /*

    public void increment() {
        synchronized(this) {
            counter++;
        }
    }

     */


    public static void main(String[] args) throws InterruptedException {

        RaceConditionExampleII rc = new RaceConditionExampleII();

        Thread t1 = new Thread(()->{

            for (int i = 0; i < 10000; i++) {
                rc.increment();
            }
        });

        Thread t2 = new Thread(()->{

            for (int i = 0; i < 10000; i++) {
                rc.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final value of counter ( with sync) : " + rc.counter);

    }

}
