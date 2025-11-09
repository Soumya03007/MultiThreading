package com.soumyadeep.multithreading;


class Task extends Thread
{
    private final String taskName;
    public Task(String taskName)
    {
        this.taskName = taskName;
    }

    @Override
    public void run() {

        for (int i = 0; i < 5; i++) {
            System.out.println(taskName + " is Running " + "Priority: " + Thread.currentThread().getPriority());
        }
        try {
            Thread.sleep(2000); // simulate some work
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Task Interrupetd",e);
        }
        System.out.println(taskName + " has finished execution");
    }
}


public class SettingPriorityAmongThreads {

    public static void main(String[] args) {

        Task loggingThread = new Task("Logging Thread");
        Task userRequestThread = new Task("User Request Thread");
        Task maintenanceThread = new Task("Maintenance Thread");

        // Setting Priorities ( 10 = MAX , 1 = MIN , 5 = NORM)
        loggingThread.setPriority(Thread.MAX_PRIORITY);
        userRequestThread.setPriority(Thread.NORM_PRIORITY);
        maintenanceThread.setPriority(Thread.MIN_PRIORITY);


        loggingThread.start();
        userRequestThread.start();
        maintenanceThread.start();

        try {
            loggingThread.join();
            userRequestThread.join();
            maintenanceThread.join();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("All task finished");
        // Thread priorities are hints, not guarantees — they depend on OS scheduling.
    }
}
