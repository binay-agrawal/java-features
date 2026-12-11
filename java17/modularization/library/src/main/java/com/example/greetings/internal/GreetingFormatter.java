package com.example.greetings.internal;

/**
 * Internal implementation detail; this package is not exported by the module.
 */
public class GreetingFormatter {
    public String format(String name) {
        return "Hello, " + name + "!";
    }
}
