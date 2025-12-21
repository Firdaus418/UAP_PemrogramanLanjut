package ui.screens;

import ui.MainFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DashboardScreen extends JPanel {
    private MainFrame mainFrame;

    public DashboardScreen(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // HEADER (layout fixed for vertical centering)
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(getWidth(), 80));

        JLabel titleLabel = new JLabel("Nutrition Dashboard");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.BLACK);
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        menuPanel.setBackground(new Color(240, 240, 240));

        JButton inputButton = createMenuButton("Input Data", "➕", new Color(76, 175, 80));
        JButton tableButton = createMenuButton("View Table", "📋", new Color(33, 150, 243));
        JButton exitButton = createMenuButton("Exit", "🚪", new Color(244, 67, 54));
        JButton logoutButton = createMenuButton("Logout", "🔒", new Color(255, 152, 0));

        menuPanel.add(inputButton);
        menuPanel.add(tableButton);
        menuPanel.add(logoutButton);
        menuPanel.add(exitButton);

        add(menuPanel, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(245, 245, 245));
        JLabel footerLabel = new JLabel("Nutrition Recommendation System v1.0");
        footerLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        footerLabel.setForeground(Color.DARK_GRAY);
        footerPanel.add(footerLabel);

        add(footerPanel, BorderLayout.SOUTH);

        inputButton.addActionListener(e -> mainFrame.showScreen("INPUT"));
        tableButton.addActionListener(e -> mainFrame.showScreen("TABLE"));

        logoutButton.addActionListener(e -> {
            int response = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION);

            if (response == JOptionPane.YES_OPTION) {
                mainFrame.showScreen("LOGIN");
            }
        });

        exitButton.addActionListener(e -> {
            int response = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);

            if (response == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private JButton createMenuButton(String text, String icon, Color color) {
        JButton button = new JButton("<html><center><span style='font-size:24px'>" + icon +
                "</span><br>" + text + "</center></html>");
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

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
}
