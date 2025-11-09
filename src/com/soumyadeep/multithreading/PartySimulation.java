package com.soumyadeep.multithreading;

import java.util.concurrent.Semaphore;

class PartyGate
{
    private final Semaphore gate;

    PartyGate(int capacity)
    {
        gate  = new Semaphore(capacity);
    }

    public void enter(String personName) throws InterruptedException {
        System.out.println(personName + " is waiting at the gate");
        gate.acquire();
        System.out.println(personName + " has entered the party");
    }

    public void leave(String personName)
    {
        System.out.println(personName + " is leaving the Party");
        gate.release();
    }


}

class Person extends Thread
{
    private String name;
    private PartyGate gate;

    Person(String name,PartyGate gate)
    {
        this.name = name;
        this.gate = gate;
    }

    @Override
    public void run() {
        try {
            gate.enter(name);
            Thread.sleep((long) (Math.random() * 2000) + 500);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            gate.leave(name);
        }
    }
}

public class PartySimulation {

    public static void main(String[] args) {

        int capacity = 3;
        PartyGate gate = new PartyGate(capacity);

        int totalPeople = 10;
        for (int i = 0; i < totalPeople; i++) {
            String name = "Guest-" + i;
            new Person(name,gate).start();
        }
    }
}
