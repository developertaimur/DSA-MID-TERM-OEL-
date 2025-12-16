package kccrs.algorithms;

import kccrs.models.Complaint;

/**
 * Merge Sort Algorithm
 * Divide and conquer sorting algorithm
 * 
 * Time Complexity:
 * - Best Case: O(n log n)
 * - Average Case: O(n log n)
 * - Worst Case: O(n log n)
 * 
 * Space Complexity: O(n) - requires auxiliary array
 * 
 * Use Case: Large datasets, guaranteed O(n log n), stable sorting needed
 * Stable: Yes
 * 
 * Note: Ideal for sorting by severity (guaranteed consistent performance)
 */
public class MergeSort {

    /**
     * Sort complaints by area
     */
    public static void sortByArea(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        mergeSortByArea(complaints, 0, complaints.length - 1);
    }

    private static void mergeSortByArea(Complaint[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSortByArea(arr, left, mid);
            mergeSortByArea(arr, mid + 1, right);
            mergeByArea(arr, left, mid, right);
        }
    }

    private static void mergeByArea(Complaint[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Complaint[] leftArr = new Complaint[n1];
        Complaint[] rightArr = new Complaint[n2];

        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i].getArea().compareTo(rightArr[j].getArea()) <= 0) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < n1)
            arr[k++] = leftArr[i++];
        while (j < n2)
            arr[k++] = rightArr[j++];
    }

    /**
     * Sort complaints by severity
     * OPTIMAL for this use case - guaranteed O(n log n) performance
     */
    public static void sortBySeverity(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        mergeSortBySeverity(complaints, 0, complaints.length - 1);
    }

    private static void mergeSortBySeverity(Complaint[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSortBySeverity(arr, left, mid);
            mergeSortBySeverity(arr, mid + 1, right);
            mergeBySeverity(arr, left, mid, right);
        }
    }

    private static void mergeBySeverity(Complaint[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Complaint[] leftArr = new Complaint[n1];
        Complaint[] rightArr = new Complaint[n2];

        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i].getPriorityValue() <= rightArr[j].getPriorityValue()) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < n1)
            arr[k++] = leftArr[i++];
        while (j < n2)
            arr[k++] = rightArr[j++];
    }

    /**
     * Sort complaints by timestamp
     */
    public static void sortByTime(Complaint[] complaints) {
        if (complaints == null || complaints.length <= 1)
            return;
        mergeSortByTime(complaints, 0, complaints.length - 1);
    }

    private static void mergeSortByTime(Complaint[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;

            mergeSortByTime(arr, left, mid);
            mergeSortByTime(arr, mid + 1, right);
            mergeByTime(arr, left, mid, right);
        }
    }

    private static void mergeByTime(Complaint[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Complaint[] leftArr = new Complaint[n1];
        Complaint[] rightArr = new Complaint[n2];

        System.arraycopy(arr, left, leftArr, 0, n1);
        System.arraycopy(arr, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (leftArr[i].getTimestamp().isBefore(rightArr[j].getTimestamp()) ||
                    leftArr[i].getTimestamp().equals(rightArr[j].getTimestamp())) {
                arr[k++] = leftArr[i++];
            } else {
                arr[k++] = rightArr[j++];
            }
        }

        while (i < n1)
            arr[k++] = leftArr[i++];
        while (j < n2)
            arr[k++] = rightArr[j++];
    }
}
