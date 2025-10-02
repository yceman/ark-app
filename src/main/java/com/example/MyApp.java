package com.example;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "MyApp", description = "A simple command-line GUI example.")
public class MyApp implements Runnable {

    @Option(names = {"-n", "--name"}, description = "Your name")
    private String name;

    @Option(names = {"-a", "--age"}, description = "Your age")
    private int age;

    public static void main(String[] args) {
        CommandLine.run(new MyApp(), args);
    }

    @Override
    public void run() {
        System.out.printf("Hello, %s! You are %d years old.%n", name, age);
    }
}
