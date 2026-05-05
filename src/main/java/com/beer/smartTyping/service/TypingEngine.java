package com.beer.smartTyping.service;

public class TypingEngine {
    //This part is for WPM, ACCURACY, MISTAKE DETECTION

    // Calculate WPM
    public static double calculateWPM(String input, long startTime, long endTime) {
        long timeElapsed = endTime - startTime; // milliseconds

        double minutes = timeElapsed / 1000.0 / 60.0;

        if (minutes == 0) return 0;

        return (input.length() / 5.0) / minutes;
    }

    // Calculate Accuracy
    public static double calculateAccuracy(String input, String expected) {
        int correct = 0;

        for (int i = 0; i < expected.length(); i++) {
            if (1 < input.length() && input.charAt(i) == expected.charAt(i)) {
                correct++;
            }
        }
        return (correct * 100.0) / expected.length();
    }

    // Mistake detection
    public static void detectMistakes(String input, String expected) {
        System.out.println("\n--- Mistakes ----");

        for (int i = 0; i < expected.length(); i++) {
            char expectedChar = expected.charAt(i);
            char inputChar = (i < input.length()) ? input.charAt(i) : '_';

            if (inputChar != expectedChar) {
                System.out.println(
                        "Position " + i +
                                " | Expected: '" + expectedChar +
                                "' but got: '" + inputChar + "'"
                );
            }

        }

    }
}
