package kccrs.utils;

import kccrs.models.Complaint;

/**
 * Input Validator Utility
 * Validates user input and prevents errors
 */
public class InputValidator {

    /**
     * Validate citizen name
     */
    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty() && name.length() >= 2;
    }

    /**
     * Validate complaint ID format (CMP-XXXXX)
     */
    public static boolean isValidComplaintId(String id) {
        if (id == null)
            return false;
        return id.matches("CMP-\\d{5}");
    }

    /**
     * Parse Area from string
     */
    public static Complaint.Area parseArea(String areaStr) {
        try {
            return Complaint.Area.valueOf(areaStr.toUpperCase().replace(" ", "_"));
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Parse Type from string
     */
    public static Complaint.Type parseType(String typeStr) {
        try {
            return Complaint.Type.valueOf(typeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Parse Severity from string
     */
    public static Complaint.Severity parseSeverity(String severityStr) {
        try {
            return Complaint.Severity.valueOf(severityStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    /**
     * Get user-friendly area name
     */
    public static String getAreaDisplayName(Complaint.Area area) {
        return area.toString().replace("_", " ");
    }
}
