package httpClient;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
/*
* Async http client (Part 3)
* */
public class SimpleAsyncHttpClient {

    public static void main(String[] args) {
        try{
            URL url = new URL("");
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .GET()
                    .uri(url.toURI())
                    .header("User-Agent", "Chrome")
                    .headers(
                            "Accept", "application/json",
                            "Accept", "text/html"
                    )
                    .timeout(Duration.ofSeconds(10))
                    .build();
            /*
            * send() waits for the response before the next line executes.
            * sendAsync() starts the request and immediately returns a CompletableFuture, a promise that the response will be available later.
            * */
            CompletableFuture<HttpResponse<String>> responseFuture = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
            /*
            * thenAccept() means:
            * “When this future completes successfully, give me the response and run this code.”
            * thenAccept() runs only if the HTTP request completes successfully at the network level.
            * if the server not running, DNS failure, request timeout, network error
            * the future completes exceptionally, and thenAccept() does not run.
            * */
            responseFuture
                    .thenAccept(response -> {
                        System.out.println("\nStatus: " + response.statusCode());
                        System.out.println("Response body:");
                        System.out.println(response.body());
                    })
                    .exceptionally(exception -> {
                        System.out.println("\nRequest failed: " + exception.getMessage());
                        return null;
                    });

            System.out.println("Other jobs to do besides handling the response");
            int task = 1;
            while(task ++ < 10) {
                TimeUnit.SECONDS.sleep(1);
                System.out.println("Handling Task " + task);
            }

        } catch (IOException | URISyntaxException | InterruptedException e) {

        }
    }
}
