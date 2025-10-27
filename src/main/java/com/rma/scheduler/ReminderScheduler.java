package com.rma.scheduler;

import com.rma.alert.AlertStrategy;
import com.rma.model.Reminder;

import javax.swing.Timer;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

public class ReminderScheduler {

    private final Supplier<List<Reminder>> remindersSupplier;
    private final AlertStrategy alertStrategy;
    private Timer timer;
    private LocalDate currentDate = LocalDate.now();
    private final Set<String> triggeredKeys = new HashSet<>();

    public ReminderScheduler(Supplier<List<Reminder>> remindersSupplier, AlertStrategy alertStrategy) {
        this.remindersSupplier = remindersSupplier;
        this.alertStrategy = alertStrategy;
    }

    public void start() {
        timer = new Timer(30_000, e -> checkReminders());
        timer.setRepeats(true);
        timer.start();
    }

    private void checkReminders() {
        LocalDate today = LocalDate.now();
        if (!today.equals(currentDate)) {
            currentDate = today;
            triggeredKeys.clear();
        }
        LocalTime now = LocalTime.now().withSecond(0).withNano(0);
        for (Reminder reminder : remindersSupplier.get()) {
            if (now.equals(reminder.getReminderTime())) {
                String key = reminder.getId() + "-" + today;
                if (triggeredKeys.add(key)) {
                    alertStrategy.trigger(reminder);
                }
            }
        }
    }
}
