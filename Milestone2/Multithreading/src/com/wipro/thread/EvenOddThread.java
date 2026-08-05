package com.wipro.thread;

class EvenThread extends Thread {

    @Override
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}

class OddThread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 20; i += 2) {
            System.out.println(i);
        }
    }
}

public class EvenOddThread {

    public static void main(String[] args) {

        EvenThread even = new EvenThread();
        OddThread odd = new OddThread();

        even.start();

        try {
            even.join();   // Wait until even thread completes
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        odd.start();
    }
}