package com.wipro.thread;

import java.util.Random;

public class ColourThread implements Runnable {

    @Override
    public void run() {

        String[] colours = {
                "white", "blue", "black", "green", "red", "yellow"
        };

        Random random = new Random();

        while (true) {

            int index = random.nextInt(colours.length);

            System.out.println(colours[index]);

            if (colours[index].equals("red")) {
                System.out.println("Red found. Stopping...");
                break;
            }
        }
    }

    public static void main(String[] args) {

        Thread t = new Thread(new ColourThread());

        t.start();

    }
}