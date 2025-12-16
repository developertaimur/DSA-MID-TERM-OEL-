package kccrs.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * DateTime Helper Utility
 * Handle date and time operations
 */
public class DateTimeHelper {
    
    private static final DateTimeFormatter DISPLAY_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    
    private static final DateTimeFormatter SHORT_FORMATTER = 
        DateTimeFormatter.ofPattern("MM-dd HH:mm");
    
    /**
     * Get current timestamp
     */
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }
    
    /**
     * Format timestamp for display
     */
    public static String format(LocalDateTime dateTime) {
        return dateTime.format(DISPLAY_FORMATTER);
    }
    
    /**
     * Format timestamp (short version)
     */
    public static String formatShort(LocalDateTime dateTime) {
        return dateTime.format(SHORT_FORMATTER);
    }
    
    /**
     * Compare two timestamps
     */
    public static int compare(LocalDateTime dt1, LocalDateTime dt2) {
        return dt1.compareTo(dt2);
    }
}
