package com.beer.smartTyping.main;

import com.beer.smartTyping.model.Language;
import com.beer.smartTyping.model.TypingWord;
import com.beer.smartTyping.model.User;
import com.beer.smartTyping.service.AuthService;
import com.beer.smartTyping.service.TranslateLanguage;
import com.beer.smartTyping.service.TypingEngine;
import com.google.gson.Gson;

import java.util.Scanner;

public class fullComponent {
    static Scanner scanner = new Scanner(System.in);
    static AuthService authService = new AuthService();

    public static void main(String[] args) throws Exception{
        while (true){
            System.out.println("‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗SmartTyping-Live Translator V1‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗");
            System.out.println("1. Login");
            System.out.println("2. SignUp");
            System.out.println("3. Exit");
            System.out.print("Enter option: ");
            String option = scanner.nextLine().trim();

            switch (option){
                case "1":
                    handleLogin();
                    break;
                case "2":
                    handleSignUp();
                    break;
                case "3":
                    System.out.println("\nExiting ............");
                    return;
                default:
                    System.out.println("Wrong option Choose between (1-3)");
            }

        }


    }

    //User login and sighUP
    private static void handleSignUp(){
        System.out.println("\n———————————— Sign Up ———————————");
        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        User user = authService.signUp(name,email,password);
        if (user != null){
            System.out.println("Your ID is: "+user.getId());
        }
    }

    private static void handleLogin() throws Exception {
        System.out.println("\n———————————— Login —————————————");

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password  = scanner.nextLine();

        User user = authService.login(email,password);
        if (user != null){
            System.out.println("logged in as: "+user);
            System.out.println();
            menuOption();
        }
    }

    private static void menuOption() throws Exception {
        while (true) {
            System.out.println("\n‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗ Main Menu ‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗");
            System.out.println("1. Typing Club");
            System.out.println("2. Live Translator");
            System.out.println("3. wait for new V1");
            System.out.println("4. Exit");
            System.out.print("\nOption: ");
            String option = scanner.nextLine().trim();

            switch (option){
                case "1":
                    typingClub();
                    break;
                case "2":
                    LiveTranslator();
                    break;
                case "3":
                    System.out.println("Coming soon.......");
                    break;
                case "4":
                    System.out.println("\nBack to menu..///???????\n");
                    return;
            }
        }
    }

    // The Main Menu Work frame
    private static void typingClub(){
        Gson gson = new Gson();
        String json = "{\"content\":\"The only way to do great work is to love what you do.\",\"author\":\"Steve Jobs\",\"length\":52}";

        TypingWord word = gson.fromJson(json, TypingWord.class);
        String expected = word.getContent();

        //System.out.println("Author: " + word.getAuthor());

        System.out.println("Type this sentence:");
        System.out.println( expected);
        System.out.println("\nPress ENTER when ready......");
        scanner.nextLine();

        long startTime = System.currentTimeMillis();
        System.out.println("\nStart typing");
        String input = scanner.nextLine();

        long endTime = System.currentTimeMillis();

        double wpm = TypingEngine.calculateWPM(input,startTime,endTime);
        double accuracy = TypingEngine.calculateAccuracy(input,expected);

        System.out.println("\nResult‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗‗");
        System.out.println("WPM: "+wpm);
        System.out.println("Accuracy: "+accuracy+"%");

        TypingEngine.detectMistakes(input,expected);

    }

    private static void LiveTranslator() throws Exception {
        TranslateLanguage translateLanguage = new TranslateLanguage();

        System.out.print("Enter word: ");
        String word = scanner.nextLine();

        System.out.print("To (e.g es,pt): ");
        String to = scanner.nextLine();

        String from = "en";

        String json = translateLanguage.translateLanguage(word,from,to);

        if (json == null){
            System.out.println("Translation failed.");
            return;
        }

        Gson gson = new Gson();
        Language language = gson.fromJson(json, Language.class);

        System.out.println("Entered word: "+language.getTypeTest());
        System.out.println("Translation: "+language.getTranslateResult());

        System.out.println(json);

    }

}
