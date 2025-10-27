package com.rma.controller;

import com.rma.dao.ReminderDAO;
import com.rma.model.Reminder;
import com.rma.model.ReminderTableModel;
import com.rma.validation.TimeValidationStrategy;
import com.rma.view.ReminderView;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class ReminderController {

    private final ReminderDAO reminderDAO;
    private final TimeValidationStrategy timeValidationStrategy;
    private final ReminderTableModel tableModel = new ReminderTableModel();
    private ReminderView view;

    public ReminderController(ReminderDAO reminderDAO, TimeValidationStrategy timeValidationStrategy) {
        this.reminderDAO = reminderDAO;
        this.timeValidationStrategy = timeValidationStrategy;
    }

    public void setView(ReminderView view) {
        this.view = view;
    }

    public ReminderTableModel getTableModel() {
        return tableModel;
    }

    public void loadReminders() {
        List<Reminder> reminders = reminderDAO.findAll();
        tableModel.setReminders(reminders);
    }

    public void search(String query) {
        if (query == null || query.isBlank()) {
            loadReminders();
            return;
        }
        tableModel.setReminders(reminderDAO.searchByMedication(query));
    }

    public void createReminder(String medication, String dosage, String time, String notes) {
        ensureView();
        Reminder reminder = buildReminder(null, medication, dosage, time, notes);
        reminderDAO.save(reminder);
        tableModel.addReminder(reminder);
        view.clearForm();
        view.showInfo("Recordatorio creado correctamente");
    }

    public void updateReminder(int id, String medication, String dosage, String time, String notes) {
        ensureView();
        Reminder reminder = buildReminder(id, medication, dosage, time, notes);
        reminderDAO.update(reminder);
        tableModel.updateReminder(reminder);
        view.showInfo("Recordatorio actualizado");
    }

    public void deleteReminder(int id) {
        ensureView();
        Optional<Reminder> reminderOptional = tableModel.getReminders().stream()
                .filter(reminder -> reminder.getId() == id)
                .findFirst();
        reminderOptional.ifPresentOrElse(reminder -> {
            reminderDAO.delete(reminder.getId());
            tableModel.removeReminder(reminder);
            view.showInfo("Recordatorio eliminado");
        }, () -> view.showError("El recordatorio seleccionado no existe"));
    }

    public List<Reminder> getAllReminders() {
        return tableModel.getReminders();
    }

    private Reminder buildReminder(Integer id, String medication, String dosage, String time, String notes) {
        if (medication == null || medication.isBlank()) {
            throw new IllegalArgumentException("El nombre del medicamento es obligatorio");
        }
        if (dosage == null || dosage.isBlank()) {
            throw new IllegalArgumentException("La dosis es obligatoria");
        }
        if (time == null || time.isBlank()) {
            throw new IllegalArgumentException("El horario es obligatorio");
        }
        LocalTime reminderTime = timeValidationStrategy.parse(time);
        Reminder reminder = new Reminder(id, medication.trim(), dosage.trim(), reminderTime, notes == null ? "" : notes.trim());
        return reminder;
    }

    private void ensureView() {
        if (view == null) {
            throw new IllegalStateException("La vista no está inicializada");
        }
    }
}
