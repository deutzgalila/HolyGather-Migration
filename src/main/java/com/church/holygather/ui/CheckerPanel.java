package com.church.holygather.ui;

import com.church.holygather.model.Member;
import com.church.holygather.repository.MemberDAO;
import com.church.holygather.repository.MealDAO;
import javax.swing.*;
import java.awt.*;
import java.util.Optional;

public class CheckerPanel extends JPanel {
    private MainFrame mainFrame;
    private MemberDAO memberDAO = new MemberDAO();
    private MealDAO mealDAO = new MealDAO();
    private JTextField uuidSearchField = new JTextField(15);
    private JPanel infoPanel = new JPanel();

    public CheckerPanel(MainFrame mainFrame) {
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
        JLabel header = new JLabel("EVENT DAY: UUID VALIDATOR", JLabel.CENTER);
        header.setFont(StyleConstants.HEADER_FONT);
        header.setForeground(Color.WHITE);
        headerPanel.add(header, hgbc);
        add(headerPanel, BorderLayout.NORTH);

        JPanel mainContent = new JPanel(new BorderLayout());
        mainContent.setOpaque(false);

        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBackground(StyleConstants.ROSE_GOLD);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 4, 0, StyleConstants.GOLD_ACCENT),
            BorderFactory.createEmptyBorder(20, 40, 20, 40)
        ));
        
        GridBagConstraints sgbc = new GridBagConstraints();
        sgbc.insets = new Insets(10, 10, 10, 10);

        JLabel lbl = new JLabel("ENTER MEMBER UUID:");
        lbl.setFont(StyleConstants.SUBHEADER_FONT);
        lbl.setForeground(Color.WHITE);
        searchPanel.add(lbl, sgbc);
        
        sgbc.gridx = 1;
        sgbc.weightx = 1.0;
        sgbc.fill = GridBagConstraints.HORIZONTAL;
        uuidSearchField.setFont(new Font("Monospaced", Font.BOLD, 36));
        uuidSearchField.setHorizontalAlignment(JTextField.CENTER);
        StyleConstants.styleTextField(uuidSearchField);
        uuidSearchField.setPreferredSize(new Dimension(300, 60));
        searchPanel.add(uuidSearchField, sgbc);
        
        sgbc.gridx = 2;
        sgbc.weightx = 0;
        sgbc.fill = GridBagConstraints.NONE;
        JButton searchBtn = new JButton("VALIDATE ID");
        StyleConstants.styleButton(searchBtn);
        searchPanel.add(searchBtn, sgbc);

        sgbc.gridx = 3;
        JButton backBtn = new JButton("Back to Dashboard");
        backBtn.setFont(StyleConstants.REGULAR_FONT);
        backBtn.setBackground(Color.DARK_GRAY);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(e -> mainFrame.showPanel("USER_DASHBOARD"));
        searchPanel.add(backBtn, sgbc);

        mainContent.add(searchPanel, BorderLayout.NORTH);

        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setOpaque(false);
        infoPanel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(infoPanel, BorderLayout.NORTH);
        mainContent.add(new JScrollPane(wrapper), BorderLayout.CENTER);

        add(mainContent, BorderLayout.CENTER);

        searchBtn.addActionListener(e -> searchMember());
        uuidSearchField.addActionListener(e -> searchMember());
    }

    private void searchMember() {
        String uuid = uuidSearchField.getText().trim();
        Optional<Member> memberOpt = memberDAO.getMemberByUuid(uuid);
        
        infoPanel.removeAll();
        if (memberOpt.isPresent()) {
            Member member = memberOpt.get();
            displayMemberInfo(member);
        } else {
            JLabel err = new JLabel("AUTHENTICATION FAILED: NO MEMBER WITH UUID [" + uuid + "]");
            err.setFont(StyleConstants.HEADER_FONT);
            err.setForeground(new Color(150, 0, 0));
            err.setAlignmentX(Component.CENTER_ALIGNMENT);
            infoPanel.add(err);
        }
        infoPanel.revalidate();
        infoPanel.repaint();
    }

    private void displayMemberInfo(Member member) {
        addInfoLabel("OFFICIAL MEMBER RECORD", StyleConstants.HEADER_FONT, StyleConstants.BURGUNDY);
        addInfoLabel("FULL NAME: " + member.getName().toUpperCase(), StyleConstants.SUBHEADER_FONT, StyleConstants.TEXT_DARK);
        addInfoLabel("CHURCH: " + member.getChurch().toUpperCase(), StyleConstants.SUBHEADER_FONT, StyleConstants.TEXT_DARK);
        addInfoLabel("PACKAGE LEVEL: " + member.getPackageType(), StyleConstants.SUBHEADER_FONT, StyleConstants.ROSE_GOLD);

        if (member.getPackageType().equals("HOTEL_FOOD")) {
            addInfoLabel("MEAL CLAIM STATUS", StyleConstants.HEADER_FONT, StyleConstants.BURGUNDY);
            String[] meals = {"BREAKFAST", "LUNCH", "DINNER"};
            for (String meal : meals) {
                boolean consumed = mealDAO.isMealConsumed(member.getId(), meal, 1);
                JButton mealBtn = new JButton(meal + (consumed ? " [ALREADY CLAIMED]" : " [APPROVE MEAL]"));
                mealBtn.setFont(StyleConstants.BUTTON_FONT);
                mealBtn.setPreferredSize(new Dimension(800, 100));
                mealBtn.setEnabled(!consumed);
                mealBtn.setBackground(consumed ? Color.LIGHT_GRAY : StyleConstants.DEEP_PURPLE);
                mealBtn.setForeground(Color.WHITE);
                mealBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
                
                mealBtn.addActionListener(e -> {
                    mealDAO.consumeMeal(member.getId(), meal, 1);
                    mealBtn.setText(meal + " [CLAIMED]");
                    mealBtn.setEnabled(false);
                    mealBtn.setBackground(Color.LIGHT_GRAY);
                    JOptionPane.showMessageDialog(this, "MEAL APPROVED: " + meal + " for " + member.getName());
                });
                infoPanel.add(mealBtn);
                infoPanel.add(Box.createVerticalStrut(20));
            }
        } else {
            addInfoLabel("NO MEALS INCLUDED IN THIS REGISTRATION PACKAGE.", StyleConstants.REGULAR_FONT, Color.GRAY);
        }
    }

    private void addInfoLabel(String text, Font font, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font);
        label.setForeground(color);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        infoPanel.add(label);
        infoPanel.add(Box.createVerticalStrut(25));
    }
}
