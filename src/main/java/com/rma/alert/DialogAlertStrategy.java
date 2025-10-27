package com.rma.alert;

import com.rma.model.Reminder;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class DialogAlertStrategy implements AlertStrategy {

    private final JFrame parent;

    public DialogAlertStrategy(JFrame parent) {
        this.parent = parent;
    }

    @Override
    public void trigger(Reminder reminder) {
        String message = "Es hora de tomar " + reminder.getMedication() + " (" + reminder.getDosage() + ")";
        JOptionPane.showMessageDialog(parent, message, "Recordatorio de medicación", JOptionPane.INFORMATION_MESSAGE);
    }
}
