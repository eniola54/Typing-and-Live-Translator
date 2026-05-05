package com.beer.smartTyping.main;

import com.beer.smartTyping.model.Language;
import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class LT {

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

    public static void main(String[] args) throws Exception {
        LT lt = new LT();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter word: ");
        String word = scanner.nextLine();

        System.out.print("From (e.g en): ");
        String from = scanner.nextLine();

        System.out.print("To (e.g es): ");
        String to = scanner.nextLine();

        String json = lt.translateLanguage(word, from, to);

        if (json == null) {
            System.out.println("Translation failed.");
            return;
        }

        Gson gson = new Gson();
        Language language = gson.fromJson(json, Language.class);

        System.out.println("Entered word: " + language.getTypeTest());
        System.out.println("Translation: " + language.getTranslateResult());

        System.out.println(json); // add this line first
    }
}