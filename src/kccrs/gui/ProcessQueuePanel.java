package kccrs.gui;

import javax.swing.*;
import java.awt.*;
import kccrs.services.*;

/**
 * Processing Queue Panel - MODULE 3
 * FIFO complaint processing
 */
public class ProcessQueuePanel extends JPanel {

    private ProcessingQueueService service;
    private ComplaintRegistrationService regService;
    private UndoService undoService;
    private DefaultListModel<String> queueModel;
    private DefaultListModel<String> processedModel;
    private JLabel statusLabel;

    public ProcessQueuePanel(ProcessingQueueService service,
            ComplaintRegistrationService regService,
            UndoService undoService) {
        this.service = service;
        this.regService = regService;
        this.undoService = undoService;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        JLabel titleLabel = new JLabel("Processing Queue (FIFO)");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Split Pane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);

        // Pending Queue (Left)
        queueModel = new DefaultListModel<>();
        JList<String> queueList = new JList<>(queueModel);
        queueList.setFont(ThemeManager.BODY_FONT);
        JScrollPane queueScroll = new JScrollPane(queueList);
        queueScroll.setBorder(BorderFactory.createTitledBorder("Pending Queue"));

        // Processed (Right)
        processedModel = new DefaultListModel<>();
        JList<String> processedList = new JList<>(processedModel);
        processedList.setFont(ThemeManager.BODY_FONT);
        JScrollPane processedScroll = new JScrollPane(processedList);
        processedScroll.setBorder(BorderFactory.createTitledBorder("Processed"));

        splitPane.setLeftComponent(queueScroll);
        splitPane.setRightComponent(processedScroll);
        splitPane.setDividerLocation(400);

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout());
        ThemeManager.stylePanel(btnPanel);

        JButton addAllBtn = new JButton("Add All to Queue");
        ThemeManager.styleSuccessButton(addAllBtn);
        addAllBtn.addActionListener(e -> addAllToQueue());

        JButton processBtn = new JButton("Process Next");
        ThemeManager.stylePrimaryButton(processBtn);
        processBtn.addActionListener(e -> processNext());

        btnPanel.add(addAllBtn);
        btnPanel.add(processBtn);

        statusLabel = new JLabel("Queue ready");
        statusLabel.setFont(ThemeManager.BODY_FONT);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(titleLabel, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(btnPanel, BorderLayout.NORTH);
        southPanel.add(statusLabel, BorderLayout.SOUTH);
        add(southPanel, BorderLayout.SOUTH);
    }

    private void addAllToQueue() {
        service.clear();
        var complaints = regService.getAllComplaints();
        for (var c : complaints) {
            service.enqueue(c.getComplaintId());
        }
        refreshQueues();
        statusLabel.setText("Added " + complaints.length + " complaints to queue");
        statusLabel.setForeground(ThemeManager.ACCENT_GREEN);
    }

    private void processNext() {
        String id = service.dequeue();
        if (id != null) {
            processedModel.addElement(id);
            undoService.recordProcess(id);
            refreshQueues();
            statusLabel.setText("Processed: " + id);
            statusLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        } else {
            statusLabel.setText("Queue is empty");
        }
    }

    private void refreshQueues() {
        queueModel.clear();
        String[] queue = service.getAllInQueue();
        for (String id : queue) {
            queueModel.addElement(id);
        }
    }
}
