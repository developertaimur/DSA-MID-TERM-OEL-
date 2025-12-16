package kccrs.datastructures;

import kccrs.models.Complaint;

/**
 * Custom Hash Table Implementation for Duplicate Detection
 * Uses chaining (linked list) for collision resolution
 * 
 * Time Complexity:
 * - Insert: O(1) average case, O(n) worst case
 * - Search: O(1) average case, O(n) worst case
 * - Delete: O(1) average case, O(n) worst case
 * 
 * Space Complexity: O(n) where n is number of elements
 */
public class HashTable {
    
    // Node class for chaining
    private class HashNode {
        String key;
        Complaint value;
        HashNode next;
        
        HashNode(String key, Complaint value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    
    private HashNode[] buckets;
    private int capacity;
    private int size;
    private static final double LOAD_FACTOR = 0.75;
    
    /**
     * Constructor
     * @param capacity Initial capacity
     */
    public HashTable(int capacity) {
        this.capacity = capacity;
        this.buckets = new HashNode[capacity];
        this.size = 0;
    }
    
    /**
     * Default constructor
     */
    public HashTable() {
        this(16); // Default capacity
    }
    
    /**
     * Custom hash function
     * Uses polynomial rolling hash
     */
    private int hash(String key) {
        int hash = 0;
        for (int i = 0; i < key.length(); i++) {
            hash = (hash * 31 + key.charAt(i)) % capacity;
        }
        return Math.abs(hash);
    }
    
    /**
     * Insert a complaint into hash table
     * @param complaint Complaint to insert
     * @return true if inserted, false if duplicate exists
     */
    public boolean insert(Complaint complaint) {
        if (complaint == null) return false;
        
        String key = complaint.getComplaintId();
        
        // Check if duplicate exists
        if (search(key) != null) {
            return false; // Duplicate found
        }
        
        // Resize if load factor exceeded
        if ((double) size / capacity >= LOAD_FACTOR) {
            resize();
        }
        
        int index = hash(key);
        HashNode newNode = new HashNode(key, complaint);
        
        // Insert at head of chain
        if (buckets[index] == null) {
            buckets[index] = newNode;
        } else {
            newNode.next = buckets[index];
            buckets[index] = newNode;
        }
        
        size++;
        return true;
    }
    
    /**
     * Search for a complaint by ID
     * @param complaintId ID to search
     * @return Complaint if found, null otherwise
     */
    public Complaint search(String complaintId) {
        int index = hash(complaintId);
        HashNode current = buckets[index];
        
        while (current != null) {
            if (current.key.equals(complaintId)) {
                return current.value;
            }
            current = current.next;
        }
        
        return null; // Not found
    }
    
    /**
     * Check if complaint exists
     * @param complaintId ID to check
     * @return true if exists, false otherwise
     */
    public boolean contains(String complaintId) {
        return search(complaintId) != null;
    }
    
    /**
     * Delete a complaint by ID
     * @param complaintId ID to delete
     * @return true if deleted, false if not found
     */
    public boolean delete(String complaintId) {
        int index = hash(complaintId);
        HashNode current = buckets[index];
        HashNode prev = null;
        
        while (current != null) {
            if (current.key.equals(complaintId)) {
                if (prev == null) {
                    // Delete head
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        
        return false; // Not found
    }
    
    /**
     * Resize the hash table (double capacity)
     */
    private void resize() {
        int newCapacity = capacity * 2;
        HashNode[] oldBuckets = buckets;
        buckets = new HashNode[newCapacity];
        capacity = newCapacity;
        size = 0;
        
        // Rehash all elements
        for (HashNode head : oldBuckets) {
            HashNode current = head;
            while (current != null) {
                insert(current.value);
                current = current.next;
            }
        }
    }
    
    /**
     * Get all complaints
     * @return Array of all complaints
     */
    public Complaint[] getAllComplaints() {
        Complaint[] complaints = new Complaint[size];
        int index = 0;
        
        for (HashNode head : buckets) {
            HashNode current = head;
            while (current != null) {
                complaints[index++] = current.value;
                current = current.next;
            }
        }
        
        return complaints;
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
        return size == 0;
    }
    
    /**
     * Clear all entries
     */
    public void clear() {
        buckets = new HashNode[capacity];
        size = 0;
    }
    
    /**
     * Display hash table contents
     */
    public void display() {
        System.out.println("\n========== Hash Table Contents ==========");
        System.out.println("Size: " + size + " | Capacity: " + capacity);
        System.out.println("Load Factor: " + String.format("%.2f", (double) size / capacity));
        System.out.println("=========================================\n");
        
        for (int i = 0; i < capacity; i++) {
            if (buckets[i] != null) {
                System.out.print("Bucket " + i + ": ");
                HashNode current = buckets[i];
                while (current != null) {
                    System.out.print(current.key + " -> ");
                    current = current.next;
                }
                System.out.println("null");
            }
        }
    }
}
