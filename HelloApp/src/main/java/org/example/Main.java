package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String greeting;

        if (args.length > 0) {
            // Use StringBuilder to build the list of names
            StringBuilder nameBuilder = new StringBuilder();
            for (int i = 0; i < args.length; i++) {
                nameBuilder.append(args[i]);
                if (i < args.length - 1) {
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
