package edu.norcocollege.cis18b.week2.demo;

import java.util.List;

public class LanguageBasicsReview {

    // Static method
    public static int add(int a, int b) {
        return a + b;
    }

    // Overloaded method
    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    // Instance method
    public String greet(String name) {
        return "Hello, " + name + "!";
    }

    // Custom exception
    static class InvalidNumberException extends Exception {
        public InvalidNumberException(String message) {
            super(message);
        }
    }

    public void demonstrate() {

        // Primitive vs reference types
        int number = 10;
        var message = "Modern Java"; // var type inference

        // List using List.of()
        List<String> items = List.of("Apple", "Banana", "Cherry");

        // Control flow (modern switch expression)
        String severity = "HIGH";
        String action = switch (severity) {
            case "LOW" -> "Log it";
            case "MEDIUM" -> "Investigate";
            case "HIGH" -> "Escalate";
            default -> "Unknown";
        };

        System.out.println("Action: " + action);

        // Try/catch with custom exception
        try {
            validateNumber(number);
            System.out.println(greet("Bradley"));
            System.out.println("Sum (2 args): " + add(2, 3));
            System.out.println("Sum (3 args): " + add(2, 3, 4));

            for (String item : items) {
                System.out.println(item);
            }

        } catch (InvalidNumberException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void validateNumber(int number) throws InvalidNumberException {
        if (number < 0) {
            throw new InvalidNumberException("Number cannot be negative");
        }
    }
}