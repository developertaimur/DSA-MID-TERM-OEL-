package kccrs.datastructures;

/**
 * Queue Implementation (FIFO - First In First Out)
 * Used for complaint processing in order received
 * 
 * Time Complexity:
 * - Enqueue: O(1)
 * - Dequeue: O(1)
 * - Peek: O(1)
 * 
 * Space Complexity: O(n) where n is number of elements
 */
public class Queue<T> {
    
    // Node class
    private class Node {
        T data;
        Node next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node front;  // Front of queue (dequeue from here)
    private Node rear;   // Rear of queue (enqueue here)
    private int size;
    
    /**
     * Constructor
     */
    public Queue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }
    
    /**
     * Add element to rear of queue
     * Time: O(1)
     */
    public void enqueue(T data) {
        Node newNode = new Node(data);
        
        if (rear == null) {
            // Queue is empty
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    
    /**
     * Remove and return element from front of queue
     * Time: O(1)
     */
    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        
        T data = front.data;
        front = front.next;
        
        if (front == null) {
            // Queue became empty
            rear = null;
        }
        
        size--;
        return data;
    }
    
    /**
     * Get front element without removing
     * Time: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return front.data;
    }
    
    /**
     * Check if queue is empty
     */
    public boolean isEmpty() {
        return front == null;
    }
    
    /**
     * Get queue size
     */
    public int size() {
        return size;
    }
    
    /**
     * Clear queue
     */
    public void clear() {
        front = rear = null;
        size = 0;
    }
    
    /**
     * Display queue contents
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        
        System.out.println("\n========== Queue Contents (Front to Rear) ==========");
        Node current = front;
        int position = 1;
        
        while (current != null) {
            System.out.println(position + ". " + current.data);
            current = current.next;
            position++;
        }
        
        System.out.println("====================================================");
        System.out.println("Queue Size: " + size + "\n");
    }
    
    /**
     * Convert queue to array
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        if (size == 0) return (T[]) new Object[0];
        
        T[] array = (T[]) new Object[size];
        Node current = front;
        int index = 0;
        
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        
        return array;
    }
}
