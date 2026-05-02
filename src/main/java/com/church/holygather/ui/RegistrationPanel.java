package com.church.holygather.ui;

import com.church.holygather.model.Conference;
import com.church.holygather.model.Member;
import com.church.holygather.repository.ConferenceDAO;
import com.church.holygather.repository.MemberDAO;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.UUID;

public class RegistrationPanel extends JPanel {
    private MainFrame mainFrame;
    private ConferenceDAO conferenceDAO = new ConferenceDAO();
    private MemberDAO memberDAO = new MemberDAO();

    public RegistrationPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(StyleConstants.SOFT_CREAM);

        // Header
        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(StyleConstants.BURGUNDY);
        headerPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 8, 0, StyleConstants.GOLD_ACCENT));
        GridBagConstraints hgbc = new GridBagConstraints();
        hgbc.insets = new Insets(10, 20, 10, 20);
        mainFrame.addLogo(headerPanel, "/images/OfficialLogo.png", 120, hgbc);

        hgbc.gridx = 1; hgbc.weightx = 1.0;
        JLabel header = new JLabel("NEW MEMBER REGISTRATION", JLabel.CENTER);
        header.setFont(StyleConstants.HEADER_FONT);
        header.setForeground(Color.WHITE);
        headerPanel.add(header, hgbc);
        add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(20, 20, 20, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        List<Conference> conferences = conferenceDAO.getAllConferences();
        JComboBox<Conference> confCombo = new JComboBox<>(conferences.toArray(new Conference[0]));
        confCombo.setFont(StyleConstants.INPUT_FONT);
        confCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Conference) setText(((Conference) value).getName());
                return this;
            }
        });

        JTextField nameField = new JTextField(20);
        StyleConstants.styleTextField(nameField);
        JTextField churchField = new JTextField(20);
        StyleConstants.styleTextField(churchField);
        String[] packages = {"REG_ONLY", "HOTEL", "HOTEL_FOOD"};
        JComboBox<String> packageCombo = new JComboBox<>(packages);
        packageCombo.setFont(StyleConstants.INPUT_FONT);

        addFormField(formPanel, "Select Conference:", confCombo, gbc, 0);
        addFormField(formPanel, "Member Name:", nameField, gbc, 1);
        addFormField(formPanel, "Church Name:", churchField, gbc, 2);
        addFormField(formPanel, "Selected Package:", packageCombo, gbc, 3);

        JButton registerBtn = mainFrame.createStyledButton("GENERATE OFFICIAL ID & REGISTER");
        gbc.gridy = 4; gbc.gridx = 1;
        gbc.insets = new Insets(50, 20, 20, 20);
        formPanel.add(registerBtn, gbc);

        JButton backBtn = new JButton("Return to Dashboard");
        backBtn.setFont(StyleConstants.REGULAR_FONT);
        gbc.gridy = 5;
        formPanel.add(backBtn, gbc);

        add(new JScrollPane(formPanel), BorderLayout.CENTER);

        registerBtn.addActionListener(e -> {
            Conference selected = (Conference) confCombo.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Please select a conference");
                return;
            }
            String uuid = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            Member member = Member.builder()
                    .uuid(uuid)
                    .name(nameField.getText())
                    .church(churchField.getText())
                    .conferenceId(selected.getId())
                    .packageType((String) packageCombo.getSelectedItem())
                    .build();
            memberDAO.addMember(member);

            JTextArea resultArea = new JTextArea("REGISTRATION COMPLETE\n\nNAME: " + member.getName() + "\nUUID: " + uuid + "\nPACKAGE: " + member.getPackageType());
            resultArea.setEditable(false);
            resultArea.setFont(new Font("Monospaced", Font.BOLD, 32));
            resultArea.setForeground(StyleConstants.BURGUNDY);
            JOptionPane.showMessageDialog(this, new JScrollPane(resultArea), "Gathering Confirmation", JOptionPane.INFORMATION_MESSAGE);
            mainFrame.showPanel("USER_DASHBOARD");
        });

        backBtn.addActionListener(e -> mainFrame.showPanel("USER_DASHBOARD"));
    }

    private void addFormField(JPanel panel, String label, JComponent field, GridBagConstraints gbc, int row) {
        gbc.gridy = row;
        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        JLabel lbl = new JLabel(label);
        lbl.setFont(StyleConstants.REGULAR_FONT);
        lbl.setForeground(StyleConstants.BURGUNDY);
        panel.add(lbl, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }
}
