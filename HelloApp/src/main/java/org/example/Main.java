package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String greeting;

        if (args.length > 0) {
            // Use String.join() to concatenate names with ", " delimiter
            String names = String.join(", ", args);
            greeting = "Hello, " + names + "!";
        } else {
            // Default case when no arguments are provided
            greeting = "Hello, World!";
        }

        System.out.println(greeting);
    }
}

