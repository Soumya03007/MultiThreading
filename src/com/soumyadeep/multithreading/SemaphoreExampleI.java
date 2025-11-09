package com.soumyadeep.multithreading;

import java.util.concurrent.Semaphore;

class SharedResource {

    private final Semaphore semaphore = new Semaphore(1);

    public void accessResource(String threadName)
    {
        try {
            semaphore.acquire();
            System.out.println(threadName + "acquired the permit");
            Thread.sleep(2000);
            System.out.println(threadName + "released the permit");

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            semaphore.release();
        }
    }
}

public class SemaphoreExampleI {

    public static void main(String[] args) {

        SharedResource resource = new SharedResource();
        for (int i = 0; i < 3; i++) {
            String threadName = "Thread-" + i;
            new Thread(()-> resource.accessResource(threadName)).start();
        }
    }

}
