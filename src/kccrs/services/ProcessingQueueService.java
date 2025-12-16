package kccrs.services;

import kccrs.datastructures.Queue;

/**
 * MODULE 3: Processing Queue Service
 * Handles FIFO complaint processing
 * Uses: Queue
 */
public class ProcessingQueueService {

    private Queue<String> processingQueue; // Store complaint IDs

    public ProcessingQueueService() {
        this.processingQueue = new Queue<>();
    }

    /**
     * Add complaint ID to processing queue
     */
    public void enqueue(String complaintId) {
        processingQueue.enqueue(complaintId);
    }

    /**
     * Process next complaint (FIFO)
     */
    public String dequeue() {
        if (processingQueue.isEmpty()) {
            return null;
        }
        return processingQueue.dequeue();
    }

    /**
     * View next complaint without removing
     */
    public String viewNext() {
        if (processingQueue.isEmpty()) {
            return null;
        }
        return processingQueue.peek();
    }

    /**
     * Display processing queue
     */
    public void displayQueue() {
        processingQueue.display();
    }

    /**
     * Get queue size
     */
    public int getSize() {
        return processingQueue.size();
    }

    /**
     * Check if empty
     */
    public boolean isEmpty() {
        return processingQueue.isEmpty();
    }

    /**
     * Clear queue
     */
    public void clear() {
        processingQueue.clear();
    }

    /**
     * Get all complaint IDs in queue
     */
    public String[] getAllInQueue() {
        return processingQueue.toArray();
    }
}
