package kccrs.gui;

import javax.swing.*;
import java.awt.*;
import kccrs.services.*;

/**
 * Undo Panel - MODULE 5
 * Undo operations with stack visualization
 */
public class UndoPanel extends JPanel {

    private UndoService undoService;
    private ComplaintRegistrationService regService;
    private DefaultListModel<String> addedModel;
    private DefaultListModel<String> processedModel;
    private JLabel statusLabel;

    public UndoPanel(UndoService undoService, ComplaintRegistrationService regService) {
        this.undoService = undoService;
        this.regService = regService;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        JLabel titleLabel = new JLabel("Undo Operations (Stack-Based)");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Split Pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);

        // Added History (Left)
        addedModel = new DefaultListModel<>();
        JList<String> addedList = new JList<>(addedModel);
        addedList.setFont(ThemeManager.BODY_FONT);
        JScrollPane addedScroll = new JScrollPane(addedList);
        addedScroll.setBorder(BorderFactory.createTitledBorder("Added Complaints History"));

        // Processed History (Right)
        processedModel = new DefaultListModel<>();
        JList<String> processedList = new JList<>(processedModel);
        processedList.setFont(ThemeManager.BODY_FONT);
        JScrollPane processedScroll = new JScrollPane(processedList);
        processedScroll.setBorder(BorderFactory.createTitledBorder("Processed History"));

        splitPane.setLeftComponent(addedScroll);
        splitPane.setRightComponent(processedScroll);
        splitPane.setDividerLocation(400);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout());
        ThemeManager.stylePanel(btnPanel);

        JButton undoAddBtn = new JButton("Undo Last Added");
        ThemeManager.styleWarningButton(undoAddBtn);
        undoAddBtn.addActionListener(e -> undoLastAdded());

        JButton undoProcessBtn = new JButton("Undo Last Processed");
        ThemeManager.styleWarningButton(undoProcessBtn);
        undoProcessBtn.addActionListener(e -> undoLastProcessed());

        JButton refreshBtn = new JButton("Refresh");
        ThemeManager.stylePrimaryButton(refreshBtn);
        refreshBtn.addActionListener(e -> refreshHistory());

        btnPanel.add(undoAddBtn);
        btnPanel.add(undoProcessBtn);
        btnPanel.add(refreshBtn);

        statusLabel = new JLabel("Undo service ready");
        statusLabel.setFont(ThemeManager.BODY_FONT);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(titleLabel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(btnPanel, BorderLayout.NORTH);
        southPanel.add(statusLabel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);

        refreshHistory();
    }

    private void undoLastAdded() {
        String id = undoService.undoLastAdded();
        if (id != null) {
            regService.deleteComplaint(id);
            statusLabel.setText("Undone: Removed complaint " + id);
            statusLabel.setForeground(ThemeManager.WARNING_RED);
            refreshHistory();
        } else {
            statusLabel.setText("No additions to undo");
            statusLabel.setForeground(ThemeManager.TEXT_DARK);
        }
    }

    private void undoLastProcessed() {
        String id = undoService.undoLastProcessed();
        if (id != null) {
            statusLabel.setText("Undone: Rolled back processing of " + id);
            statusLabel.setForeground(ThemeManager.WARNING_ORANGE);
            refreshHistory();
        } else {
            statusLabel.setText("No processed complaints to undo");
            statusLabel.setForeground(ThemeManager.TEXT_DARK);
        }
    }

    private void refreshHistory() {
        addedModel.clear();
        processedModel.clear();

        int addedCount = undoService.getAddedCount();
        int processedCount = undoService.getProcessedCount();

        addedModel.addElement("Added History (" + addedCount + " items)");
        processedModel.addElement("Processed History (" + processedCount + " items)");

        statusLabel.setText("History refreshed");
        statusLabel.setForeground(ThemeManager.PRIMARY_NAVY);
    }
}
