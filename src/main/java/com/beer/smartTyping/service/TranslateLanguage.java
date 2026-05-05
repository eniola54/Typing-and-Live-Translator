package com.beer.smartTyping.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class TranslateLanguage {

    public String translateLanguage(String word, String from, String to) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        String url = "https://api.mymemory.translated.net/get?q="
                + word.replace(" ", "%20")
                + "&langpair=" + from + "%7C" + to;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            return null;
        }

        return response.body();
    }

}
