import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set look and feel to system default for better appearance
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // If system look and feel fails, continue with default
                System.err.println("Warning: Could not set system look and feel");
                e.printStackTrace();
            }

            // Create and show the main application window
            new ui.MainFrame();
        });
    }
}