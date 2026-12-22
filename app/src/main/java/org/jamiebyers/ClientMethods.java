package org.jamiebyers;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public interface ClientMethods {
    DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    default public String getTodaysData() {
        return LocalDate.now().toString();
    }
    default String getTodaysDataISO() {
        return LocalDateTime.now().format(FORMATTER);
    }

    default public String getOneYearAgo() {
        return LocalDate.now().minusYears(1).toString();
    }
    default String getOneYearAgoISO() {
        return LocalDateTime.now().minusYears(1).format(FORMATTER);
    }
}
