package com.example.framework.driver;

import com.example.framework.utils.ConfigReader;
import com.vibium.Browser;
import com.vibium.Vibium;
import com.vibium.types.WindowOptions;

public final class VibiumDriverManager {
    private static final ThreadLocal<Browser> BROWSER = new ThreadLocal<>();

    private VibiumDriverManager() {
        // utility class
    }

    public static Browser getBrowser() {
        if (BROWSER.get() == null) {
            // Start browser with basic configuration
            BROWSER.set(Vibium.start());

            // Set window size from configuration instead of hardcoded values
            WindowOptions windowOptions = createWindowOptions();
            BROWSER.get().page().setWindow(windowOptions);
        }
        return BROWSER.get();
    }

    private static WindowOptions createWindowOptions() {
        int width = Integer.parseInt(ConfigReader.get("browser.width", "1920"));
        int height = Integer.parseInt(ConfigReader.get("browser.height", "1080"));

        return new WindowOptions().width(width).height(height);
    }

    public static void closeBrowser() {
        Browser browser = BROWSER.get();
        if (browser != null) {
            browser.stop();
            BROWSER.remove();
        }
    }

    // Note: Recording and tracing features would need to be implemented
    // based on actual Vibium API capabilities when available
    // public static void startRecording(String recordingPath) {
    //     // Placeholder for recording functionality
    //     // Implementation depends on actual Vibium API
    //     System.out.println("Recording feature not yet implemented in Vibium API");
    // }

    // public static void stopRecording() {
    //     // Placeholder for recording functionality
    //     System.out.println("Recording stop feature not yet implemented in Vibium API");
    // }

    // public static void startTracing(String tracePath) {
    //     // Placeholder for tracing functionality
    //     System.out.println("Tracing feature not yet implemented in Vibium API");
    // }

    // public static void stopTracing() {
    //     // Placeholder for tracing functionality
    //     System.out.println("Tracing stop feature not yet implemented in Vibium API");
    // }
}