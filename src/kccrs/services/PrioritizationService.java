package kccrs.services;

import kccrs.models.Complaint;
import kccrs.datastructures.MinHeap;

/**
 * MODULE 2: Complaint Prioritization Service
 * Handles priority-based complaint processing
 * Uses: Min Heap (Priority Queue)
 */
public class PrioritizationService {

    private MinHeap priorityQueue;

    public PrioritizationService() {
        this.priorityQueue = new MinHeap();
    }

    /**
     * Add complaint to priority queue based on severity
     */
    public void addToPriorityQueue(Complaint complaint) {
        priorityQueue.insert(complaint);
    }

    /**
     * Process next urgent complaint (extract min)
     */
    public Complaint processUrgent() {
        if (priorityQueue.isEmpty()) {
            return null;
        }
        return priorityQueue.extractMin();
    }

    /**
     * View next urgent complaint without removing
     */
    public Complaint viewNextUrgent() {
        if (priorityQueue.isEmpty()) {
            return null;
        }
        return priorityQueue.peek();
    }

    /**
     * Get all complaints in priority queue
     */
    public Complaint[] getAllPriorityComplaints() {
        return priorityQueue.toArray();
    }

    /**
     * Display priority queue
     */
    public void displayPriorityQueue() {
        priorityQueue.display();
    }

    /**
     * Display heap tree structure
     */
    public void displayTree() {
        priorityQueue.displayTree();
    }

    /**
     * Get queue size
     */
    public int getSize() {
        return priorityQueue.size();
    }

    /**
     * Check if empty
     */
    public boolean isEmpty() {
        return priorityQueue.isEmpty();
    }

    /**
     * Clear priority queue
     */
    public void clear() {
        priorityQueue.clear();
    }
}
