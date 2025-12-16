package kccrs.gui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import kccrs.models.Complaint;
import kccrs.services.*;

/**
 * Reports Panel - MODULE 4
 * Generate sorted reports with different algorithms
 */
public class ReportsPanel extends JPanel {

    private ComplaintRegistrationService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JComboBox<String> sortByCombo;
    private JComboBox<String> algorithmCombo;
    private JLabel perfLabel;

    public ReportsPanel(ComplaintRegistrationService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        JLabel titleLabel = new JLabel("Daily Reports & Sorting");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ThemeManager.stylePanel(controlPanel);

        JLabel sortLabel = new JLabel("Sort By:");
        ThemeManager.styleLabel(sortLabel);
        String[] sortOptions = { "Area", "Severity", "Time" };
        sortByCombo = new JComboBox<>(sortOptions);
        ThemeManager.styleComboBox(sortByCombo);

        JLabel algoLabel = new JLabel("Algorithm:");
        ThemeManager.styleLabel(algoLabel);
        String[] algorithms = { "Bubble", "Selection", "Insertion", "Merge", "Quick" };
        algorithmCombo = new JComboBox<>(algorithms);
        ThemeManager.styleComboBox(algorithmCombo);

        JButton generateBtn = new JButton("Generate Report");
        ThemeManager.styleSuccessButton(generateBtn);
        generateBtn.addActionListener(e -> generateReport());

        controlPanel.add(sortLabel);
        controlPanel.add(sortByCombo);
        controlPanel.add(algoLabel);
        controlPanel.add(algorithmCombo);
        controlPanel.add(generateBtn);

        // Table
        String[] columnNames = { "ID", "Citizen", "Area", "Type", "Severity", "Timestamp" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(ThemeManager.TABLE_FONT);
        table.setRowHeight(25);
        table.getTableHeader().setFont(ThemeManager.TITLE_FONT);
        table.getTableHeader().setBackground(ThemeManager.PRIMARY_NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(table);

        perfLabel = new JLabel("Select sorting options and click Generate Report");
        perfLabel.setFont(ThemeManager.BODY_FONT);
        perfLabel.setHorizontalAlignment(SwingConstants.CENTER);

        add(titleLabel, BorderLayout.NORTH);
        add(controlPanel, BorderLayout.CENTER);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(controlPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(perfLabel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void generateReport() {
        Complaint[] complaints = service.getAllComplaints();
        if (complaints.length == 0) {
            perfLabel.setText("No complaints to report");
            return;
        }

        Complaint[] sorted = complaints.clone();
        String sortBy = (String) sortByCombo.getSelectedItem();
        String algorithm = (String) algorithmCombo.getSelectedItem();

        long start = System.nanoTime();

        // Apply sorting
        switch (sortBy) {
            case "Area":
                applySortByArea(sorted, algorithm);
                break;
            case "Severity":
                applySortBySeverity(sorted, algorithm);
                break;
            case "Time":
                applySortByTime(sorted, algorithm);
                break;
        }

        long end = System.nanoTime();
        double duration = (end - start) / 1_000_000.0;

        // Display in table
        tableModel.setRowCount(0);
        for (Complaint c : sorted) {
            tableModel.addRow(new Object[] {
                    c.getComplaintId(), c.getCitizenName(), c.getArea(),
                    c.getType(), c.getSeverity(), c.getFormattedTimestamp()
            });
        }

        perfLabel.setText(String.format("Sorted %d complaints by %s using %s Sort in %.2f ms",
                sorted.length, sortBy, algorithm, duration));
        perfLabel.setForeground(ThemeManager.ACCENT_GREEN);
    }

    private void applySortByArea(Complaint[] arr, String algo) {
        switch (algo) {
            case "Bubble":
                kccrs.algorithms.BubbleSort.sortByArea(arr);
                break;
            case "Selection":
                kccrs.algorithms.SelectionSort.sortByArea(arr);
                break;
            case "Insertion":
                kccrs.algorithms.InsertionSort.sortByArea(arr);
                break;
            case "Merge":
                kccrs.algorithms.MergeSort.sortByArea(arr);
                break;
            case "Quick":
                kccrs.algorithms.QuickSort.sortByArea(arr);
                break;
        }
    }

    private void applySortBySeverity(Complaint[] arr, String algo) {
        switch (algo) {
            case "Bubble":
                kccrs.algorithms.BubbleSort.sortBySeverity(arr);
                break;
            case "Selection":
                kccrs.algorithms.SelectionSort.sortBySeverity(arr);
                break;
            case "Insertion":
                kccrs.algorithms.InsertionSort.sortBySeverity(arr);
                break;
            case "Merge":
                kccrs.algorithms.MergeSort.sortBySeverity(arr);
                break;
            case "Quick":
                kccrs.algorithms.QuickSort.sortBySeverity(arr);
                break;
        }
    }

    private void applySortByTime(Complaint[] arr, String algo) {
        switch (algo) {
            case "Bubble":
                kccrs.algorithms.BubbleSort.sortByTime(arr);
                break;
            case "Selection":
                kccrs.algorithms.SelectionSort.sortByTime(arr);
                break;
            case "Insertion":
                kccrs.algorithms.InsertionSort.sortByTime(arr);
                break;
            case "Merge":
                kccrs.algorithms.MergeSort.sortByTime(arr);
                break;
            case "Quick":
                kccrs.algorithms.QuickSort.sortByTime(arr);
                break;
        }
    }
}
