package com.todo;

import static org.fusesource.jansi.Ansi.ansi;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.Ansi.Color;

public class ConsoleColor {

    private static String fg(String text, Color color) {
        return ansi().fg(color).a(text).reset().toString();
    }

    public static String red(String text) {
        return ConsoleColor.fg(text, Ansi.Color.RED);
    }

    public static String green(String text) {
        return ConsoleColor.fg(text, Ansi.Color.GREEN);
    }

    public static String yellow(String text) {
        return ConsoleColor.fg(text, Ansi.Color.YELLOW);
    }

    public static String cyan(String text) {
        return ConsoleColor.fg(text, Ansi.Color.CYAN);
    }
}
