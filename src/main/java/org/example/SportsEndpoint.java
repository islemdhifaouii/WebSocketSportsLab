package org.example;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@ServerEndpoint("/sports")
public class SportsEndpoint {

    // A thread-safe set to store all connected sessions
    private static final Set<Session> sessions =
            Collections.synchronizedSet(new HashSet<>());

    @OnOpen
    public void onOpen(Session session) {
        sessions.add(session); // Add client to set
        System.out.println("Client connected: " + session.getId());
        broadcast("New client joined: " + session.getId());
    }

    @OnClose
    public void onClose(Session session) {
        sessions.remove(session); // Remove client from set
        System.out.println("Client disconnected: " + session.getId());
        broadcast("Client left: " + session.getId());
    }

    // Send a message to all connected clients
    public static void broadcast(String message) {
        synchronized (sessions) {
            for (Session session : sessions) {
                try {
                    session.getBasicRemote().sendText(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
