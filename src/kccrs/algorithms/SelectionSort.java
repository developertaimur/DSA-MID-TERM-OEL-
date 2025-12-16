package kccrs.algorithms;

import kccrs.models.Complaint;

/**
 * Selection Sort Algorithm
 * Finds minimum element and places it at the beginning
 * 
 * Time Complexity:
 * - Best Case: O(n²)
 * - Average Case: O(n²)
 * - Worst Case: O(n²)
 * 
 * Space Complexity: O(1) - sorts in place
 * 
 * Use Case: Small datasets, minimal memory usage
 * Stable: No (but can be made stable with modifications)
 */
public class SelectionSort {
    
    /**
     * Sort complaints by area
     */
    public static void sortByArea(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            // Find minimum in remaining unsorted array
            for (int j = i + 1; j < n; j++) {
                if (complaints[j].getArea().compareTo(complaints[minIndex].getArea()) < 0) {
                    minIndex = j;
                }
            }
            
            // Swap minimum with current position
            if (minIndex != i) {
                swap(complaints, i, minIndex);
            }
        }
    }
    
    /**
     * Sort complaints by severity
     */
    public static void sortBySeverity(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < n; j++) {
                if (complaints[j].getPriorityValue() < complaints[minIndex].getPriorityValue()) {
                    minIndex = j;
                }
            }
            
            if (minIndex != i) {
                swap(complaints, i, minIndex);
            }
        }
    }
    
    /**
     * Sort complaints by timestamp
     */
    public static void sortByTime(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            
            for (int j = i + 1; j < n; j++) {
                if (complaints[j].getTimestamp().isBefore(complaints[minIndex].getTimestamp())) {
                    minIndex = j;
                }
            }
            
            if (minIndex != i) {
                swap(complaints, i, minIndex);
            }
        }
    }
    
    private static void swap(Complaint[] arr, int i, int j) {
        Complaint temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
