package ui;

import ui.screens.*;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private LoginScreen loginScreen;
    private DashboardScreen dashboardScreen;
    private InputScreen inputScreen;
    private TableScreen tableScreen;

    public MainFrame() {
        initializeFrame();
        initializeScreens();
        showScreen("LOGIN");
    }

    private void initializeFrame() {
        setTitle("Nutrition Recommendation System");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        add(mainPanel);

        setVisible(true);
    }

    private void initializeScreens() {
        loginScreen = new LoginScreen(this);
        dashboardScreen = new DashboardScreen(this);
        inputScreen = new InputScreen(this);
        tableScreen = new TableScreen(this);

        mainPanel.add(loginScreen, "LOGIN");
        mainPanel.add(dashboardScreen, "DASHBOARD");
        mainPanel.add(inputScreen, "INPUT");
        mainPanel.add(tableScreen, "TABLE");
    }

    public void showScreen(String screenName) {
        cardLayout.show(mainPanel, screenName);

        if (screenName.equals("LOGIN")) {
            loginScreen.reset();
        }

        if (screenName.equals("TABLE")) {
            tableScreen.loadTableData(); // Now this works because loadTableData is public
        }

        updateTitle(screenName);
        revalidate();
        repaint();
    }

    private void updateTitle(String screenName) {
        String title = "Nutrition Recommendation System";

        switch (screenName) {
            case "LOGIN":
                setTitle(title + " - Login");
                break;
            case "DASHBOARD":
                setTitle(title + " - Dashboard");
                break;
            case "INPUT":
                setTitle(title + " - Input Data");
                break;
            case "TABLE":
                setTitle(title + " - Data Table");
                break;
        }
    }
}