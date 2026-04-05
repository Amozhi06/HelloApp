package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String greeting;

        if (args.length > 0) {
            StringBuilder nameBuilder = new StringBuilder();

            // Append each name followed by ", "
            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove the trailing ", " using substring
            if (nameBuilder.length() > 0) {
                nameBuilder.setLength(nameBuilder.length() - 2);
                // Alternative: nameBuilder.substring(0, nameBuilder.length() - 2)
            }

            greeting = "Hello, " + nameBuilder.toString() + "!";
        } else {
            greeting = "Hello, World!";
        }

        System.out.println(greeting);
    }
}
