package com.church.holygather.ui;

import javax.swing.*;
import java.awt.*;

public class UserDashboard extends JPanel {
    private MainFrame mainFrame;

    public UserDashboard(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(StyleConstants.SOFT_CREAM);

        // Header Area with Logo and Title
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(StyleConstants.BURGUNDY);
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 8, 0, StyleConstants.GOLD_ACCENT));
        
        GridBagConstraints hgbc = new GridBagConstraints();
        hgbc.insets = new Insets(20, 20, 20, 20);

        // Header Logo
        mainFrame.addLogo(headerPanel, "/images/OfficialLogo.png", 200, hgbc);

        hgbc.gridx = 1;
        JLabel titleLabel = new JLabel("LADIES MINISTRY GATHERING");
        titleLabel.setFont(StyleConstants.HEADER_FONT);
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel, hgbc);

        // Center Menu Area
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(40, 40, 40, 40);

        JButton regBtn = createMenuButton("REGISTER NEW MEMBER", "Add attendees to the conference");
        gbc.gridx = 0; gbc.gridy = 0;
        menuPanel.add(regBtn, gbc);

        JButton checkBtn = createMenuButton("UUID EVENT CHECKER", "Validate IDs and Track Meals");
        gbc.gridx = 1;
        menuPanel.add(checkBtn, gbc);

        // Footer Area
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setOpaque(false);
        JButton logoutBtn = new JButton("Logout System");
        logoutBtn.setFont(StyleConstants.REGULAR_FONT);
        logoutBtn.addActionListener(e -> mainFrame.showPanel("LOGIN"));
        footer.add(logoutBtn);

        add(headerPanel, BorderLayout.NORTH);
        add(menuPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        regBtn.addActionListener(e -> mainFrame.showPanel("REGISTRATION"));
        checkBtn.addActionListener(e -> mainFrame.showPanel("CHECKER"));
    }

    private JButton createMenuButton(String text, String subtext) {
        JButton btn = new JButton("<html><center>" + text + "<br><font size='5' color='#D4AF37'>" + subtext + "</font></center></html>");
        btn.setPreferredSize(new Dimension(600, 300));
        btn.setFont(StyleConstants.BUTTON_FONT);
        btn.setBackground(StyleConstants.BURGUNDY);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(StyleConstants.GOLD_ACCENT, 4),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        return btn;
    }
}
