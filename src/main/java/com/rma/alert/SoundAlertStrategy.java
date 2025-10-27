package com.rma.alert;

import com.rma.model.Reminder;

import java.awt.Toolkit;

public class SoundAlertStrategy implements AlertStrategy {
    @Override
    public void trigger(Reminder reminder) {
        Toolkit.getDefaultToolkit().beep();
    }
}
