package org.example;

import jakarta.websocket.*;

import java.net.URI;

@ClientEndpoint
public class ClientApp {

    @OnOpen
    public void onOpen(Session session) {
        System.out.println("Connected to Sports Server: " + session.getId());
    }

    @OnMessage
    public void onMessage(String message) {
        System.out.println(message);
    }

    @OnClose
    public void onClose(Session session) {
        System.out.println("Disconnected from server: " + session.getId());
    }

    public static void main(String[] args) throws Exception {
        WebSocketContainer container = ContainerProvider.getWebSocketContainer();
        container.connectToServer(ClientApp.class, new URI("ws://localhost:8080/ws/sports"));

        // Keep client alive indefinitely
        Thread.currentThread().join();
    }
}
