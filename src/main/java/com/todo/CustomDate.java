package com.todo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CustomDate {
    private String date;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public CustomDate(LocalDateTime date) {
        this.date = date.format(formatter);
    }

    public String get() {
        return this.date;
    }
}
