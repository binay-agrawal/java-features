package com.example.greetings;

import com.example.greetings.internal.GreetingFormatter;

/**
 * Public API exported for use by modules that require {@code com.example.greetings}.
 */
public class GreetingService {
    private final GreetingFormatter formatter = new GreetingFormatter();

    public String greet(String name) {
        return formatter.format(name);
    }
}
