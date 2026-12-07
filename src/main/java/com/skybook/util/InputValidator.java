package com.skybook.util;
import java.util.regex.Pattern;
public final class InputValidator {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private InputValidator() {}
    public static boolean isValidEmail(String email) { return email != null && EMAIL.matcher(email).matches(); }
    public static boolean isNotBlank(String value) { return value != null && !value.isBlank(); }
}
