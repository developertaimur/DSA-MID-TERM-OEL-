package kccrs.datastructures;

import kccrs.models.Complaint;

/**
 * Doubly Linked List Implementation
 * Used for bidirectional navigation through complaint history
 * 
 * Time Complexity:
 * - Insert at head/tail: O(1)
 * - Delete: O(n)
 * - Forward/Backward traversal: O(n)
 * 
 * Space Complexity: O(n) where n is number of nodes
 */
public class DoublyLinkedList {
    
    // Node class with prev and next pointers
    private class Node {
        Complaint data;
        Node prev;
        Node next;
        
        Node(Complaint data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }
    
    private Node head;
    private Node tail;
    private int size;
    
    /**
     * Constructor
     */
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    
    /**
     * Add at the end
     * Time: O(1)
     */
    public void add(Complaint complaint) {
        Node newNode = new Node(complaint);
        
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }
    
    /**
     * Add at the beginning
     * Time: O(1)
     */
    public void addFirst(Complaint complaint) {
        Node newNode = new Node(complaint);
        
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }
    
    /**
     * Delete complaint by ID
     * Time: O(n)
     */
    public boolean delete(String complaintId) {
        if (head == null) return false;
        
        Node current = head;
        
        while (current != null) {
            if (current.data.getComplaintId().equals(complaintId)) {
                // Update pointers
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next; // Deleting head
                }
                
                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev; // Deleting tail
                }
                
                size--;
                return true;
            }
            current = current.next;
        }
        
        return false;
    }
    
    /**
     * Display forward (head to tail)
     */
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        
        System.out.println("\n========== Forward Traversal ==========");
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
        System.out.println("Total: " + size + " complaints\n");
    }
    
    /**
     * Display backward (tail to head)
     */
    public void displayBackward() {
        if (tail == null) {
            System.out.println("List is empty.");
            return;
        }
        
        System.out.println("\n========== Backward Traversal ==========");
        Node current = tail;
        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
        System.out.println("Total: " + size + " complaints\n");
    }
    
    /**
     * Get all complaints as array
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
     * Search complaint by ID
     */
    public Complaint search(String complaintId) {
        Node current = head;
        
        while (current != null) {
            if (current.data.getComplaintId().equals(complaintId)) {
                return current.data;
            }
            current = current.next;
        }
        
        return null;
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return head == null;
    }
    
    public void clear() {
        head = tail = null;
        size = 0;
    }
    
    public Complaint getFirst() {
        return (head != null) ? head.data : null;
    }
    
    public Complaint getLast() {
        return (tail != null) ? tail.data : null;
    }
}
