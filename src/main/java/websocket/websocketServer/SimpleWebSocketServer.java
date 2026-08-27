package websocket.websocketServer;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;
/*
* JDK provides a WebSocket client, but not a ready-to-use server implementation.
* That is why you use the third-party Java-WebSocket library for the server.
* */
public class SimpleWebSocketServer extends WebSocketServer {

    public static final int PORT = 8081;

    public SimpleWebSocketServer() {
        super(new InetSocketAddress(PORT));
    }

    public static void main(String[] args) {
        SimpleWebSocketServer server = new SimpleWebSocketServer();
        server.start();
    }

    @Override
    public void onOpen(WebSocket webSocket, ClientHandshake clientHandshake) {
        System.out.println("Connection opened " + webSocket.getRemoteSocketAddress());
    }

    @Override
    public void onClose(WebSocket webSocket, int i, String s, boolean b) {
        System.out.println("Connection closed " + webSocket.getRemoteSocketAddress());
    }

    @Override
    public void onMessage(WebSocket webSocket, String s) {
        System.out.println("Message received " + webSocket.getRemoteSocketAddress());
    }

    @Override
    public void onError(WebSocket webSocket, Exception e) {
        System.out.println("Error for " + webSocket.getRemoteSocketAddress());
    }

    @Override
    public void onStart() {
        System.out.println("Server listening on PORT: " + getPort());
    }
}
