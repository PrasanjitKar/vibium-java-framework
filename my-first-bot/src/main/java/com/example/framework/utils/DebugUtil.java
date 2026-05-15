package com.example.framework.utils;

public final class DebugUtil {
    private DebugUtil() {
        // utility class
    }

    public static void waitForDebugger(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}