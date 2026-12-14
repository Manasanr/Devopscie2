package com.example.Devopscie2;

public class App {
    // Vulnerability: Hardcoded password (java:S2068)
    private static final String PASSWORD = "admin12345";

    public static void main(String[] args) {
        // Code Smell: Unused local variable (java:S1481)
        int unusedVariable = 42;

        // Code Smell: Standard output should not be used directly (java:S106)
        System.out.println("Starting application...");

        try {
            String text = null;
            // Bug: NullPointerException will be thrown (java:S2259)
            System.out.println(text.length());
        } catch (Exception e) {
            // Code Smell: Empty catch block (java:S108)
        }
    }
}
