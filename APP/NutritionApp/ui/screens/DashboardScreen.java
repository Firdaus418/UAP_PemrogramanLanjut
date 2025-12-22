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
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);

        add(headerPanel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        menuPanel.setBackground(new Color(240, 240, 240));

        JButton inputButton = createMenuButton("Input Data\n", "➕", new Color(76, 175, 80));
        JButton tableButton = createMenuButton("View Table\n", "📋", new Color(33, 150, 243));
        JButton exitButton = createMenuButton("Exit\n", "🚪", new Color(244, 67, 54));
        JButton logoutButton = createMenuButton("Logout\n", "🔒", new Color(255, 152, 0));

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
        JButton button = new JButton(
                "<html>" +
                        "<div style='display:flex; align-items:center;'>" +
                        "<span style='display:inline-block; width:32px; text-align:center; font-size:26px; margin-right:12px'>" +
                        icon +
                        "</span>" +
                        "<span style='font-size:18px'>" + text + "</span>" +
                        "</div>" +
                        "</html>"
        );

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false); // for rounded paint
        button.setOpaque(false);

        // Comfortable padding + GridLayout-proof sizing
        button.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        button.setMinimumSize(new Dimension(260, 80));

        // Rounded corners + hover animation
        JButton finalButton = button;
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                finalButton.putClientProperty("bg", color.darker());
                finalButton.repaint();
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                finalButton.putClientProperty("bg", color);
                finalButton.repaint();
            }
        });

        // Custom paint for rounded background
        button = new JButton(button.getText()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = (Color) getClientProperty("bg");
                if (bg == null) bg = color;
                g2.setColor(bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g2.dispose();
                super.paintComponent(g);
            }
        };

        // Re-apply essentials after wrap
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        button.setMinimumSize(new Dimension(260, 80));
        button.putClientProperty("bg", color);

        return button;
    }

}
