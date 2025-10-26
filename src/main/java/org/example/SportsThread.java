package org.example;

public class SportsThread extends Thread {

    private int updateNumber = 1; // Counter for messages

    @Override
    public void run() {
        try {
            while (true) {
                String message = "Sports Update #" + updateNumber + ": New match event!";
                System.out.println("Sending: " + message);
                SportsEndpoint.broadcast(message); // send to all clients
                updateNumber++;
                Thread.sleep(5000); // wait 5 seconds before next update
            }
        } catch (InterruptedException e) {
            System.out.println("SportsThread interrupted.");
        }
    }
}
