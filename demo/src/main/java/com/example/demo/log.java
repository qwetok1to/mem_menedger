package com.example.demo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class log {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void info(String message) {
        print("INFO", message);
    }

    public static void warn(String message) {
        print("WARN", message);
    }

    public static void error(String message) {
        print("ERROR", message);
    }

    public static void error(String message, Exception e) {
        print("ERROR", message);
        e.printStackTrace();
    }

    private static void print(String level, String message) {
        String time = LocalDateTime.now().format(FORMATTER);
        String thread = Thread.currentThread().getName();

        System.out.println("[" + time + "] [" + level + "] [" + thread + "] " + message);
    }
}