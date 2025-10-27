package com.rma.view;

import com.rma.controller.ReminderController;
import com.rma.model.Reminder;
import com.rma.model.ReminderTableModel;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

public class ReminderView extends JFrame {

    private final ReminderController controller;
    private final ReminderTableModel tableModel;

    private final JTable table;
    private final JTextField medicationField = new JTextField(20);
    private final JTextField dosageField = new JTextField(20);
    private final JTextField timeField = new JTextField(5);
    private final JTextArea notesArea = new JTextArea(4, 20);
    private final JTextField searchField = new JTextField(15);

    private Reminder selectedReminder;

    public ReminderView(ReminderController controller) {
        this.controller = controller;
        this.tableModel = controller.getTableModel();
        this.table = new JTable(tableModel);
        configureLookAndFeel();
        configureFrame();
        configureTable();
        setContentPane(buildContent());
        registerListeners();
    }

    private void configureLookAndFeel() {
        UIManager.put("control", Color.BLACK);
        UIManager.put("info", Color.DARK_GRAY);
        UIManager.put("nimbusBase", new Color(18, 30, 49));
        UIManager.put("nimbusBlueGrey", new Color(44, 62, 80));
        UIManager.put("text", Color.WHITE);
    }

    private void configureFrame() {
        setTitle("RMA - Recordatorios de Medicación Accesibles");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void configureTable() {
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 16));
        table.setBackground(Color.BLACK);
        table.setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219));
        table.setSelectionForeground(Color.BLACK);
        table.setFillsViewportHeight(true);
        table.setAutoCreateRowSorter(true);
    }

    private JPanel buildContent() {
        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setBorder(new EmptyBorder(16, 16, 16, 16));
        content.setBackground(Color.BLACK);

        content.add(buildFormPanel(), BorderLayout.WEST);
        content.add(buildTablePanel(), BorderLayout.CENTER);
        content.add(buildSearchPanel(), BorderLayout.NORTH);

        return content;
    }

    private JPanel buildFormPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.WHITE),
                "Gestionar recordatorio", 0, 0, new Font("SansSerif", Font.BOLD, 18), Color.WHITE);
        panel.setBackground(Color.BLACK);

        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        notesArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        notesArea.setBackground(Color.BLACK);
        notesArea.setForeground(Color.WHITE);

        medicationField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        medicationField.setBackground(Color.BLACK);
        medicationField.setForeground(Color.WHITE);
        dosageField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        dosageField.setBackground(Color.BLACK);
        dosageField.setForeground(Color.WHITE);
        timeField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        timeField.setBackground(Color.BLACK);
        timeField.setForeground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        addLabel(panel, "Medicamento", gbc, 0);
        addField(panel, medicationField, "medicamento", gbc, 0);

        addLabel(panel, "Dosis", gbc, 1);
        addField(panel, dosageField, "dosis", gbc, 1);

        addLabel(panel, "Horario (HH:mm)", gbc, 2);
        addField(panel, timeField, "horario", gbc, 2);

        addLabel(panel, "Notas", gbc, 3);
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 1;
        gbc.weighty = 1;
        gbc.fill = GridBagConstraints.BOTH;
        JScrollPane scrollPane = new JScrollPane(notesArea);
        scrollPane.setPreferredSize(new Dimension(240, 120));
        scrollPane.getViewport().setBackground(Color.BLACK);
        notesArea.getAccessibleContext().setAccessibleName("Notas del medicamento");
        notesArea.getAccessibleContext().setAccessibleDescription("Observaciones adicionales del recordatorio");
        panel.add(scrollPane, gbc);

        gbc.weighty = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JButton addButton = createButton("Agregar", KeyEvent.VK_A, e -> handleCreate());
        JButton updateButton = createButton("Actualizar", KeyEvent.VK_U, e -> handleUpdate());
        JButton deleteButton = createButton("Eliminar", KeyEvent.VK_E, e -> handleDelete());
        JButton clearButton = createButton("Limpiar", KeyEvent.VK_L, e -> clearForm());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.WHITE),
                "Recordatorios", 0, 0, new Font("SansSerif", Font.BOLD, 18), Color.WHITE));
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildSearchPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLACK);
        JLabel label = new JLabel("Buscar por medicamento:");
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 16));
        searchField.setBackground(Color.BLACK);
        searchField.setForeground(Color.WHITE);
        searchField.getAccessibleContext().setAccessibleName("Campo de búsqueda");
        searchField.getAccessibleContext().setAccessibleDescription("Buscar recordatorios por nombre de medicamento");
        JButton searchButton = createButton("Buscar", KeyEvent.VK_B, e -> controller.search(searchField.getText()));
        JButton resetButton = createButton("Mostrar todos", KeyEvent.VK_M, e -> {
            searchField.setText("");
            controller.loadReminders();
        });
        panel.add(label);
        panel.add(searchField);
        panel.add(searchButton);
        panel.add(resetButton);
        return panel;
    }

    private void addLabel(JPanel panel, String text, GridBagConstraints gbc, int row) {
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0;
        JLabel label = new JLabel(text + ":", SwingConstants.LEFT);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("SansSerif", Font.BOLD, 16));
        panel.add(label, gbc);
    }

    private void addField(JPanel panel, JTextField field, String labelText, GridBagConstraints gbc, int row) {
        gbc.gridx = 1;
        gbc.gridy = row;
        gbc.weightx = 1;
        field.setName(labelText);
        field.getAccessibleContext().setAccessibleName("Campo de " + labelText);
        field.getAccessibleContext().setAccessibleDescription("Ingrese " + labelText + " del recordatorio");
        panel.add(field, gbc);
    }

    private JButton createButton(String text, int mnemonic, java.awt.event.ActionListener listener) {
        JButton button = new JButton(text);
        button.setBackground(new Color(52, 152, 219));
        button.setForeground(Color.BLACK);
        button.setFont(new Font("SansSerif", Font.BOLD, 16));
        button.setMnemonic(mnemonic);
        button.getAccessibleContext().setAccessibleName(text);
        button.addActionListener(listener);
        return button;
    }

    private void registerListeners() {
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow >= 0) {
                    selectedReminder = tableModel.getReminderAt(selectedRow);
                    populateForm(selectedReminder);
                }
            }
        });

        getRootPane().getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_N, KeyEvent.CTRL_DOWN_MASK), "new");
        getRootPane().getActionMap().put("new", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
                medicationField.requestFocusInWindow();
            }
        });

        getRootPane().getInputMap().put(KeyStroke.getKeyStroke(KeyEvent.VK_F, KeyEvent.CTRL_DOWN_MASK), "search");
        getRootPane().getActionMap().put("search", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchField.requestFocusInWindow();
            }
        });
    }

    private void populateForm(Reminder reminder) {
        medicationField.setText(reminder.getMedication());
        dosageField.setText(reminder.getDosage());
        timeField.setText(reminder.getReminderTime().toString());
        notesArea.setText(reminder.getNotes());
    }

    public void clearForm() {
        medicationField.setText("");
        dosageField.setText("");
        timeField.setText("");
        notesArea.setText("");
        selectedReminder = null;
        table.clearSelection();
    }

    public void showInfo(String message) {
        JOptionPane.showMessageDialog(this, message, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void handleCreate() {
        try {
            controller.createReminder(medicationField.getText(), dosageField.getText(), timeField.getText(), notesArea.getText());
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }

    private void handleUpdate() {
        if (selectedReminder == null) {
            showError("Seleccione un recordatorio para actualizar");
            return;
        }
        try {
            controller.updateReminder(selectedReminder.getId(), medicationField.getText(),
                    dosageField.getText(), timeField.getText(), notesArea.getText());
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                selectedReminder = tableModel.getReminderAt(selectedRow);
            }
        } catch (IllegalArgumentException | IllegalStateException ex) {
            showError(ex.getMessage());
        }
    }

    private void handleDelete() {
        if (selectedReminder == null) {
            showError("Seleccione un recordatorio para eliminar");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar el recordatorio?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            try {
                controller.deleteReminder(selectedReminder.getId());
                clearForm();
            } catch (IllegalStateException ex) {
                showError(ex.getMessage());
            }
        }
    }
}
