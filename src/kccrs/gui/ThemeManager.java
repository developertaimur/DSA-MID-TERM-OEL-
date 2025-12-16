package kccrs.gui;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

/**
 * Theme Manager - Centralized Styling
 * Classic Professional Color Scheme
 */
public class ThemeManager {

    // Color Palette
    public static final Color PRIMARY_NAVY = new Color(44, 62, 80); // #2C3E50
    public static final Color SECONDARY_WHITE = Color.WHITE;
    public static final Color ACCENT_GREEN = new Color(39, 174, 96); // #27AE60
    public static final Color WARNING_RED = new Color(231, 76, 60); // #E74C3C
    public static final Color WARNING_ORANGE = new Color(230, 126, 34); // #E67E22
    public static final Color WARNING_YELLOW = new Color(241, 196, 15); // #F1C40F
    public static final Color BACKGROUND_LIGHT = new Color(236, 240, 241); // #ECF0F1
    public static final Color TEXT_DARK = new Color(52, 73, 94); // #34495E
    public static final Color BORDER_GRAY = new Color(189, 195, 199); // #BDC3C7
    public static final Color HOVER_BLUE = new Color(52, 152, 219); // #3498DB

    // Fonts
    public static final Font HEADER_FONT = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font TABLE_FONT = new Font("Consolas", Font.PLAIN, 12);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 12);

    // Borders
    public static final Border PANEL_BORDER = BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER_GRAY, 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10));

    public static final Border TITLE_BORDER = BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_NAVY),
            BorderFactory.createEmptyBorder(5, 0, 10, 0));

    /**
     * Style a button with primary color
     */
    public static void stylePrimaryButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(PRIMARY_NAVY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(HOVER_BLUE);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_NAVY);
            }
        });
    }

    /**
     * Style a button with success color
     */
    public static void styleSuccessButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(ACCENT_GREEN);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(46, 204, 113));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_GREEN);
            }
        });
    }

    /**
     * Style a button with warning color
     */
    public static void styleWarningButton(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(WARNING_RED);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(192, 57, 43));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(WARNING_RED);
            }
        });
    }

    /**
     * Style a label
     */
    public static void styleLabel(JLabel label) {
        label.setFont(BODY_FONT);
        label.setForeground(TEXT_DARK);
    }

    /**
     * Style a title label
     */
    public static void styleTitleLabel(JLabel label) {
        label.setFont(TITLE_FONT);
        label.setForeground(PRIMARY_NAVY);
    }

    /**
     * Style a panel
     */
    public static void stylePanel(JPanel panel) {
        panel.setBackground(SECONDARY_WHITE);
    }

    /**
     * Style input fields
     */
    public static void styleTextField(JTextField textField) {
        textField.setFont(BODY_FONT);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_GRAY, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
    }

    /**
     * Style combo box
     */
    public static void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setFont(BODY_FONT);
        comboBox.setBackground(Color.WHITE);
    }

    /**
     * Get severity color
     */
    public static Color getSeverityColor(String severity) {
        switch (severity.toUpperCase()) {
            case "CRITICAL":
                return WARNING_RED;
            case "HIGH":
                return WARNING_ORANGE;
            case "MEDIUM":
                return WARNING_YELLOW;
            case "LOW":
                return ACCENT_GREEN;
            default:
                return TEXT_DARK;
        }
    }
}
