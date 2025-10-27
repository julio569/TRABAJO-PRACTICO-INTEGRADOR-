package com.rma.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton responsible for providing and initializing the SQLite database connection.
 */
public final class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:rma.db";
    private static final DatabaseManager INSTANCE = new DatabaseManager();

    private Connection connection;

    private DatabaseManager() {
        // Prevent external instantiation
    }

    public static DatabaseManager getInstance() {
        return INSTANCE;
    }

    public synchronized Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
        }
        return connection;
    }

    public void initialize() {
        try (Statement statement = getConnection().createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS reminders (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "medication TEXT NOT NULL, " +
                    "dosage TEXT NOT NULL, " +
                    "reminder_time TEXT NOT NULL, " +
                    "notes TEXT" +
                    ")");
        } catch (SQLException e) {
            throw new IllegalStateException("No se pudo inicializar la base de datos", e);
        }
    }
}
