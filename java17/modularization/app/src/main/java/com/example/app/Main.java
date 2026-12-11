package com.example.app;

import com.example.greetings.GreetingService;

/**
 * Application entry point that consumes the greeting module's exported API.
 */
public class Main {
    public static void main(String[] args) {
        GreetingService greetings = new GreetingService();
        System.out.println(greetings.greet("Java modules"));
    }
}
