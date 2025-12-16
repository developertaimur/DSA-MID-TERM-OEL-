package kccrs.services;

import kccrs.models.Complaint;
import kccrs.algorithms.*;

/**
 * MODULE 4: Report Generation Service
 * Generates daily reports with different sorting algorithms
 * Uses: Arrays + All Sorting Algorithms
 */
public class ReportService {

    /**
     * Generate report sorted by area using QuickSort
     * QuickSort chosen: Efficient in-place O(n log n) average case
     */
    public static void generateReportByArea(Complaint[] complaints, String algorithm) {
        if (complaints == null || complaints.length == 0) {
            System.out.println("No complaints to report.");
            return;
        }

        Complaint[] copy = complaints.clone();
        long startTime = System.nanoTime();

        switch (algorithm.toUpperCase()) {
            case "BUBBLE":
                BubbleSort.sortByArea(copy);
                break;
            case "SELECTION":
                SelectionSort.sortByArea(copy);
                break;
            case "INSERTION":
                InsertionSort.sortByArea(copy);
                break;
            case "MERGE":
                MergeSort.sortByArea(copy);
                break;
            case "QUICK":
            default:
                QuickSort.sortByArea(copy);
                break;
        }

        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000.0; // Convert to milliseconds

        System.out.println("\n" + "=".repeat(120));
        System.out.println("DAILY REPORT - SORTED BY AREA");
        System.out.println("Algorithm Used: " + algorithm.toUpperCase());
        System.out.println("Time Taken: " + String.format("%.2f", duration) + " ms");
        System.out.println("=".repeat(120));
        System.out.printf("%-12s | %-20s | %-15s | %-12s | %-8s | %s\n",
                "ID", "Citizen", "Area", "Type", "Severity", "Timestamp");
        System.out.println("=".repeat(120));

        for (Complaint c : copy) {
            System.out.println(c);
        }

        System.out.println("=".repeat(120));
        System.out.println("Total Complaints: " + copy.length + "\n");
    }

    /**
     * Generate report sorted by severity using MergeSort
     * MergeSort chosen: Guaranteed O(n log n), stable sorting
     */
    public static void generateReportBySeverity(Complaint[] complaints, String algorithm) {
        if (complaints == null || complaints.length == 0) {
            System.out.println("No complaints to report.");
            return;
        }

        Complaint[] copy = complaints.clone();
        long startTime = System.nanoTime();

        switch (algorithm.toUpperCase()) {
            case "BUBBLE":
                BubbleSort.sortBySeverity(copy);
                break;
            case "SELECTION":
                SelectionSort.sortBySeverity(copy);
                break;
            case "INSERTION":
                InsertionSort.sortBySeverity(copy);
                break;
            case "MERGE":
            default:
                MergeSort.sortBySeverity(copy);
                break;
            case "QUICK":
                QuickSort.sortBySeverity(copy);
                break;
        }

        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000.0;

        System.out.println("\n" + "=".repeat(120));
        System.out.println("DAILY REPORT - SORTED BY SEVERITY (Critical → Low)");
        System.out.println("Algorithm Used: " + algorithm.toUpperCase());
        System.out.println("Time Taken: " + String.format("%.2f", duration) + " ms");
        System.out.println("=".repeat(120));
        System.out.printf("%-12s | %-20s | %-15s | %-12s | %-8s | %s\n",
                "ID", "Citizen", "Area", "Type", "Severity", "Timestamp");
        System.out.println("=".repeat(120));

        for (Complaint c : copy) {
            System.out.println(c);
        }

        System.out.println("=".repeat(120));
        System.out.println("Total Complaints: " + copy.length + "\n");
    }

    /**
     * Generate report sorted by time using InsertionSort
     * InsertionSort chosen: O(n) for nearly sorted data (complaints arrive
     * chronologically)
     */
    public static void generateReportByTime(Complaint[] complaints, String algorithm) {
        if (complaints == null || complaints.length == 0) {
            System.out.println("No complaints to report.");
            return;
        }

        Complaint[] copy = complaints.clone();
        long startTime = System.nanoTime();

        switch (algorithm.toUpperCase()) {
            case "BUBBLE":
                BubbleSort.sortByTime(copy);
                break;
            case "SELECTION":
                SelectionSort.sortByTime(copy);
                break;
            case "INSERTION":
            default:
                InsertionSort.sortByTime(copy);
                break;
            case "MERGE":
                MergeSort.sortByTime(copy);
                break;
            case "QUICK":
                QuickSort.sortByTime(copy);
                break;
        }

        long endTime = System.nanoTime();
        double duration = (endTime - startTime) / 1_000_000.0;

        System.out.println("\n" + "=".repeat(120));
        System.out.println("DAILY REPORT - SORTED BY TIME (Oldest → Newest)");
        System.out.println("Algorithm Used: " + algorithm.toUpperCase());
        System.out.println("Time Taken: " + String.format("%.2f", duration) + " ms");
        System.out.println("=".repeat(120));
        System.out.printf("%-12s | %-20s | %-15s | %-12s | %-8s | %s\n",
                "ID", "Citizen", "Area", "Type", "Severity", "Timestamp");
        System.out.println("=".repeat(120));

        for (Complaint c : copy) {
            System.out.println(c);
        }

        System.out.println("=".repeat(120));
        System.out.println("Total Complaints: " + copy.length + "\n");
    }

    /**
     * Generate comprehensive report with severity distribution
     */
    public static void generateCompleteReport(Complaint[] complaints) {
        if (complaints == null || complaints.length == 0) {
            System.out.println("No complaints to report.");
            return;
        }

        // Count by severity
        int critical = 0, high = 0, medium = 0, low = 0;
        for (Complaint c : complaints) {
            switch (c.getSeverity()) {
                case CRITICAL:
                    critical++;
                    break;
                case HIGH:
                    high++;
                    break;
                case MEDIUM:
                    medium++;
                    break;
                case LOW:
                    low++;
                    break;
            }
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("COMPLETE DAILY REPORT");
        System.out.println("=".repeat(60));
        System.out.println("Total Complaints: " + complaints.length);
        System.out.println("\nSeverity Distribution:");
        System.out.println("  Critical: " + critical);
        System.out.println("  High:     " + high);
        System.out.println("  Medium:   " + medium);
        System.out.println("  Low:      " + low);
        System.out.println("=".repeat(60) + "\n");
    }
}
