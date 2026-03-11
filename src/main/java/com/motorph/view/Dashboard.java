package com.motorph.view;

import java.awt.*;
import javax.swing.*;

import com.motorph.controller.EmployeeController;
import com.motorph.model.Employee;
import com.motorph.util.AppConstants;
import com.motorph.util.AppUtils;

public class Dashboard extends JPanel {

    private final MainFrame mainFrame;
    private final EmployeeController employeeController;

    public Dashboard(MainFrame mainFrame, EmployeeController employeeController) {
        this.mainFrame = mainFrame;
        this.employeeController = employeeController;
        initializeComponents();
    }

    private void initializeComponents() {
        setLayout(new BorderLayout());
        setBackground(AppConstants.BACKGROUND_COLOR);

        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(AppConstants.BACKGROUND_COLOR);
        container.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel headerPanel = createHeaderPanel();
        container.add(headerPanel, BorderLayout.NORTH);

        JPanel contentPanel = createMainContentPanel();
        container.add(contentPanel, BorderLayout.CENTER);

        add(container, BorderLayout.CENTER);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppConstants.BACKGROUND_COLOR);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        JLabel titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(AppConstants.TEXT_COLOR);

        header.add(titleLabel, BorderLayout.WEST);

        return header;
    }

    private JPanel createMainContentPanel() {
        JPanel mainContent = new JPanel();
        mainContent.setLayout(new BoxLayout(mainContent, BoxLayout.Y_AXIS));
        mainContent.setBackground(AppConstants.BACKGROUND_COLOR);

        JPanel statsPanel = createStatisticsPanel();
        statsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel quickLinksPanel = createQuickLinksPanel();
        quickLinksPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel notificationsPanel = createNotificationsPanel();
        notificationsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainContent.add(statsPanel);
        mainContent.add(Box.createVerticalStrut(25));
        mainContent.add(quickLinksPanel);
        mainContent.add(Box.createVerticalStrut(25));
        mainContent.add(notificationsPanel);

        return mainContent;
    }

    private JPanel createStatisticsPanel() {
        JPanel statsContainer = new JPanel(new GridLayout(1, 2, 20, 0));
        statsContainer.setBackground(AppConstants.BACKGROUND_COLOR);
        statsContainer.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));

        // Sample employee-only values
        String latestNetPay = "₱12,700";
        String nextPayday = "March 30, 2026";

        statsContainer.add(createStatCard("Latest Net Pay", latestNetPay));
        statsContainer.add(createStatCard("Next Payday", nextPayday));

        return statsContainer;
    }

    private JPanel createQuickLinksPanel() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(AppConstants.BACKGROUND_COLOR);
        container.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));

        JLabel headerLabel = new JLabel("Quick Links");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(AppConstants.TEXT_COLOR);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));

        JPanel linksPanel = new JPanel(new GridLayout(1, 4, 16, 0));
        linksPanel.setBackground(AppConstants.BACKGROUND_COLOR);

        linksPanel.add(createQuickLinkCard(
                "My Payslips",
                "View and download your salary records",
                () -> mainFrame.showPanel("Payroll")
        ));

        linksPanel.add(createQuickLinkCard(
                "Attendance",
                "Present: 10\nLate: 1\nAbsent: 0",
                () -> mainFrame.showPanel("Attendance")
        ));

        linksPanel.add(createQuickLinkCard(
                "Leave Balance",
                "Vacation Leave: 5\nSick Leave: 3",
                () -> mainFrame.showPanel("Leave")
        ));

        linksPanel.add(createQuickLinkCard(
                "Leave Request",
                "Submit and monitor your leave application",
                () -> mainFrame.showPanel("LeaveRequest")
        ));

        container.add(headerLabel, BorderLayout.NORTH);
        container.add(linksPanel, BorderLayout.CENTER);

        return container;
    }

    private JPanel createNotificationsPanel() {
        JPanel container = new JPanel(new BorderLayout());
        container.setBackground(AppConstants.BACKGROUND_COLOR);
        container.setMaximumSize(new Dimension(Integer.MAX_VALUE, 180));

        JLabel headerLabel = new JLabel("Notifications");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        headerLabel.setForeground(AppConstants.TEXT_COLOR);
        headerLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        JTextArea notificationsArea = new JTextArea(
                "• Your payslip for March 1–15 is now available.\n\n" +
                "• Next payroll release on March 30, 2026."
        );
        notificationsArea.setEditable(false);
        notificationsArea.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        notificationsArea.setForeground(AppConstants.TEXT_COLOR);
        notificationsArea.setBackground(Color.WHITE);
        notificationsArea.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppConstants.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));

        container.add(headerLabel, BorderLayout.NORTH);
        container.add(notificationsArea, BorderLayout.CENTER);

        return container;
    }

    private JPanel createQuickLinkCard(String title, String content, Runnable action) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppConstants.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        ));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titleLabel.setForeground(AppConstants.TEXT_COLOR);

        JTextArea contentArea = new JTextArea(content);
        contentArea.setEditable(false);
        contentArea.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        contentArea.setForeground(AppConstants.TEXT_SECONDARY);
        contentArea.setBackground(Color.WHITE);
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setBorder(null);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(contentArea, BorderLayout.CENTER);

        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (action != null) action.run();
            }
        });

        return card;
    }

    private JPanel createStatCard(String label, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppConstants.BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(24, 20, 24, 20)
        ));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        valueLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        JLabel labelLabel = new JLabel(label);
        labelLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        labelLabel.setForeground(AppConstants.TEXT_SECONDARY);

        card.add(valueLabel, BorderLayout.NORTH);
        card.add(Box.createVerticalStrut(8), BorderLayout.CENTER);
        card.add(labelLabel, BorderLayout.SOUTH);

        return card;
    }
}