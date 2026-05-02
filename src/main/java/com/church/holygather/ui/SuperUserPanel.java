package com.church.holygather.ui;

import com.church.holygather.model.Conference;
import com.church.holygather.model.Member;
import com.church.holygather.model.User;
import com.church.holygather.repository.ConferenceDAO;
import com.church.holygather.repository.MemberDAO;
import com.church.holygather.repository.UserDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class SuperUserPanel extends JPanel {
    private MainFrame mainFrame;
    private ConferenceDAO conferenceDAO = new ConferenceDAO();
    private UserDAO userDAO = new UserDAO();
    private MemberDAO memberDAO = new MemberDAO();

    public SuperUserPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(StyleConstants.SOFT_CREAM);

        // Header with Logo
        JPanel topPanel = new JPanel(new GridBagLayout());
        topPanel.setBackground(StyleConstants.BURGUNDY);
        topPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 8, 0, StyleConstants.GOLD_ACCENT));
        GridBagConstraints hgbc = new GridBagConstraints();
        hgbc.insets = new Insets(10, 20, 10, 20);

        mainFrame.addLogo(topPanel, "/images/OfficialLogo.png", 150, hgbc);

        hgbc.gridx = 1; hgbc.weightx = 1.0;
        JLabel header = new JLabel("SUPERADMIN DASHBOARD", JLabel.CENTER);
        header.setFont(StyleConstants.HEADER_FONT);
        header.setForeground(Color.WHITE);
        topPanel.add(header, hgbc);

        hgbc.gridx = 2; hgbc.weightx = 0;
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(StyleConstants.REGULAR_FONT);
        logoutBtn.addActionListener(e -> mainFrame.showPanel("LOGIN"));
        topPanel.add(logoutBtn, hgbc);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(StyleConstants.SUBHEADER_FONT);
        tabbedPane.setBackground(StyleConstants.SOFT_CREAM);

        tabbedPane.addTab("Manage Conferences", createConferencePanel());
        tabbedPane.addTab("User Administration", createUserManagementPanel());
        tabbedPane.addTab("Conference Attendees", createConferenceAttendeesPanel());

        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 2) {
                refreshAttendeeConferenceList();
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private JComboBox<Conference> attendeesConfCombo;
    private Runnable refreshAttendeesTable;

    private void refreshAttendeeConferenceList() {
        if (attendeesConfCombo != null) {
            attendeesConfCombo.removeAllItems();
            List<Conference> conferences = conferenceDAO.getAllConferences();
            for (Conference c : conferences) {
                attendeesConfCombo.addItem(c);
            }
            if (refreshAttendeesTable != null) refreshAttendeesTable.run();
        }
    }

    private JPanel createConferencePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StyleConstants.SOFT_CREAM);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField nameField = createStyledTextField();
        JTextField venueField = createStyledTextField();
        JTextField capacityField = createStyledTextField();
        JTextField dateField = createStyledTextField();
        JTextField daysField = createStyledTextField();
        JTextField priceRegField = createStyledTextField();
        JTextField priceHotelField = createStyledTextField();
        JTextField priceFoodField = createStyledTextField();

        addFormField(formPanel, "Conference Name:", nameField, gbc, 0);
        addFormField(formPanel, "Venue:", venueField, gbc, 1);
        addFormField(formPanel, "Capacity:", capacityField, gbc, 2);
        addFormField(formPanel, "Start Date (YYYY-MM-DD):", dateField, gbc, 3);
        addFormField(formPanel, "Duration (Days):", daysField, gbc, 4);
        addFormField(formPanel, "Price (Reg Only):", priceRegField, gbc, 5);
        addFormField(formPanel, "Price (Reg + Hotel):", priceHotelField, gbc, 6);
        addFormField(formPanel, "Price (Reg + Hotel + Food):", priceFoodField, gbc, 7);

        JButton saveBtn = mainFrame.createStyledButton("CREATE CONFERENCE");
        gbc.gridy = 8; gbc.gridx = 1;
        gbc.insets = new Insets(40, 15, 15, 15);
        formPanel.add(saveBtn, gbc);

        saveBtn.addActionListener(e -> {
            try {
                Conference conf = Conference.builder()
                        .name(nameField.getText())
                        .venue(venueField.getText())
                        .capacity(Integer.parseInt(capacityField.getText()))
                        .startDate(LocalDate.parse(dateField.getText()))
                        .durationDays(Integer.parseInt(daysField.getText()))
                        .priceReg(new BigDecimal(priceRegField.getText()))
                        .priceHotel(new BigDecimal(priceHotelField.getText()))
                        .priceFood(new BigDecimal(priceFoodField.getText()))
                        .build();
                conferenceDAO.addConference(conf);
                JOptionPane.showMessageDialog(this, "Conference Created Successfully!");
                clearFields(nameField, venueField, capacityField, dateField, daysField, priceRegField, priceHotelField, priceFoodField);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        panel.add(new JScrollPane(formPanel), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createUserManagementPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StyleConstants.SOFT_CREAM);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel addPanel = new JPanel(new GridBagLayout());
        addPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField userField = createStyledTextField();
        JPasswordField passField = new JPasswordField(15);
        passField.setFont(StyleConstants.INPUT_FONT);
        passField.setBorder(userField.getBorder());

        addFormField(addPanel, "New Username:", userField, gbc, 0);
        addFormField(addPanel, "New Password:", passField, gbc, 1);

        JButton addBtn = mainFrame.createStyledButton("ADD USER ACCOUNT");
        gbc.gridy = 2; gbc.gridx = 1;
        addPanel.add(addBtn, gbc);

        String[] columns = {"ID", "Username", "Role"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable userTable = new JTable(model);
        userTable.setFont(StyleConstants.REGULAR_FONT);
        userTable.setRowHeight(50);
        userTable.getTableHeader().setFont(StyleConstants.SUBHEADER_FONT);
        userTable.getTableHeader().setBackground(StyleConstants.BURGUNDY);
        userTable.getTableHeader().setForeground(Color.WHITE);

        Runnable refreshUsers = () -> {
            model.setRowCount(0);
            List<User> users = userDAO.getAllUsers();
            for (User u : users) {
                model.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole()});
            }
        };

        refreshUsers.run();

        addBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if (!user.isEmpty() && !pass.isEmpty()) {
                userDAO.addUser(User.builder().username(user).password(pass).role("USER").build());
                JOptionPane.showMessageDialog(this, "User Account Added!");
                userField.setText("");
                passField.setText("");
                refreshUsers.run();
            }
        });

        JButton deleteBtn = new JButton("DELETE SELECTED USER");
        deleteBtn.setFont(StyleConstants.BUTTON_FONT);
        deleteBtn.setBackground(new Color(150, 0, 0));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row != -1) {
                int id = (int) model.getValueAt(row, 0);
                userDAO.deleteUser(id);
                refreshUsers.run();
            }
        });

        panel.add(addPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(userTable), BorderLayout.CENTER);
        panel.add(deleteBtn, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createConferenceAttendeesPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(StyleConstants.SOFT_CREAM);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel selectionPanel = new JPanel(new GridBagLayout());
        selectionPanel.setOpaque(false);
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.insets = new Insets(10, 10, 10, 10);
        sgbc.anchor = GridBagConstraints.WEST;

        JLabel selectLabel = new JLabel("Select Conference: ");
        selectLabel.setFont(StyleConstants.REGULAR_FONT);
        selectLabel.setForeground(StyleConstants.BURGUNDY);
        selectionPanel.add(selectLabel, sgbc);

        attendeesConfCombo = new JComboBox<>();
        attendeesConfCombo.setFont(StyleConstants.INPUT_FONT);
        attendeesConfCombo.setPreferredSize(new Dimension(500, 50));
        
        attendeesConfCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Conference) {
                    setText(((Conference) value).getName());
                }
                return this;
            }
        });

        sgbc.gridx = 1;
        sgbc.weightx = 1.0;
        sgbc.fill = GridBagConstraints.HORIZONTAL;
        selectionPanel.add(attendeesConfCombo, sgbc);

        String[] columns = {"Name", "Church", "UUID", "Registration Type"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable attendeesTable = new JTable(model);
        attendeesTable.setFont(StyleConstants.REGULAR_FONT);
        attendeesTable.setRowHeight(50);
        attendeesTable.getTableHeader().setFont(StyleConstants.SUBHEADER_FONT);
        attendeesTable.getTableHeader().setBackground(StyleConstants.BURGUNDY);
        attendeesTable.getTableHeader().setForeground(Color.WHITE);

        refreshAttendeesTable = () -> {
            model.setRowCount(0);
            Conference selectedConf = (Conference) attendeesConfCombo.getSelectedItem();
            if (selectedConf != null) {
                List<Member> members = memberDAO.getMembersByConferenceId(selectedConf.getId());
                for (Member m : members) {
                    model.addRow(new Object[]{m.getName(), m.getChurch(), m.getUuid(), m.getPackageType()});
                }
            }
        };

        attendeesConfCombo.addActionListener(e -> refreshAttendeesTable.run());
        
        panel.add(selectionPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(attendeesTable), BorderLayout.CENTER);

        return panel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(20);
        StyleConstants.styleTextField(field);
        return field;
    }

    private void addFormField(JPanel panel, String label, JComponent field, GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        gbc.gridx = 0;
        JLabel lbl = new JLabel(label);
        lbl.setFont(StyleConstants.REGULAR_FONT);
        lbl.setForeground(StyleConstants.BURGUNDY);
        panel.add(lbl, gbc);
        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private void clearFields(JTextField... fields) {
        for (JTextField f : fields) f.setText("");
    }
}
