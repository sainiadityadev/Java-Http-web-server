package httpServer;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

import static java.net.HttpURLConnection.HTTP_OK;

/*
* Simple HTTP server in Java
* */
public class SimpleHttpServer {

    public static void main(String[] args) {
        try{
            /*
            * Http server will listen on port 8082, no hostname is supplied, the server binds to the
            * local machine’s available network interfaces.
            * Second argument is connection backlog, It controls how many incoming TCP connections can wait until the server accepts them.
            * Using 0 asks the operating system/server implementation to use its default value.
            * we cannot use try with resources here, because HttpServer does not implement AutoCloseable
            * */
            HttpServer httpServer = HttpServer.create(new InetSocketAddress(8082), 0);
            /*
            * Http Context basically maps a URL to a handler, it means when a request matches this path, execute this function
            * Creating the Http context is similar to @RequestMapping()
            * we can create multiple http context within an http server
            * HttpExchange is a Java Object which represents complete request-response cycle
            * it contains all the information associated with the request
            * */
            httpServer.createContext("/", httpExchange -> {
                String requestMethod = httpExchange.getRequestMethod();

                if(requestMethod.equals("GET")) {
                    /*
                     * To get Query params and path variable you have to parse manually
                     * */
                    String query = httpExchange.getRequestURI().getQuery();

                    String response = """
                        <html>
                          <body>
                             <h1>Hey there</h1>
                          </body>
                        </html>
                        """;
                    /*
                    * Network communication sends bytes, not Java String objects
                    * */
                    byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
                    httpExchange.sendResponseHeaders(HTTP_OK, bytes.length);
                    httpExchange.getResponseBody().write(bytes);

                } else if(requestMethod.equals("POST")) {
                    /*
                    * Manually convert the JSON
                    * Spring boot Jackson does this automatically
                    * */
                    String body = new String(
                            httpExchange.getRequestBody().readAllBytes(),
                            StandardCharsets.UTF_8
                    );

                    System.out.println("Received body: " + body);
                }

                httpExchange.close();
            });

            httpServer.start();
            System.out.println("Server listening on port 8082");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
