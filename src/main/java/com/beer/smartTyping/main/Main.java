package com.beer.smartTyping.main;

import com.beer.smartTyping.service.TypingEngine;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String expected = "the quick brown fox jumps over the lazy dog";

        System.out.println("Type this sentence:");
        System.out.println(expected);
        System.out.println("\nPress ENTER when ready...");
        scanner.nextLine();

        long startTime = System.currentTimeMillis();

        System.out.println("\nStart typing:");
        String input = scanner.nextLine();

        long endTime = System.currentTimeMillis();

        double wpm = TypingEngine.calculateWPM(input, startTime, endTime);
        double accuracy = TypingEngine.calculateAccuracy(input, expected);

        System.out.println("\n--- Results ---");
        System.out.println("WPM: " + wpm);
        System.out.println("Accuracy: " + accuracy + "%");

        TypingEngine.detectMistakes(input, expected);

        scanner.close();
    }
}