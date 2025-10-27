package com.rma;

import com.rma.alert.CompositeAlertStrategy;
import com.rma.alert.DialogAlertStrategy;
import com.rma.alert.SoundAlertStrategy;
import com.rma.config.DatabaseManager;
import com.rma.controller.ReminderController;
import com.rma.dao.SQLiteReminderDAO;
import com.rma.scheduler.ReminderScheduler;
import com.rma.validation.StrictTimeValidation;
import com.rma.view.ReminderView;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        DatabaseManager databaseManager = DatabaseManager.getInstance();
        databaseManager.initialize();

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            } catch (Exception ignored) {
                // Si Nimbus no está disponible se mantiene el L&F por defecto.
            }
            SQLiteReminderDAO reminderDAO = new SQLiteReminderDAO(databaseManager);
            ReminderController controller = new ReminderController(reminderDAO, new StrictTimeValidation());
            ReminderView view = new ReminderView(controller);
            controller.setView(view);
            controller.loadReminders();
            view.setVisible(true);

            CompositeAlertStrategy alertStrategy = new CompositeAlertStrategy()
                    .addStrategy(new SoundAlertStrategy())
                    .addStrategy(new DialogAlertStrategy(view));

            ReminderScheduler scheduler = new ReminderScheduler(controller::getAllReminders, alertStrategy);
            scheduler.start();
        });
    }
}
