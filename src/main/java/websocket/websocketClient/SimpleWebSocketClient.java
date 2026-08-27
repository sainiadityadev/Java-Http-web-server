package websocket.websocketClient;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.WebSocket;

public class SimpleWebSocketClient {

    public static void main(String[] args) throws URISyntaxException {
        HttpClient httpClient = HttpClient.newHttpClient();
        /*
        * buildAsync() asynchronously connects to the server and performs the WebSocket handshake.
        * it returns CompletableFuture<WebSocket>
        * but despite using buildAsync(), the main thread waits at .join() until the connection is established.
        * */
        WebSocket webSocket = httpClient.newWebSocketBuilder()
                .buildAsync(new URI("ws://localhost:8081"), new WebSocket.Listener() {
                    @Override
                    public void onOpen(WebSocket webSocket) {
                        WebSocket.Listener.super.onOpen(webSocket);
                    }
                }).join();
    }
}
