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
    private String selectedRole = "";
    private JLabel roleTitle;

    public MainFrame() {
        setTitle("HolyGather - Ladies Ministry Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1600, 1000));
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createRoleSelectionPanel(), "ROLE_SELECTION");
        mainPanel.add(createLoginPanel(), "LOGIN");
        
        add(mainPanel);
        setLocationRelativeTo(null);
    }

    private JPanel createRoleSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StyleConstants.SOFT_CREAM);

        JPanel sidePanel = new JPanel(new GridBagLayout());
        sidePanel.setBackground(StyleConstants.BURGUNDY);
        sidePanel.setPreferredSize(new Dimension(700, 0));
        sidePanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 10, StyleConstants.GOLD_ACCENT));
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.gridx = 0; sgbc.gridy = 0; sgbc.insets = new Insets(20, 20, 20, 20);
        addLogo(sidePanel, "/images/lm.png", 600, sgbc);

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

        JLabel sub = new JLabel("Choose Your Access Level");
        sub.setFont(StyleConstants.SUBHEADER_FONT);
        sub.setForeground(StyleConstants.ROSE_GOLD);
        gbc.gridy = 1;
        mainArea.add(sub, gbc);

        JButton superBtn = new JButton("LOGIN AS SUPERADMIN");
        StyleConstants.styleButton(superBtn);
        gbc.gridy = 2; gbc.insets = new Insets(100, 80, 20, 80);
        mainArea.add(superBtn, gbc);

        JButton adminBtn = new JButton("LOGIN AS ADMIN");
        StyleConstants.styleButton(adminBtn);
        gbc.gridy = 3; gbc.insets = new Insets(20, 80, 20, 80);
        mainArea.add(adminBtn, gbc);

        superBtn.addActionListener(e -> {
            selectedRole = "ROLE_SUPERADMIN";
            showPanel("LOGIN");
        });

        adminBtn.addActionListener(e -> {
            selectedRole = "ROLE_ADMIN";
            showPanel("LOGIN");
        });

        panel.add(sidePanel, BorderLayout.WEST);
        panel.add(mainArea, BorderLayout.CENTER);
        return panel;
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

        roleTitle = new JLabel("ACCESS");
        roleTitle.setFont(new Font("Verdana", Font.BOLD, 32));
        roleTitle.setForeground(StyleConstants.GOLD_ACCENT);
        roleTitle.setHorizontalAlignment(JLabel.CENTER);
        gbc.gridy = 2;
        gbc.insets = new Insets(20, 80, 20, 80);
        mainArea.add(roleTitle, gbc);

        gbc.gridy = 3; gbc.insets = new Insets(40, 80, 10, 80);
        JLabel userLbl = new JLabel("Username");
        userLbl.setFont(StyleConstants.REGULAR_FONT);
        mainArea.add(userLbl, gbc);

        gbc.gridy = 4; gbc.insets = new Insets(0, 80, 20, 80);
        JTextField userField = new JTextField(15);
        StyleConstants.styleTextField(userField);
        mainArea.add(userField, gbc);

        gbc.gridy = 5; gbc.insets = new Insets(10, 80, 10, 80);
        JLabel passLbl = new JLabel("Password");
        passLbl.setFont(StyleConstants.REGULAR_FONT);
        mainArea.add(passLbl, gbc);

        gbc.gridy = 6; gbc.insets = new Insets(0, 80, 30, 80);
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(StyleConstants.INPUT_FONT);
        passField.setBorder(userField.getBorder());
        mainArea.add(passField, gbc);

        gbc.gridy = 7;
        JButton loginBtn = new JButton("LOGIN TO GATHERING");
        StyleConstants.styleButton(loginBtn);
        mainArea.add(loginBtn, gbc);

        JButton backBtn = new JButton("BACK");
        backBtn.setFont(StyleConstants.REGULAR_FONT);
        backBtn.setBackground(Color.GRAY);
        backBtn.setForeground(Color.WHITE);
        gbc.gridy = 8;
        gbc.insets = new Insets(20, 80, 20, 80);
        mainArea.add(backBtn, gbc);

        backBtn.addActionListener(e -> showPanel("ROLE_SELECTION"));

        loginBtn.addActionListener(e -> {
            String u = userField.getText();
            String p = new String(passField.getPassword());
            Optional<User> auth = userDAO.authenticate(u, p);
            if (auth.isPresent()) {
                User user = auth.get();
                if (user.getRole().equals(selectedRole)) {
                    if (user.getRole().equals("ROLE_SUPERADMIN")) showPanel("SUPERUSER");
                    else showPanel("USER_DASHBOARD");
                    userField.setText("");
                    passField.setText("");
                } else {
                    String roleName = selectedRole.equals("ROLE_SUPERADMIN") ? "Superadmin" : "Admin";
                    JOptionPane.showMessageDialog(this, "Access Denied: This account is not a " + roleName, "Security Error", JOptionPane.ERROR_MESSAGE);
                }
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
        if (name.equals("LOGIN")) {
            roleTitle.setText(selectedRole.equals("ROLE_SUPERADMIN") ? "SUPERADMIN ACCESS" : "ADMIN ACCESS");
        }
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
