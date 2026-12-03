package com.example.utils;

import com.codeborne.selenide.WebDriverRunner;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UrlUtils {

    public static int getCurrentPageNumberFromUrl() {
        String currentUrl = WebDriverRunner.url();
        Pattern pattern = Pattern.compile("[?&]page=([^&#]*)");
        Matcher matcher = pattern.matcher(currentUrl);
        String value = matcher.find() ? matcher.group(1) : null;
        if (value == null) {
            return 1;
        } else {
            return Integer.parseInt(value);
        }
    }
}
