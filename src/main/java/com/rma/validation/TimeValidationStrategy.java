package com.rma.validation;

import java.time.LocalTime;

@FunctionalInterface
public interface TimeValidationStrategy {
    LocalTime parse(String input);
}
