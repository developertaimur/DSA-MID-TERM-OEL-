package kccrs.services;

import kccrs.models.Complaint;
import kccrs.datastructures.Stack;

/**
 * MODULE 5: Undo Service
 * Handles undo operations using stack
 * Uses: Stack + Recursion
 */
public class UndoService {

    private Stack<String> addedComplaintsStack; // Track added complaint IDs
    private Stack<String> processedComplaintsStack; // Track processed complaint IDs

    public UndoService() {
        this.addedComplaintsStack = new Stack<>();
        this.processedComplaintsStack = new Stack<>();
    }

    /**
     * Record an added complaint
     */
    public void recordAdd(String complaintId) {
        addedComplaintsStack.push(complaintId);
    }

    /**
     * Record a processed complaint
     */
    public void recordProcess(String complaintId) {
        processedComplaintsStack.push(complaintId);
    }

    /**
     * Undo last added complaint
     * Returns the complaint ID to be removed
     */
    public String undoLastAdded() {
        if (addedComplaintsStack.isEmpty()) {
            return null;
        }
        return addedComplaintsStack.pop();
    }

    /**
     * Undo last processed complaint
     * Returns the complaint ID to be re-added to queue
     */
    public String undoLastProcessed() {
        if (processedComplaintsStack.isEmpty()) {
            return null;
        }
        return processedComplaintsStack.pop();
    }

    /**
     * View last added without removing
     */
    public String peekLastAdded() {
        if (addedComplaintsStack.isEmpty()) {
            return null;
        }
        return addedComplaintsStack.peek();
    }

    /**
     * View last processed without removing
     */
    public String peekLastProcessed() {
        if (processedComplaintsStack.isEmpty()) {
            return null;
        }
        return processedComplaintsStack.peek();
    }

    /**
     * Display history of added complaints
     */
    public void displayAddedHistory() {
        System.out.println("\n========== Added Complaints History ==========");
        if (addedComplaintsStack.isEmpty()) {
            System.out.println("No additions to undo.");
        } else {
            addedComplaintsStack.display();
        }
    }

    /**
     * Display history of processed complaints
     */
    public void displayProcessedHistory() {
        System.out.println("\n========== Processed Complaints History ==========");
        if (processedComplaintsStack.isEmpty()) {
            System.out.println("No processed complaints to undo.");
        } else {
            processedComplaintsStack.display();
        }
    }

    /**
     * Display added history in reverse order (using recursion)
     */
    public void displayAddedHistoryReverse() {
        System.out.println("\n========== Added History (Reverse Order using Recursion) ==========");
        if (addedComplaintsStack.isEmpty()) {
            System.out.println("No additions to display.");
        } else {
            addedComplaintsStack.displayReverse();
        }
    }

    /**
     * Display processed history in reverse order (using recursion)
     */
    public void displayProcessedHistoryReverse() {
        System.out.println("\n========== Processed History (Reverse Order using Recursion) ==========");
        if (processedComplaintsStack.isEmpty()) {
            System.out.println("No processed complaints to display.");
        } else {
            processedComplaintsStack.displayReverse();
        }
    }

    /**
     * Get count of operations that can be undone
     */
    public int getAddedCount() {
        return addedComplaintsStack.size();
    }

    public int getProcessedCount() {
        return processedComplaintsStack.size();
    }

    /**
     * Clear all history
     */
    public void clearAll() {
        addedComplaintsStack.clear();
        processedComplaintsStack.clear();
    }
}
