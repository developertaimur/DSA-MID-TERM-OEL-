package kccrs.services;

import kccrs.models.Complaint;
import kccrs.datastructures.HashTable;
import kccrs.datastructures.SinglyLinkedList;

/**
 * MODULE 1: Complaint Registration Service
 * Handles complaint registration with duplicate detection
 * Uses: Hash Table + Singly Linked List
 */
public class ComplaintRegistrationService {
    
    private HashTable hashTable;
    private SinglyLinkedList complaintList;
    
    public ComplaintRegistrationService() {
        this.hashTable = new HashTable();
        this.complaintList = new SinglyLinkedList();
    }
    
    /**
     * Add new complaint with duplicate check
     * Returns: true if added successfully, false if duplicate exists
     */
    public boolean addComplaint(Complaint complaint) {
        // Check for duplicate using hash table (O(1) average)
        if (hashTable.contains(complaint.getComplaintId())) {
            return false;
        }
        
        // Insert into hash table and linked list
        boolean hashInserted = hashTable.insert(complaint);
        if (hashInserted) {
            complaintList.add(complaint);
            return true;
        }
        
        return false;
    }
    
    /**
     * Search complaint by ID
     */
    public Complaint searchById(String complaintId) {
        return hashTable.search(complaintId);
    }
    
    /**
     * Check if complaint exists
     */
    public boolean exists(String complaintId) {
        return hashTable.contains(complaintId);
    }
    
    /**
     * Delete complaint
     */
    public boolean deleteComplaint(String complaintId) {
        boolean deletedFromHash = hashTable.delete(complaintId);
        boolean deletedFromList = complaintList.delete(complaintId);
        return deletedFromHash && deletedFromList;
    }
    
    /**
     * Get all complaints
     */
    public Complaint[] getAllComplaints() {
        return complaintList.toArray();
    }
    
    /**
     * Display all complaints
     */
    public void displayAll() {
        complaintList.display();
    }
    
    /**
     * Get total count
     */
    public int getCount() {
        return complaintList.size();
    }
    
    /**
     * Check if empty
     */
    public boolean isEmpty() {
        return complaintList.isEmpty();
    }
}
