package com.rma.model;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReminderTableModel extends AbstractTableModel {

    private static final String[] COLUMNS = {"Horario", "Medicamento", "Dosis", "Notas"};
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final List<Reminder> reminders = new ArrayList<>();

    @Override
    public int getRowCount() {
        return reminders.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int column) {
        return COLUMNS[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Reminder reminder = reminders.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> reminder.getReminderTime().format(TIME_FORMATTER);
            case 1 -> reminder.getMedication();
            case 2 -> reminder.getDosage();
            case 3 -> reminder.getNotes();
            default -> "";
        };
    }

    public Reminder getReminderAt(int rowIndex) {
        return reminders.get(rowIndex);
    }

    public void setReminders(List<Reminder> reminders) {
        this.reminders.clear();
        this.reminders.addAll(reminders);
        fireTableDataChanged();
    }

    public void addReminder(Reminder reminder) {
        reminders.add(reminder);
        int index = reminders.size() - 1;
        fireTableRowsInserted(index, index);
    }

    public void updateReminder(Reminder reminder) {
        for (int i = 0; i < reminders.size(); i++) {
            if (reminders.get(i).getId().equals(reminder.getId())) {
                reminders.set(i, reminder);
                fireTableRowsUpdated(i, i);
                return;
            }
        }
    }

    public void removeReminder(Reminder reminder) {
        int index = reminders.indexOf(reminder);
        if (index >= 0) {
            reminders.remove(index);
            fireTableRowsDeleted(index, index);
        }
    }

    public List<Reminder> getReminders() {
        return new ArrayList<>(reminders);
    }
}
