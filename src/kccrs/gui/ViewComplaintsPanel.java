package kccrs.gui;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import kccrs.models.Complaint;
import kccrs.services.ComplaintRegistrationService;

/**
 * View Complaints Panel
 * Display all complaints in a table with color-coded severity
 */
public class ViewComplaintsPanel extends JPanel {

    private ComplaintRegistrationService service;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public ViewComplaintsPanel(ComplaintRegistrationService service) {
        this.service = service;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        // Title
        JLabel titleLabel = new JLabel("All Complaints");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Top Panel (Search)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ThemeManager.stylePanel(topPanel);

        JLabel searchLabel = new JLabel("Search ID:");
        ThemeManager.styleLabel(searchLabel);
        searchField = new JTextField(15);
        ThemeManager.styleTextField(searchField);

        JButton searchBtn = new JButton("Search");
        ThemeManager.stylePrimaryButton(searchBtn);
        searchBtn.addActionListener(e -> handleSearch());

        JButton refreshBtn = new JButton("Refresh");
        ThemeManager.styleSuccessButton(refreshBtn);
        refreshBtn.addActionListener(e -> refreshTable());

        topPanel.add(searchLabel);
        topPanel.add(searchField);
        topPanel.add(searchBtn);
        topPanel.add(refreshBtn);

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
        table.setSelectionBackground(ThemeManager.PRIMARY_NAVY);
        table.setSelectionForeground(Color.WHITE);
        table.getTableHeader().setFont(ThemeManager.TITLE_FONT);
        table.getTableHeader().setBackground(ThemeManager.PRIMARY_NAVY);
        table.getTableHeader().setForeground(Color.WHITE);

        // Custom renderer for severity column
        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected && value != null) {
                    c.setForeground(ThemeManager.getSeverityColor(value.toString()));
                    setFont(ThemeManager.BUTTON_FONT);
                }
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_GRAY));

        // Layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        mainPanel.add(topPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        refreshTable();
    }

    public void refreshTable() {
        tableModel.setRowCount(0);
        Complaint[] complaints = service.getAllComplaints();

        for (Complaint c : complaints) {
            tableModel.addRow(new Object[] {
                    c.getComplaintId(),
                    c.getCitizenName(),
                    c.getArea(),
                    c.getType(),
                    c.getSeverity(),
                    c.getFormattedTimestamp()
            });
        }
    }

    private void handleSearch() {
        String id = searchField.getText().trim();
        Complaint complaint = service.searchById(id);

        if (complaint != null) {
            tableModel.setRowCount(0);
            tableModel.addRow(new Object[] {
                    complaint.getComplaintId(),
                    complaint.getCitizenName(),
                    complaint.getArea(),
                    complaint.getType(),
                    complaint.getSeverity(),
                    complaint.getFormattedTimestamp()
            });
        } else {
            JOptionPane.showMessageDialog(this,
                    "Complaint ID not found: " + id,
                    "Not Found",
                    JOptionPane.WARNING_MESSAGE);
        }
    }
}
