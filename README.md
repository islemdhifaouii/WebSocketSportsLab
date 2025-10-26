# WebSocketSportsLab

## Description
WebSocket Sports Lab: server broadcasts sports updates to multiple clients automatically using a background thread.

## How to Run

### Server
1. Run `SportsServer.java`.
2. Server listens at `ws://localhost:8080/ws/sports`.

### Client
1. Run `ClientApp.java` (you can run multiple clients simultaneously).
2. Clients display periodic sports updates automatically.

## Dependencies
- Maven project
- Jakarta WebSocket API
- Tyrus Server/Client
