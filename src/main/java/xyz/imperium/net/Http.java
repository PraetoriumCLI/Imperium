package xyz.imperium.net;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public final class Http {
    private Http(){
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }
    private final static HttpClient hc = HttpClient
            .newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .followRedirects(HttpClient.Redirect.NORMAL)
            .build();

    private static HttpRequest.Builder getHr(String url, int timeout){
        return HttpRequest
                .newBuilder()
                .timeout(Duration.ofSeconds(timeout))
                .uri(URI.create(url));
    }

    public static String get(String url, int timeout){
        return sendRequest(getHr(url, timeout).GET().build());
    }

    public static String get(String url){
        return sendRequest(getHr(url, 30).GET().build());
    }

    public static String post(String url, String jsonBody, int timeout, String... headers){
        HttpRequest.Builder builder = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .header("Content-Type", "application/json");

        for (int i = 0; i < headers.length; i += 2) {
            builder.header(headers[i], headers[i + 1]);
        }

        return sendRequest(builder.build());
    }

    public static String post(String url, String jsonBody, int timeout){
        return sendRequest(getHr(url, timeout)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build());
    }

    public static String post(String url, String jsonBody){
        return post(url, jsonBody, 30);
    }

    private static String sendRequest(HttpRequest r){
        try {
            HttpResponse<String> response = hc.send(r, HttpResponse.BodyHandlers.ofString());

            int code = response.statusCode();
            if (!(code >= 200 && code <= 299)){
                throw new RuntimeException("HTTP " + code + " :" + response.body());
            }

            return response.body();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
