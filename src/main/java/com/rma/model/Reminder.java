package com.rma.model;

import java.time.LocalTime;
import java.util.Objects;

public class Reminder {
    private Integer id;
    private String medication;
    private String dosage;
    private LocalTime reminderTime;
    private String notes;

    public Reminder(Integer id, String medication, String dosage, LocalTime reminderTime, String notes) {
        this.id = id;
        this.medication = medication;
        this.dosage = dosage;
        this.reminderTime = reminderTime;
        this.notes = notes;
    }

    public Reminder(String medication, String dosage, LocalTime reminderTime, String notes) {
        this(null, medication, dosage, reminderTime, notes);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMedication() {
        return medication;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public LocalTime getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(LocalTime reminderTime) {
        this.reminderTime = reminderTime;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Reminder reminder = (Reminder) o;
        return Objects.equals(id, reminder.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
