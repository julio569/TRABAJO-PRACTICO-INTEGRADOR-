package com.rma.alert;

import com.rma.model.Reminder;

@FunctionalInterface
public interface AlertStrategy {
    void trigger(Reminder reminder);
}
