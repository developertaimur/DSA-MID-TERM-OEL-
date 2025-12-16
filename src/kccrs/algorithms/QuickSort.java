package kccrs.algorithms;

import kccrs.models.Complaint;

/**
 * Quick Sort Algorithm
 * Divide and conquer with pivot partitioning
 * 
 * Time Complexity:
 * - Best Case: O(n log n)
 * - Average Case: O(n log n)
 * - Worst Case: O(n²) when pivot is always smallest/largest
 * 
 * Space Complexity: O(log n) - recursion stack
 * 
 * Use Case: Large datasets, in-place sorting, average case efficiency
 * Stable: No
 * 
 * Note: Ideal for sorting by area (efficient in-place sorting)
 */
public class QuickSort {

    /**
     * Sort complaints by area
     * OPTIMAL for this use case - efficient in-place sorting
     */
    public static void sortByArea(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        quickSortByArea(complaints, 0, complaints.length - 1);
    }

    private static void quickSortByArea(Complaint[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByArea(arr, low, high);
            quickSortByArea(arr, low, pivotIndex - 1);
            quickSortByArea(arr, pivotIndex + 1, high);
        }
    }

    private static int partitionByArea(Complaint[] arr, int low, int high) {
        Complaint pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getArea().compareTo(pivot.getArea()) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    /**
     * Sort complaints by severity
     */
    public static void sortBySeverity(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        quickSortBySeverity(complaints, 0, complaints.length - 1);
    }

    private static void quickSortBySeverity(Complaint[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionBySeverity(arr, low, high);
            quickSortBySeverity(arr, low, pivotIndex - 1);
            quickSortBySeverity(arr, pivotIndex + 1, high);
        }
    }

    private static int partitionBySeverity(Complaint[] arr, int low, int high) {
        Complaint pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getPriorityValue() <= pivot.getPriorityValue()) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    /**
     * Sort complaints by timestamp
     */
    public static void sortByTime(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        quickSortByTime(complaints, 0, complaints.length - 1);
    }

    private static void quickSortByTime(Complaint[] arr, int low, int high) {
        if (low < high) {
            int pivotIndex = partitionByTime(arr, low, high);
            quickSortByTime(arr, low, pivotIndex - 1);
            quickSortByTime(arr, pivotIndex + 1, high);
        }
    }

    private static int partitionByTime(Complaint[] arr, int low, int high) {
        Complaint pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getTimestamp().isBefore(pivot.getTimestamp()) ||
                    arr[j].getTimestamp().equals(pivot.getTimestamp())) {
                i++;
                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(Complaint[] arr, int i, int j) {
        Complaint temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
