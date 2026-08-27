package httpClient;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import static java.net.HttpURLConnection.HTTP_OK;
/*
* Make http request in java (part 1)
* HttpUrlConnection is used to make HTTP request
* */
public class SimpleHttpUrlConnection {

    public static void main(String[] args) {
        try {
            URL url = new URL("");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json, text/html");
            connection.setReadTimeout(30_000);
            /*
            * HTTP request is triggered by getResponseCode()
            * */
            int responseCode = connection.getResponseCode();
            if(responseCode != HTTP_OK) {
                System.out.println("Error in request");
                return;
            }
            printContent(connection.getInputStream());
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printContent(InputStream inputStream) {
        try(BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(inputStream)
        )) {
            String line;
            while((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
