package com.church.holygather.ui;

import com.church.holygather.model.User;
import com.church.holygather.repository.UserDAO;
import javax.swing.*;
import java.awt.*;
import java.io.InputStream;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.util.Optional;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private UserDAO userDAO = new UserDAO();

    public MainFrame() {
        setTitle("HolyGather - Ladies Ministry Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1600, 1000));
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPanel(), "LOGIN");
        
        add(mainPanel);
        setLocationRelativeTo(null);
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StyleConstants.SOFT_CREAM);

        // Sidebar - Using lm.png (Ladies Ministry Image)
        JPanel sidePanel = new JPanel(new GridBagLayout());
        sidePanel.setBackground(StyleConstants.BURGUNDY);
        sidePanel.setPreferredSize(new Dimension(700, 0));
        sidePanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 10, StyleConstants.GOLD_ACCENT));
        
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.gridx = 0; sgbc.gridy = 0;
        sgbc.insets = new Insets(20, 20, 20, 20);

        // Sidebar uses lm.png for a beautiful ladies ministry theme entrance
        addLogo(sidePanel, "/images/lm.png", 600, sgbc);

        // Main Login Area
        JPanel mainArea = new JPanel(new GridBagLayout());
        mainArea.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 80, 20, 80);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("HolyGather");
        title.setFont(StyleConstants.TITLE_FONT);
        title.setForeground(StyleConstants.BURGUNDY);
        gbc.gridx = 0; gbc.gridy = 0;
        mainArea.add(title, gbc);

        JLabel sub = new JLabel("Ladies Ministry Gathering System");
        sub.setFont(StyleConstants.SUBHEADER_FONT);
        sub.setForeground(StyleConstants.ROSE_GOLD);
        gbc.gridy = 1;
        mainArea.add(sub, gbc);

        gbc.gridy = 2; gbc.insets = new Insets(80, 80, 10, 80);
        JLabel userLbl = new JLabel("Username");
        userLbl.setFont(StyleConstants.REGULAR_FONT);
        mainArea.add(userLbl, gbc);

        gbc.gridy = 3; gbc.insets = new Insets(0, 80, 20, 80);
        JTextField userField = new JTextField(15);
        StyleConstants.styleTextField(userField);
        mainArea.add(userField, gbc);

        gbc.gridy = 4; gbc.insets = new Insets(10, 80, 10, 80);
        JLabel passLbl = new JLabel("Password");
        passLbl.setFont(StyleConstants.REGULAR_FONT);
        mainArea.add(passLbl, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(0, 80, 60, 80);
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(StyleConstants.INPUT_FONT);
        passField.setBorder(userField.getBorder());
        mainArea.add(passField, gbc);

        gbc.gridy = 6;
        JButton loginBtn = new JButton("LOGIN TO GATHERING");
        StyleConstants.styleButton(loginBtn);
        mainArea.add(loginBtn, gbc);

        loginBtn.addActionListener(e -> {
            String u = userField.getText();
            String p = new String(passField.getPassword());
            Optional<User> auth = userDAO.authenticate(u, p);
            if (auth.isPresent()) {
                if (auth.get().getRole().equals("SUPERUSER")) showPanel("SUPERUSER");
                else showPanel("USER_DASHBOARD");
                userField.setText("");
                passField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Security Verification Failed", "Access Denied", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(sidePanel, BorderLayout.WEST);
        panel.add(mainArea, BorderLayout.CENTER);
        return panel;
    }

    public void addLogo(JPanel panel, String path, int width, GridBagConstraints gbc) {
        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is != null) {
                BufferedImage img = ImageIO.read(is);
                if (img != null) {
                    Image dimg = img.getScaledInstance(width, -1, Image.SCALE_SMOOTH);
                    panel.add(new JLabel(new ImageIcon(dimg)), gbc);
                }
            }
        } catch (Exception e) {}
    }

    public void showPanel(String name) {
        if (name.equals("SUPERUSER")) mainPanel.add(new SuperUserPanel(this), "SUPERUSER");
        else if (name.equals("USER_DASHBOARD")) mainPanel.add(new UserDashboard(this), "USER_DASHBOARD");
        else if (name.equals("REGISTRATION")) mainPanel.add(new RegistrationPanel(this), "REGISTRATION");
        else if (name.equals("CHECKER")) mainPanel.add(new CheckerPanel(this), "CHECKER");
        cardLayout.show(mainPanel, name);
    }

    public JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        StyleConstants.styleButton(btn);
        return btn;
    }
}
