package com.example;

import java.util.Scanner;

public class TextBasedGUI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Command-Line GUI!");
        System.out.println("1. Enter your name");
        System.out.println("2. Enter your age");
        System.out.println("3. Exit");

        while (true) {
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your name: ");
                    String name = scanner.nextLine();
                    System.out.println("Hello, " + name + "!");
                    break;
                case 2:
                    System.out.print("Enter your age: ");
                    int age = scanner.nextInt();
                    System.out.println("You are " + age + " years old.");
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}
