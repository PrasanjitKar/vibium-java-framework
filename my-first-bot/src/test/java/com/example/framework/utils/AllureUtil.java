package com.example.framework.utils;

import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

public final class AllureUtil {
    private AllureUtil() {
        // utility class
    }

    public static void attachText(String name, String content) {
        if (content == null) {
            content = "";
        }
        Allure.addAttachment(name, "text/plain", new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8)), ".txt");
    }

    public static void attachScreenshot(String name, byte[] screenshot) {
        if (screenshot == null || screenshot.length == 0) {
            return;
        }
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), ".png");
    }
}
