package kccrs.algorithms;

import kccrs.models.Complaint;

/**
 * Insertion Sort Algorithm
 * Builds sorted array one element at a time
 * 
 * Time Complexity:
 * - Best Case: O(n) when array is already sorted
 * - Average Case: O(n²)
 * - Worst Case: O(n²)
 * 
 * Space Complexity: O(1) - sorts in place
 * 
 * Use Case: Small datasets, nearly sorted data, online sorting
 * Stable: Yes
 * 
 * Note: Efficient for timestamp sorting as complaints arrive in near-chronological order
 */
public class InsertionSort {
    
    /**
     * Sort complaints by area
     */
    public static void sortByArea(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 1; i < n; i++) {
            Complaint key = complaints[i];
            int j = i - 1;
            
            // Move elements greater than key one position ahead
            while (j >= 0 && complaints[j].getArea().compareTo(key.getArea()) > 0) {
                complaints[j + 1] = complaints[j];
                j--;
            }
            
            complaints[j + 1] = key;
        }
    }
    
    /**
     * Sort complaints by severity
     */
    public static void sortBySeverity(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 1; i < n; i++) {
            Complaint key = complaints[i];
            int j = i - 1;
            
            while (j >= 0 && complaints[j].getPriorityValue() > key.getPriorityValue()) {
                complaints[j + 1] = complaints[j];
                j--;
            }
            
            complaints[j + 1] = key;
        }
    }
    
    /**
     * Sort complaints by timestamp
     * OPTIMAL for this use case - complaints arrive in near-chronological order
     */
    public static void sortByTime(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 1; i < n; i++) {
            Complaint key = complaints[i];
            int j = i - 1;
            
            while (j >= 0 && complaints[j].getTimestamp().isAfter(key.getTimestamp())) {
                complaints[j + 1] = complaints[j];
                j--;
            }
            
            complaints[j + 1] = key;
        }
    }
}
