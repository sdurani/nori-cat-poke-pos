package com.noricatpoke.util;

public final class ConsoleTheme {

    public static final String RULE = "-".repeat(48);
    private static final String DIVIDER = RULE;

    private ConsoleTheme() {
    }

    public static void printWelcome() {
        System.out.println();
        System.out.println("                         /\\_/\\");
        System.out.println("                        ( • • )");
        System.out.println("   ╭─────────────────────uu──╮");
        System.out.println("   │      Nori Cat Poké      │");
        System.out.println("   ╰─────────────────────────╯");
        System.out.println("   Nori's at the counter. What are we making today?");
        System.out.println();
    }

    // keep the same heading style across the main screens
    public static void printHeader(String title) {
        System.out.println();
        System.out.println(DIVIDER);
        System.out.println("  🐾  " + title);
        System.out.println(DIVIDER);
    }

    public static void printSuccess(String message) {
        System.out.println("\n✅ " + message);
    }

    public static void printError(String message) {
        System.out.println("\n❌ " + message);
    }
}
