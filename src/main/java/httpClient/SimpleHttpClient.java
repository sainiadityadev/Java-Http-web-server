package httpClient;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import static java.net.HttpURLConnection.HTTP_OK;
/*
*  Make http request in java (part 2)
* HttpClient is a Standard and preferred way for HTTP requests in Java, since JDK 11
* */
public class SimpleHttpClient {
    public static void main(String[] args) {
        try{
            URL url = new URL("");
            /*
            * The default client prefers HTTP/2,
            * but it can fall back to HTTP/1.1 if the server does not support HTTP/2.
            * */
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
            * Accept means what format client expects?
            * Content-type means format of body client is sending?
            * client.send() is synchronous and blocking,
            * current thread will wait, until response arrive or timeout or network error
            * For asynchronous request sendAsync() is there, which returns a CompletableFuture.
            * */
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            /*
            * HttpResponse.BodyHandlers.ofString()
            * The server returns response-body bytes. A body handler tells Java how those bytes should be converted.
            * */
            if(response.statusCode() != HTTP_OK) {
                System.out.println("ERROR reading request");
                return;
            }

        } catch (IOException | URISyntaxException | InterruptedException e) {

        }
    }
}
