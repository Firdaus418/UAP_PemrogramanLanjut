package ui.screens;

import models.UserProfile;
import services.CalculatorService;
import services.CSVService;
import ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class InputScreen extends JPanel {
    private MainFrame mainFrame;
    private JTextField nameField;
    private JComboBox<String> genderCombo;
    private JTextField ageField;
    private JTextField heightField;
    private JTextField weightField;
    private JTextField activityField;
    private JLabel resultLabel;
    private JButton calculateButton;
    private JButton saveButton;
    private JButton clearButton;
    private JButton backButton;

    public InputScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(new Color(0, 102, 204));
        JLabel titleLabel = new JLabel("Input Nutrition Data");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLACK);
        titlePanel.add(titleLabel);

        add(titlePanel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mainPanel.add(createInputPanel(), BorderLayout.CENTER);
        mainPanel.add(createResultPanel(), BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
        add(createButtonPanel(), BorderLayout.SOUTH);
    }

    private JPanel createInputPanel() {
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 15, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder("User Information"));

        nameField = new JTextField();
        genderCombo = new JComboBox<>(new String[]{"Male", "Female"});
        ageField = new JTextField();
        heightField = new JTextField();
        weightField = new JTextField();
        activityField = new JTextField();

        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderCombo);
        inputPanel.add(new JLabel("Age (years):"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Height (cm):"));
        inputPanel.add(heightField);
        inputPanel.add(new JLabel("Weight (kg):"));
        inputPanel.add(weightField);
        inputPanel.add(new JLabel("Workouts per Week:"));
        inputPanel.add(activityField);

        return inputPanel;
    }

    private JPanel createResultPanel() {
        JPanel resultPanel = new JPanel(new BorderLayout());
        resultPanel.setBorder(BorderFactory.createTitledBorder("Calculation Results"));
        resultPanel.setBackground(new Color(240, 248, 255));

        resultLabel = new JLabel("Enter data and click 'Calculate'");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultLabel.setForeground(new Color(0, 102, 204));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);
        resultLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        resultPanel.add(resultLabel, BorderLayout.CENTER);
        return resultPanel;
    }

    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(new Color(245, 245, 245));

        calculateButton = createStyledButton("Calculate", new Color(76, 175, 80));
        saveButton = createStyledButton("Save to CSV", new Color(33, 150, 243));
        clearButton = createStyledButton("Clear", new Color(255, 152, 0));
        backButton = createStyledButton("Back to Dashboard", new Color(158, 158, 158));

        saveButton.setEnabled(false);

        buttonPanel.add(calculateButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(backButton);

        calculateButton.addActionListener(this::calculate);
        saveButton.addActionListener(this::saveToCSV);
        clearButton.addActionListener(e -> clearFields());
        backButton.addActionListener(e -> mainFrame.showScreen("DASHBOARD"));

        return buttonPanel;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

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

    private void calculate(ActionEvent e) {
        try {
            UserProfile profile = createProfileFromInput();
            double tdee = CalculatorService.round(profile.getNutritionData().getTdee());
            double protein = CalculatorService.round(profile.getNutritionData().getProtein());
            double carbs = CalculatorService.round(profile.getNutritionData().getCarbs());
            double fat = CalculatorService.round(profile.getNutritionData().getFat());

            String result = String.format(
                    "<html><div style='text-align: center;'>" +
                            "<b>Results:</b><br>" +
                            "TDEE: <font color='green'>%.1f kcal</font><br>" +
                            "Protein: %.1f g | Carbs: %.1f g | Fat: %.1f g" +
                            "</div></html>",
                    tdee, protein, carbs, fat
            );

            resultLabel.setText(result);
            saveButton.setEnabled(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid input. Please check all fields.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void saveToCSV(ActionEvent e) {
        try {
            UserProfile profile = createProfileFromInput();
            List<UserProfile> profiles = CSVService.loadProfiles();
            profiles.add(profile);
            CSVService.saveProfiles(profiles);

            JOptionPane.showMessageDialog(this,
                    "Profile saved successfully!",
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            clearFields();
            saveButton.setEnabled(false);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error saving: " + ex.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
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

    private void clearFields() {
        nameField.setText("");
        genderCombo.setSelectedIndex(0);
        ageField.setText("");
        heightField.setText("");
        weightField.setText("");
        activityField.setText("");
        resultLabel.setText("Enter data and click 'Calculate'");
        nameField.requestFocus();
    }
}