package kccrs.gui;

import javax.swing.*;
import java.awt.*;
import kccrs.services.*;
import kccrs.models.Complaint;

/**
 * Priority Queue Panel - MODULE 2
 * Display and process complaints by priority
 */
public class PriorityQueuePanel extends JPanel {

    private PrioritizationService service;
    private ComplaintRegistrationService regService;
    private DefaultListModel<String> listModel;
    private JList<String> list;
    private JLabel statusLabel;

    public PriorityQueuePanel(PrioritizationService service, ComplaintRegistrationService regService) {
        this.service = service;
        this.regService = regService;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        JLabel titleLabel = new JLabel("Priority Queue (Urgent First)");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Button Panel
        JPanel btnPanel = new JPanel(new FlowLayout());
        ThemeManager.stylePanel(btnPanel);

        JButton addBtn = new JButton("Add All to Priority Queue");
        ThemeManager.styleSuccessButton(addBtn);
        addBtn.addActionListener(e -> addAllToPriorityQueue());

        JButton processBtn = new JButton("Process Urgent");
        ThemeManager.styleWarningButton(processBtn);
        processBtn.addActionListener(e -> processUrgent());

        JButton refreshBtn = new JButton("Refresh");
        ThemeManager.stylePrimaryButton(refreshBtn);
        refreshBtn.addActionListener(e -> refreshList());

        btnPanel.add(addBtn);
        btnPanel.add(processBtn);
        btnPanel.add(refreshBtn);

        // List
        listModel = new DefaultListModel<>();
        list = new JList<>(listModel);
        list.setFont(ThemeManager.BODY_FONT);
        list.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        JScrollPane scrollPane = new JScrollPane(list);

        statusLabel = new JLabel("Priority Queue ready");
        statusLabel.setFont(ThemeManager.BODY_FONT);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(titleLabel, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(btnPanel, BorderLayout.NORTH);
        southPanel.add(statusLabel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Complaints by Priority"));

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(southPanel, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
    }

    private void addAllToPriorityQueue() {
        Complaint[] complaints = regService.getAllComplaints();
        service.clear();
        for (Complaint c : complaints) {
            service.addToPriorityQueue(c);
        }
        refreshList();
        statusLabel.setText("Added " + complaints.length + " complaints to priority queue");
        statusLabel.setForeground(ThemeManager.ACCENT_GREEN);
    }

    private void processUrgent() {
        Complaint urgent = service.processUrgent();
        if (urgent != null) {
            statusLabel.setText("Processed: " + urgent.getComplaintId() + " (" + urgent.getSeverity() + ")");
            statusLabel.setForeground(ThemeManager.WARNING_RED);
            refreshList();
        } else {
            statusLabel.setText("No complaints in priority queue");
            statusLabel.setForeground(ThemeManager.TEXT_DARK);
        }
    }

    public void refreshList() {
        listModel.clear();
        Complaint[] complaints = service.getAllPriorityComplaints();
        for (Complaint c : complaints) {
            listModel.addElement(String.format("%-12s | %-8s | %s",
                    c.getComplaintId(), c.getSeverity(), c.getCitizenName()));
        }
    }
}
