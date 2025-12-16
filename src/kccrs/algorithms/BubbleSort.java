package kccrs.algorithms;

import kccrs.models.Complaint;

/**
 * Bubble Sort Algorithm
 * Simple comparison-based sorting algorithm
 * 
 * Time Complexity:
 * - Best Case: O(n) when array is already sorted
 * - Average Case: O(n²)
 * - Worst Case: O(n²)
 * 
 * Space Complexity: O(1) - sorts in place
 * 
 * Use Case: Small datasets, nearly sorted data, educational purposes
 * Stable: Yes
 */
public class BubbleSort {
    
    /**
     * Sort complaints by area
     */
    public static void sortByArea(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (complaints[j].getArea().compareTo(complaints[j + 1].getArea()) > 0) {
                    swap(complaints, j, j + 1);
                    swapped = true;
                }
            }
            
            // If no swaps occurred, array is sorted
            if (!swapped) break;
        }
    }
    
    /**
     * Sort complaints by severity (priority value)
     */
    public static void sortBySeverity(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (complaints[j].getPriorityValue() > complaints[j + 1].getPriorityValue()) {
                    swap(complaints, j, j + 1);
                    swapped = true;
                }
            }
            
            if (!swapped) break;
        }
    }
    
    /**
     * Sort complaints by timestamp
     */
    public static void sortByTime(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1) return;
        
        int n = complaints.length;
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - i - 1; j++) {
                if (complaints[j].getTimestamp().isAfter(complaints[j + 1].getTimestamp())) {
                    swap(complaints, j, j + 1);
                    swapped = true;
                }
            }
            
            if (!swapped) break;
        }
    }
    
    /**
     * Helper method to swap two elements
     */
    private static void swap(Complaint[] arr, int i, int j) {
        Complaint temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
