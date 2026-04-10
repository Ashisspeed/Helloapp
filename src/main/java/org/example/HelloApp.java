package org.example;

public class HelloApp {
    public static void main(String[] args) {
        // Check if an argument was actually provided
        if (args.length > 0) {
            String name = args[0];
            System.out.println("Hello, " + name + "!");
        } else {
            // Provide a fallback or usage instruction
            System.out.println("Hello, Guest! (Tip: Pass a name as an argument next time)");
        }
    }
}