package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String greeting;

        if (args.length > 0) {
            // Use StringBuilder to build the list of names
            StringBuilder nameBuilder = new StringBuilder();
            int count = 0;

            // Enhanced for loop to iterate through arguments
            for (String name : args) {
                nameBuilder.append(name);
                count++;
                if (count < args.length) {
                    nameBuilder.append(", ");
                }
            }

            greeting = "Hello, " + nameBuilder.toString() + "!";
        } else {
            // Default case when no arguments are provided
            greeting = "Hello, World!";
        }

        // Display the greeting
        System.out.println(greeting);
    }
}
