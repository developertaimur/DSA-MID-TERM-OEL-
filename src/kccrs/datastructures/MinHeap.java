package kccrs.datastructures;

import kccrs.models.Complaint;

/**
 * Min Heap Implementation for Priority Queue
 * Lower priority value = Higher urgency (Critical=1, High=2, Medium=3, Low=4)
 * 
 * Time Complexity:
 * - Insert: O(log n)
 * - Extract Min: O(log n)
 * - Peek: O(1)
 * - Heapify: O(log n)
 * 
 * Space Complexity: O(n) where n is number of elements
 */
public class MinHeap {
    
    private Complaint[] heap;
    private int size;
    private int capacity;
    
    /**
     * Constructor
     */
    public MinHeap(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.heap = new Complaint[capacity];
    }
    
    /**
     * Default constructor
     */
    public MinHeap() {
        this(100);
    }
    
    // Helper methods for parent/child indices
    private int parent(int index) {
        return (index - 1) / 2;
    }
    
    private int leftChild(int index) {
        return 2 * index + 1;
    }
    
    private int rightChild(int index) {
        return 2 * index + 2;
    }
    
    /**
     * Swap two elements
     */
    private void swap(int i, int j) {
        Complaint temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }
    
    /**
     * Insert complaint into heap
     * Time: O(log n)
     */
    public boolean insert(Complaint complaint) {
        if (size >= capacity) {
            resize();
        }
        
        // Insert at end and bubble up
        heap[size] = complaint;
        int current = size;
        size++;
        
        // Bubble up to maintain min heap property
        while (current > 0 && heap[current].getPriorityValue() < heap[parent(current)].getPriorityValue()) {
            swap(current, parent(current));
            current = parent(current);
        }
        
        return true;
    }
    
    /**
     * Extract minimum (highest priority) complaint
     * Time: O(log n)
     */
    public Complaint extractMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        
        Complaint min = heap[0];
        
        // Move last element to root and heapify down
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        
        if (size > 0) {
            heapifyDown(0);
        }
        
        return min;
    }
    
    /**
     * Peek at minimum element without removing
     * Time: O(1)
     */
    public Complaint peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[0];
    }
    
    /**
     * Heapify down from given index
     * Time: O(log n)
     */
    private void heapifyDown(int index) {
        int smallest = index;
        int left = leftChild(index);
        int right = rightChild(index);
        
        // Find smallest among node and its children
        if (left < size && heap[left].getPriorityValue() < heap[smallest].getPriorityValue()) {
            smallest = left;
        }
        
        if (right < size && heap[right].getPriorityValue() < heap[smallest].getPriorityValue()) {
            smallest = right;
        }
        
        // If smallest is not current node, swap and continue heapifying
        if (smallest != index) {
            swap(index, smallest);
            heapifyDown(smallest);
        }
    }
    
    /**
     * Resize heap capacity
     */
    private void resize() {
        capacity *= 2;
        Complaint[] newHeap = new Complaint[capacity];
        System.arraycopy(heap, 0, newHeap, 0, size);
        heap = newHeap;
    }
    
    /**
     * Check if heap is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Get heap size
     */
    public int size() {
        return size;
    }
    
    /**
     * Clear heap
     */
    public void clear() {
        heap = new Complaint[capacity];
        size = 0;
    }
    
    /**
     * Get all complaints as array (in heap order, not sorted)
     */
    public Complaint[] toArray() {
        Complaint[] array = new Complaint[size];
        System.arraycopy(heap, 0, array, 0, size);
        return array;
    }
    
    /**
     * Display heap contents
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Priority Queue is empty.");
            return;
        }
        
        System.out.println("\n========== Priority Queue (Min Heap) ==========");
        System.out.println("Size: " + size);
        System.out.println("Next Urgent Complaint: " + heap[0].getComplaintId() + 
                         " (Severity: " + heap[0].getSeverity() + ")");
        System.out.println("=".repeat(120));
        System.out.printf("%-12s | %-20s | %-15s | %-12s | %-8s | %s\n",
                "ID", "Citizen", "Area", "Type", "Severity", "Timestamp");
        System.out.println("=".repeat(120));
        
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i]);
        }
        
        System.out.println("=".repeat(120) + "\n");
    }
    
    /**
     * Display heap structure (tree visualization)
     */
    public void displayTree() {
        if (isEmpty()) {
            System.out.println("Heap is empty.");
            return;
        }
        
        System.out.println("\n========== Heap Tree Structure ==========");
        displayTreeHelper(0, 0);
        System.out.println("=========================================\n");
    }
    
    /**
     * Recursive helper for tree visualization
     */
    private void displayTreeHelper(int index, int level) {
        if (index >= size) return;
        
        // Display right subtree
        if (rightChild(index) < size) {
            displayTreeHelper(rightChild(index), level + 1);
        }
        
        // Display current node
        System.out.println("  ".repeat(level) + heap[index].getComplaintId() + 
                         " (" + heap[index].getSeverity() + ")");
        
        // Display left subtree
        if (leftChild(index) < size) {
            displayTreeHelper(leftChild(index), level + 1);
        }
    }
}
