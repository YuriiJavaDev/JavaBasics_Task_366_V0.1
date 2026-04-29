package com.yurii.pavlenko.app;

import java.util.function.Consumer;

/**
 * Demonstrates the use of the Consumer interface for data normalization.
 * Following the requirements for Alsu: package, javadoc, and English comments.
 */
public class ProcessorLauncherApp {

    public static void main(String[] args) {
        // Declare a Consumer that takes a String and prints its uppercase version
        // Consumer<String> means: "I take a String, I return void"
        Consumer<String> textHandler = s -> System.out.println(s.toUpperCase());

        // Test the handler with the sample input "java"
        // The .accept() method is the standard way to trigger a Consumer
        textHandler.accept("java");
    }
}