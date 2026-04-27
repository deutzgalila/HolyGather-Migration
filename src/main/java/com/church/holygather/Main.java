package com.church.holygather;

import com.church.holygather.ui.MainFrame;
import com.church.holygather.util.DatabaseHelper;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Initialize offline database
        DatabaseHelper.initializeDatabase();

        // Launch UI
        SwingUtilities.invokeLater(() -> {
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
        });
    }
}
