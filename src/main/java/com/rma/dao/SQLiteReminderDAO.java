package com.rma.dao;

import com.rma.config.DatabaseManager;
import com.rma.model.Reminder;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SQLiteReminderDAO implements ReminderDAO {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final DatabaseManager databaseManager;

    public SQLiteReminderDAO(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    @Override
    public Reminder save(Reminder reminder) {
        String sql = "INSERT INTO reminders (medication, dosage, reminder_time, notes) VALUES (?, ?, ?, ?)";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, reminder.getMedication());
            statement.setString(2, reminder.getDosage());
            statement.setString(3, reminder.getReminderTime().format(TIME_FORMATTER));
            statement.setString(4, reminder.getNotes());
            statement.executeUpdate();

            try (ResultSet generatedKeys = statement.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    reminder.setId(generatedKeys.getInt(1));
                }
            }
            return reminder;
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo guardar el recordatorio", e);
        }
    }

    @Override
    public Reminder update(Reminder reminder) {
        if (reminder.getId() == null) {
            throw new IllegalArgumentException("El recordatorio debe tener un ID para ser actualizado");
        }
        String sql = "UPDATE reminders SET medication = ?, dosage = ?, reminder_time = ?, notes = ? WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, reminder.getMedication());
            statement.setString(2, reminder.getDosage());
            statement.setString(3, reminder.getReminderTime().format(TIME_FORMATTER));
            statement.setString(4, reminder.getNotes());
            statement.setInt(5, reminder.getId());
            statement.executeUpdate();
            return reminder;
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo actualizar el recordatorio", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM reminders WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo eliminar el recordatorio", e);
        }
    }

    @Override
    public Optional<Reminder> findById(int id) {
        String sql = "SELECT * FROM reminders WHERE id = ?";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapRow(resultSet));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo obtener el recordatorio", e);
        }
        return Optional.empty();
    }

    @Override
    public List<Reminder> findAll() {
        String sql = "SELECT * FROM reminders ORDER BY reminder_time";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            List<Reminder> reminders = new ArrayList<>();
            while (resultSet.next()) {
                reminders.add(mapRow(resultSet));
            }
            return reminders;
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo listar los recordatorios", e);
        }
    }

    @Override
    public List<Reminder> searchByMedication(String query) {
        String sql = "SELECT * FROM reminders WHERE LOWER(medication) LIKE ? ORDER BY reminder_time";
        try (Connection connection = databaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, "%" + query.toLowerCase() + "%");
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Reminder> reminders = new ArrayList<>();
                while (resultSet.next()) {
                    reminders.add(mapRow(resultSet));
                }
                return reminders;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo buscar los recordatorios", e);
        }
    }

    private Reminder mapRow(ResultSet resultSet) throws SQLException {
        int id = resultSet.getInt("id");
        String medication = resultSet.getString("medication");
        String dosage = resultSet.getString("dosage");
        String time = resultSet.getString("reminder_time");
        String notes = resultSet.getString("notes");
        LocalTime reminderTime = LocalTime.parse(time, TIME_FORMATTER);
        return new Reminder(id, medication, dosage, reminderTime, notes);
    }
}
