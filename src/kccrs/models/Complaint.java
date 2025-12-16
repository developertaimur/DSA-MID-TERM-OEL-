package kccrs.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Complaint Model Class
 * Represents a city complaint with all required fields
 * 
 * Time Complexity: O(1) for all getters/setters
 * Space Complexity: O(1) per object
 */
public class Complaint implements Comparable<Complaint> {
    
    // Enums for type safety and validation
    public enum Area {
        KORANGI, SADDAR, CLIFTON, GULSHAN, MALIR, NORTH_NAZIMABAD, 
        LANDHI, ORANGI, DEFENCE, KARACHI_CENTRAL
    }
    
    public enum Type {
        WATER, GARBAGE, ELECTRICITY, GAS, TRAFFIC
    }
    
    public enum Severity {
        LOW(4), MEDIUM(3), HIGH(2), CRITICAL(1);
        
        private final int priority;
        
        Severity(int priority) {
            this.priority = priority;
        }
        
        public int getPriority() {
            return priority;
        }
    }
    
    // Fields
    private String complaintId;
    private String citizenName;
    private Area area;
    private Type type;
    private Severity severity;
    private LocalDateTime timestamp;
    
    // Static counter for generating unique IDs
    private static int idCounter = 1000;
    
    /**
     * Constructor with auto-generated ID
     */
    public Complaint(String citizenName, Area area, Type type, Severity severity) {
        this.complaintId = generateId();
        this.citizenName = citizenName;
        this.area = area;
        this.type = type;
        this.severity = severity;
        this.timestamp = LocalDateTime.now();
    }
    
    /**
     * Constructor with custom ID (for loading data)
     */
    public Complaint(String complaintId, String citizenName, Area area, Type type, 
                     Severity severity, LocalDateTime timestamp) {
        this.complaintId = complaintId;
        this.citizenName = citizenName;
        this.area = area;
        this.type = type;
        this.severity = severity;
        this.timestamp = timestamp;
    }
    
    /**
     * Generate unique complaint ID
     * Format: CMP-XXXXX
     */
    private static synchronized String generateId() {
        return "CMP-" + String.format("%05d", idCounter++);
    }
    
    // Getters
    public String getComplaintId() {
        return complaintId;
    }
    
    public String getCitizenName() {
        return citizenName;
    }
    
    public Area getArea() {
        return area;
    }
    
    public Type getType() {
        return type;
    }
    
    public Severity getSeverity() {
        return severity;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public int getPriorityValue() {
        return severity.getPriority();
    }
    
    // Setters
    public void setSeverity(Severity severity) {
        this.severity = severity;
    }
    
    public void setCitizenName(String citizenName) {
        this.citizenName = citizenName;
    }
    
    /**
     * Get formatted timestamp
     */
    public String getFormattedTimestamp() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return timestamp.format(formatter);
    }
    
    /**
     * Compare complaints by severity (for sorting)
     */
    @Override
    public int compareTo(Complaint other) {
        return Integer.compare(this.getPriorityValue(), other.getPriorityValue());
    }
    
    /**
     * String representation for display
     */
    @Override
    public String toString() {
        return String.format("%-12s | %-20s | %-15s | %-12s | %-8s | %s",
                complaintId,
                citizenName.length() > 20 ? citizenName.substring(0, 17) + "..." : citizenName,
                area,
                type,
                severity,
                getFormattedTimestamp());
    }
    
    /**
     * Detailed description
     */
    public String getDetails() {
        return "Complaint ID: " + complaintId + "\n" +
               "Citizen Name: " + citizenName + "\n" +
               "Area: " + area + "\n" +
               "Type: " + type + "\n" +
               "Severity: " + severity + "\n" +
               "Timestamp: " + getFormattedTimestamp();
    }
    
    /**
     * Equals method for duplicate detection
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Complaint complaint = (Complaint) obj;
        return complaintId.equals(complaint.complaintId);
    }
    
    /**
     * Hash code for hash table
     */
    @Override
    public int hashCode() {
        return complaintId.hashCode();
    }
}
