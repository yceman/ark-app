package com.example;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.*;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

public class LanternaExample {
    public static void main(String[] args) throws Exception {
        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();

        WindowBasedTextGUI textGUI = new MultiWindowTextGUI(screen);
        BasicWindow window = new BasicWindow("Lanterna GUI Example");

        Panel panel = new Panel();
        panel.setLayoutManager(new GridLayout(2));

        panel.addComponent(new Label("Name:"));
        TextBox nameBox = new TextBox();
        panel.addComponent(nameBox);

        panel.addComponent(new Label("Age:"));
        TextBox ageBox = new TextBox();
        panel.addComponent(ageBox);

        Button submitButton = new Button("Submit", () -> {
            String name = nameBox.getText();
            String age = ageBox.getText();
            System.out.printf("Hello, %s! You are %s years old.%n", name, age);
        });
        panel.addComponent(submitButton);

        window.setComponent(panel);
        textGUI.addWindowAndWait(window);
        screen.stopScreen();
    }
}