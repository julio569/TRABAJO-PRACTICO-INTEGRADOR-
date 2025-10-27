package com.rma.dao;

import com.rma.model.Reminder;

import java.util.List;
import java.util.Optional;

public interface ReminderDAO {
    Reminder save(Reminder reminder);

    Reminder update(Reminder reminder);

    void delete(int id);

    Optional<Reminder> findById(int id);

    List<Reminder> findAll();

    List<Reminder> searchByMedication(String query);
}
