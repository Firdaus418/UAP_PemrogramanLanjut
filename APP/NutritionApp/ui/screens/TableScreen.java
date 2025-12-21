package ui.screens;

import models.UserProfile;
import services.CSVService;
import services.CalculatorService;
import ui.MainFrame;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.List;

public class TableScreen extends JPanel {
    private MainFrame mainFrame;
    private JTable table;
    private DefaultTableModel tableModel;
    private JButton refreshButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton addButton;
    private JButton backButton;

    private JTextField nameField;
    private JComboBox<String> genderCombo;
    private JTextField ageField;
    private JTextField heightField;
    private JTextField weightField;
    private JTextField activityField;

    public TableScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializeUI();
        loadTableData();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("Nutrition Data Table");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        titlePanel.add(titleLabel);

        add(titlePanel, BorderLayout.NORTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        splitPane.setDividerLocation(200);
        splitPane.setResizeWeight(0.3);

        splitPane.setTopComponent(createInputPanel());
        splitPane.setBottomComponent(createTablePanel());

        add(splitPane, BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createInputPanel() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Edit Selected Row"));

        nameField = new JTextField();
        genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        ageField = new JTextField();
        heightField = new JTextField();
        weightField = new JTextField();
        activityField = new JTextField();

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Gender:"));
        panel.add(genderCombo);
        panel.add(new JLabel("Age:"));
        panel.add(ageField);
        panel.add(new JLabel("Height (cm):"));
        panel.add(heightField);
        panel.add(new JLabel("Weight (kg):"));
        panel.add(weightField);
        panel.add(new JLabel("Activity:"));
        panel.add(activityField);

        return panel;
    }

    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Nutrition Profiles"));

        String[] columnNames = {
                "Name", "Gender", "Age", "Height", "Weight", "Activity",
                "BMR", "TDEE", "Protein", "Carbs", "Fat"
        };

        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setReorderingAllowed(false);
        table.setRowHeight(25);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                loadSelectedRowToForm();
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panel.setBackground(new Color(245, 245, 245));

        addButton = createStyledButton("Add New", new Color(76, 175, 80));
        updateButton = createStyledButton("Update", new Color(33, 150, 243));
        deleteButton = createStyledButton("Delete", new Color(244, 67, 54));
        refreshButton = createStyledButton("Refresh", new Color(255, 152, 0));
        backButton = createStyledButton("Back to Dashboard", new Color(158, 158, 158));

        updateButton.setEnabled(false);
        deleteButton.setEnabled(false);

        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        panel.add(refreshButton);
        panel.add(backButton);

        addButton.addActionListener(this::addNewRecord);
        updateButton.addActionListener(this::updateRecord);
        deleteButton.addActionListener(this::deleteRecord);
        refreshButton.addActionListener(e -> loadTableData());
        backButton.addActionListener(e -> mainFrame.showScreen("DASHBOARD"));

        return panel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(color.darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // CHANGED FROM private TO public
    public void loadTableData() {
        try {
            tableModel.setRowCount(0);

            List<UserProfile> profiles = CSVService.loadProfiles();
            for (UserProfile profile : profiles) {
                tableModel.addRow(new Object[]{
                        profile.getName(),
                        profile.getGender(),
                        profile.getAge(),
                        profile.getHeight(),
                        profile.getWeight(),
                        profile.getActivityLevel(),
                        CalculatorService.round(profile.getNutritionData().getBmr()),
                        CalculatorService.round(profile.getNutritionData().getTdee()),
                        CalculatorService.round(profile.getNutritionData().getProtein()),
                        CalculatorService.round(profile.getNutritionData().getCarbs()),
                        CalculatorService.round(profile.getNutritionData().getFat())
                });
            }

            clearInputFields();
            updateButton.setEnabled(false);
            deleteButton.setEnabled(false);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading data: " + e.getMessage(),
                    "Load Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSelectedRowToForm() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow != -1) {
            nameField.setText(tableModel.getValueAt(selectedRow, 0).toString());
            genderCombo.setSelectedItem(tableModel.getValueAt(selectedRow, 1).toString());
            ageField.setText(tableModel.getValueAt(selectedRow, 2).toString());
            heightField.setText(tableModel.getValueAt(selectedRow, 3).toString());
            weightField.setText(tableModel.getValueAt(selectedRow, 4).toString());
            activityField.setText(tableModel.getValueAt(selectedRow, 5).toString());

            updateButton.setEnabled(true);
            deleteButton.setEnabled(true);
        }
    }

    private void addNewRecord(ActionEvent e) {
        try {
            UserProfile newProfile = createProfileFromInput();

            tableModel.addRow(new Object[]{
                    newProfile.getName(),
                    newProfile.getGender(),
                    newProfile.getAge(),
                    newProfile.getHeight(),
                    newProfile.getWeight(),
                    newProfile.getActivityLevel(),
                    CalculatorService.round(newProfile.getNutritionData().getBmr()),
                    CalculatorService.round(newProfile.getNutritionData().getTdee()),
                    CalculatorService.round(newProfile.getNutritionData().getProtein()),
                    CalculatorService.round(newProfile.getNutritionData().getCarbs()),
                    CalculatorService.round(newProfile.getNutritionData().getFat())
            });

            saveAllToCSV();

            JOptionPane.showMessageDialog(this,
                    "Record added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            clearInputFields();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid input: " + ex.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRecord(ActionEvent e) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a row to update.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            UserProfile updatedProfile = createProfileFromInput();

            tableModel.setValueAt(updatedProfile.getName(), selectedRow, 0);
            tableModel.setValueAt(updatedProfile.getGender(), selectedRow, 1);
            tableModel.setValueAt(updatedProfile.getAge(), selectedRow, 2);
            tableModel.setValueAt(updatedProfile.getHeight(), selectedRow, 3);
            tableModel.setValueAt(updatedProfile.getWeight(), selectedRow, 4);
            tableModel.setValueAt(updatedProfile.getActivityLevel(), selectedRow, 5);
            tableModel.setValueAt(
                    CalculatorService.round(updatedProfile.getNutritionData().getBmr()), selectedRow, 6);
            tableModel.setValueAt(
                    CalculatorService.round(updatedProfile.getNutritionData().getTdee()), selectedRow, 7);
            tableModel.setValueAt(
                    CalculatorService.round(updatedProfile.getNutritionData().getProtein()), selectedRow, 8);
            tableModel.setValueAt(
                    CalculatorService.round(updatedProfile.getNutritionData().getCarbs()), selectedRow, 9);
            tableModel.setValueAt(
                    CalculatorService.round(updatedProfile.getNutritionData().getFat()), selectedRow, 10);

            saveAllToCSV();

            JOptionPane.showMessageDialog(this,
                    "Record updated successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid input: " + ex.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteRecord(ActionEvent e) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a row to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int response = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this record?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            tableModel.removeRow(selectedRow);
            saveAllToCSV();

            clearInputFields();
            updateButton.setEnabled(false);
            deleteButton.setEnabled(false);
        }
    }

    private UserProfile createProfileFromInput() {
        return new UserProfile(
                nameField.getText().trim(),
                genderCombo.getSelectedItem().toString(),
                Integer.parseInt(ageField.getText().trim()),
                Double.parseDouble(heightField.getText().trim()),
                Double.parseDouble(weightField.getText().trim()),
                Integer.parseInt(activityField.getText().trim())
        );
    }

    private void saveAllToCSV() {
        try {
            List<UserProfile> profiles = CSVService.loadProfiles();
            profiles.clear();

            for (int i = 0; i < tableModel.getRowCount(); i++) {
                UserProfile profile = new UserProfile(
                        tableModel.getValueAt(i, 0).toString(),
                        tableModel.getValueAt(i, 1).toString(),
                        Integer.parseInt(tableModel.getValueAt(i, 2).toString()),
                        Double.parseDouble(tableModel.getValueAt(i, 3).toString()),
                        Double.parseDouble(tableModel.getValueAt(i, 4).toString()),
                        Integer.parseInt(tableModel.getValueAt(i, 5).toString())
                );
                profiles.add(profile);
            }

            CSVService.saveProfiles(profiles);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error saving data: " + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearInputFields() {
        nameField.setText("");
        genderCombo.setSelectedIndex(0);
        ageField.setText("");
        heightField.setText("");
        weightField.setText("");
        activityField.setText("");
    }
}