package com.skybook.util;
import java.time.*;
import java.time.format.DateTimeFormatter;
public final class DateTimeUtil {
    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;
    private DateTimeUtil() {}
    public static LocalDate parseDate(String value) { return LocalDate.parse(value, DATE_FORMAT); }
    public static boolean isFuture(LocalDateTime value) { return value.isAfter(LocalDateTime.now()); }
}
