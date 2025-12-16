package kccrs.datastructures;

import kccrs.models.Complaint;

/**
 * Singly Linked List Implementation
 * Used for storing complaint records dynamically
 * 
 * Time Complexity:
 * - Insert at head: O(1)
 * - Insert at tail: O(1) with tail pointer
 * - Search: O(n)
 * - Delete: O(n)
 * - Display: O(n)
 * 
 * Space Complexity: O(n) where n is number of nodes
 */
public class SinglyLinkedList {
    
    // Node class
    private class Node {
        Complaint data;
        Node next;
        
        Node(Complaint data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node head;
    private Node tail;
    private int size;
    
    /**
     * Constructor
     */
    public SinglyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    /**
     * Add complaint at the end
     * Time: O(1)
     */
    public void add(Complaint complaint) {
        Node newNode = new Node(complaint);
        
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }
    
    /**
     * Add complaint at the beginning
     * Time: O(1)
     */
    public void addFirst(Complaint complaint) {
        Node newNode = new Node(complaint);
        
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }
    
    /**
     * Search complaint by ID
     * Time: O(n)
     */
    public Complaint search(String complaintId) {
        Node current = head;
        
        while (current != null) {
            if (current.data.getComplaintId().equals(complaintId)) {
                return current.data;
            }
            current = current.next;
        }
        
        return null; // Not found
    }
    
    /**
     * Delete complaint by ID
     * Time: O(n)
     */
    public boolean delete(String complaintId) {
        if (head == null) return false;
        
        // If head needs to be deleted
        if (head.data.getComplaintId().equals(complaintId)) {
            head = head.next;
            if (head == null) {
                tail = null; // List became empty
            }
            size--;
            return true;
        }
        
        // Search for the node to delete
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getComplaintId().equals(complaintId)) {
                if (current.next == tail) {
                    tail = current; // Update tail if deleting last node
                }
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        
        return false; // Not found
    }
    
    /**
     * Get all complaints as array
     * Time: O(n)
     */
    public Complaint[] toArray() {
        if (size == 0) return new Complaint[0];
        
        Complaint[] array = new Complaint[size];
        Node current = head;
        int index = 0;
        
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        
        return array;
    }
    
    /**
     * Display all complaints
     */
    public void display() {
        if (head == null) {
            System.out.println("No complaints to display.");
            return;
        }
        
        System.out.println("\n" + "=".repeat(120));
        System.out.printf("%-12s | %-20s | %-15s | %-12s | %-8s | %s\n",
                "ID", "Citizen", "Area", "Type", "Severity", "Timestamp");
        System.out.println("=".repeat(120));
        
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        
        System.out.println("=".repeat(120));
        System.out.println("Total Complaints: " + size);
    }
    
    /**
     * Get size
     */
    public int size() {
        return size;
    }
    
    /**
     * Check if empty
     */
    public boolean isEmpty() {
        return head == null;
    }
    
    /**
     * Clear all nodes
     */
    public void clear() {
        head = tail = null;
        size = 0;
    }
    
    /**
     * Get first complaint
     */
    public Complaint getFirst() {
        return (head != null) ? head.data : null;
    }
    
    /**
     * Get last complaint
     */
    public Complaint getLast() {
        return (tail != null) ? tail.data : null;
    }
}
