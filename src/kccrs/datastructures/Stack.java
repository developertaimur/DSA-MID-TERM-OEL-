package kccrs.datastructures;

/**
 * Stack Implementation (LIFO - Last In First Out)
 * Used for undo operations
 * 
 * Time Complexity:
 * - Push: O(1)
 * - Pop: O(1)
 * - Peek: O(1)
 * 
 * Space Complexity: O(n) where n is number of elements
 */
public class Stack<T> {
    
    // Node class
    private class Node {
        T data;
        Node next;
        
        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    
    private Node top;
    private int size;
    
    /**
     * Constructor
     */
    public Stack() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Push element onto stack
     * Time: O(1)
     */
    public void push(T data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }
    
    /**
     * Pop element from stack
     * Time: O(1)
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }
    
    /**
     * Peek at top element without removing
     * Time: O(1)
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return top.data;
    }
    
    /**
     * Check if stack is empty
     */
    public boolean isEmpty() {
        return top == null;
    }
    
    /**
     * Get stack size
     */
    public int size() {
        return size;
    }
    
    /**
     * Clear stack
     */
    public void clear() {
        top = null;
        size = 0;
    }
    
    /**
     * Display stack contents (top to bottom)
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        
        System.out.println("\n========== Stack Contents (Top to Bottom) ==========");
        Node current = top;
        int position = 1;
        
        while (current != null) {
            System.out.println(position + ". " + current.data);
            current = current.next;
            position++;
        }
        
        System.out.println("===================================================");
        System.out.println("Stack Size: " + size + "\n");
    }
    
    /**
     * Display in reverse order (bottom to top) using recursion
     * This demonstrates recursive traversal
     */
    public void displayReverse() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        
        System.out.println("\n========== Stack Contents (Bottom to Top - Using Recursion) ==========");
        displayReverseHelper(top, 1);
        System.out.println("======================================================================");
        System.out.println("Stack Size: " + size + "\n");
    }
    
    /**
     * Recursive helper for reverse display
     */
    private int displayReverseHelper(Node node, int position) {
        if (node == null) {
            return position;
        }
        
        int nextPosition = displayReverseHelper(node.next, position);
        System.out.println(nextPosition + ". " + node.data);
        return nextPosition + 1;
    }
    
    /**
     * Convert stack to array
     */
    @SuppressWarnings("unchecked")
    public T[] toArray() {
        if (size == 0) return (T[]) new Object[0];
        
        T[] array = (T[]) new Object[size];
        Node current = top;
        int index = 0;
        
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        
        return array;
    }
}
