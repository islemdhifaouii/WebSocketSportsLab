package org.example;

import org.glassfish.tyrus.server.Server;

public class SportsServer {
    public static void main(String[] args) {
        Server server = new Server("localhost", 8080, "/ws", null, SportsEndpoint.class);

        try {
            server.start();
            System.out.println("Sports WebSocket server started at ws://localhost:8080/ws/sports");

            // Start background thread for sports updates
            new SportsThread().start();

            // Keep main thread alive
            Thread.currentThread().join();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            server.stop();
            System.out.println("Server stopped.");
        }
    }
}
