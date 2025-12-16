package kccrs.gui;

import javax.swing.*;
import java.awt.*;
import kccrs.models.Complaint;
import kccrs.services.ComplaintRegistrationService;
import kccrs.services.UndoService;
import kccrs.utils.InputValidator;

/**
 * Add Complaint Panel - MODULE 1
 * Form for registering new complaints
 */
public class AddComplaintPanel extends JPanel {

    private ComplaintRegistrationService service;
    private UndoService undoService;

    private JTextField nameField;
    private JComboBox<String> areaCombo;
    private JComboBox<String> typeCombo;
    private JComboBox<String> severityCombo;
    private JButton addButton;
    private JLabel statusLabel;

    public AddComplaintPanel(ComplaintRegistrationService service, UndoService undoService) {
        this.service = service;
        this.undoService = undoService;
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        ThemeManager.stylePanel(this);
        setBorder(ThemeManager.PANEL_BORDER);

        // Title
        JLabel titleLabel = new JLabel("Register New Complaint");
        titleLabel.setFont(ThemeManager.HEADER_FONT);
        titleLabel.setForeground(ThemeManager.PRIMARY_NAVY);
        titleLabel.setBorder(ThemeManager.TITLE_BORDER);

        // Form Panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        ThemeManager.stylePanel(formPanel);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Citizen Name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel nameLabel = new JLabel("Citizen Name:");
        ThemeManager.styleTitleLabel(nameLabel);
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        nameField = new JTextField(25);
        ThemeManager.styleTextField(nameField);
        formPanel.add(nameField, gbc);

        // Area
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel areaLabel = new JLabel("Area:");
        ThemeManager.styleTitleLabel(areaLabel);
        formPanel.add(areaLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        String[] areas = { "KORANGI", "SADDAR", "CLIFTON", "GULSHAN", "MALIR",
                "NORTH_NAZIMABAD", "LANDHI", "ORANGI", "DEFENCE", "KARACHI_CENTRAL" };
        areaCombo = new JComboBox<>(areas);
        ThemeManager.styleComboBox(areaCombo);
        formPanel.add(areaCombo, gbc);

        // Type
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel typeLabel = new JLabel("Type:");
        ThemeManager.styleTitleLabel(typeLabel);
        formPanel.add(typeLabel, gbc);

        gbc.gridx = 1;
        String[] types = { "WATER", "GARBAGE", "ELECTRICITY", "GAS", "TRAFFIC" };
        typeCombo = new JComboBox<>(types);
        ThemeManager.styleComboBox(typeCombo);
        formPanel.add(typeCombo, gbc);

        // Severity
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel severityLabel = new JLabel("Severity:");
        ThemeManager.styleTitleLabel(severityLabel);
        formPanel.add(severityLabel, gbc);

        gbc.gridx = 1;
        String[] severities = { "LOW", "MEDIUM", "HIGH", "CRITICAL" };
        severityCombo = new JComboBox<>(severities);
        ThemeManager.styleComboBox(severityCombo);
        formPanel.add(severityCombo, gbc);

        // Add Button
        gbc.gridx = 1;
        gbc.gridy = 4;
        addButton = new JButton("Add Complaint");
        ThemeManager.styleSuccessButton(addButton);
        addButton.addActionListener(e -> handleAddComplaint());
        formPanel.add(addButton, gbc);

        // Status Label
        statusLabel = new JLabel(" ");
        statusLabel.setFont(ThemeManager.BODY_FONT);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Layout
        add(titleLabel, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void handleAddComplaint() {
        String name = nameField.getText().trim();

        // Validate
        if (!InputValidator.isValidName(name)) {
            showError("Please enter a valid name (at least 2 characters)");
            return;
        }

        // Create complaint
        Complaint.Area area = Complaint.Area.valueOf((String) areaCombo.getSelectedItem());
        Complaint.Type type = Complaint.Type.valueOf((String) typeCombo.getSelectedItem());
        Complaint.Severity severity = Complaint.Severity.valueOf((String) severityCombo.getSelectedItem());

        Complaint complaint = new Complaint(name, area, type, severity);

        // Add to service
        boolean added = service.addComplaint(complaint);

        if (added) {
            undoService.recordAdd(complaint.getComplaintId());
            showSuccess("Complaint added successfully! ID: " + complaint.getComplaintId());
            clearForm();
        } else {
            showError("Failed to add complaint (duplicate detected)");
        }
    }

    private void clearForm() {
        nameField.setText("");
        areaCombo.setSelectedIndex(0);
        typeCombo.setSelectedIndex(0);
        severityCombo.setSelectedIndex(0);
    }

    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(ThemeManager.ACCENT_GREEN);
    }

    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(ThemeManager.WARNING_RED);
    }
}
