package com.rma.validation;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class StrictTimeValidation implements TimeValidationStrategy {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public LocalTime parse(String input) {
        try {
            return LocalTime.parse(input.trim(), FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("El horario debe tener el formato HH:mm", e);
        }
    }
}
