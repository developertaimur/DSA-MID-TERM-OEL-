package kccrs.gui;

import javax.swing.*;
import java.awt.*;
import kccrs.services.*;

/**
 * Main GUI Window
 * Tabbed interface for all 5 modules
 */
public class MainGUI extends JFrame {

    private ComplaintRegistrationService regService;
    private PrioritizationService priorityService;
    private ProcessingQueueService queueService;
    private UndoService undoService;

    public MainGUI() {
        initServices();
        initComponents();
    }

    private void initServices() {
        regService = new ComplaintRegistrationService();
        priorityService = new PrioritizationService();
        queueService = new ProcessingQueueService();
        undoService = new UndoService();
    }

    private void initComponents() {
        setTitle("Karachi City Complaint & Response System (KCCRS)");
        setSize(1100, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(ThemeManager.TITLE_FONT);
        tabbedPane.setBackground(ThemeManager.SECONDARY_WHITE);

        // Add panels
        AddComplaintPanel addPanel = new AddComplaintPanel(regService, undoService);
        ViewComplaintsPanel viewPanel = new ViewComplaintsPanel(regService);
        PriorityQueuePanel priorityPanel = new PriorityQueuePanel(priorityService, regService);
        ProcessQueuePanel processPanel = new ProcessQueuePanel(queueService, regService, undoService);
        ReportsPanel reportsPanel = new ReportsPanel(regService);
        UndoPanel undoPanel = new UndoPanel(undoService, regService);

        tabbedPane.addTab("📝 Add Complaint", addPanel);
        tabbedPane.addTab("📋 View Complaints", viewPanel);
        tabbedPane.addTab("⚡ Priority Queue", priorityPanel);
        tabbedPane.addTab("📥 Process Queue", processPanel);
        tabbedPane.addTab("📊 Reports", reportsPanel);
        tabbedPane.addTab("↩️ Undo", undoPanel);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(ThemeManager.PRIMARY_NAVY);

        JMenu fileMenu = new JMenu("File");
        fileMenu.setForeground(Color.WHITE);
        fileMenu.setFont(ThemeManager.BODY_FONT);

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        helpMenu.setForeground(Color.WHITE);
        helpMenu.setFont(ThemeManager.BODY_FONT);

        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
        add(tabbedPane);
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(this,
                "Karachi City Complaint & Response System\n" +
                        "Version 1.0\n\n" +
                        "A comprehensive DSA project implementing:\n" +
                        "- Hash Tables\n" +
                        "- Linked Lists\n" +
                        "- Queues & Stacks\n" +
                        "- Priority Queues (Min Heap)\n" +
                        "- Multiple Sorting Algorithms\n\n" +
                        "Developed for DSA in Java Course",
                "About KCCRS",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            MainGUI gui = new MainGUI();
            gui.setVisible(true);
        });
    }
}
