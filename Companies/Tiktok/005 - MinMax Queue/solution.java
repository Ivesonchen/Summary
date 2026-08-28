import java.util.*;
import java.math.*;

class MinMaxQueue {
    private Deque<Integer> queue;
    private Deque<Integer> minQueue;
    private Deque<Integer> maxQueue;

    public MinMaxQueue() {
        this.queue = new ArrayDeque<>();
        this.minQueue = new ArrayDeque<>();
        this.maxQueue = new ArrayDeque<>();
    }

    public void enqueue(int element) {
        if (this.queue.size() == 0) {
            this.queue.addLast(element);
            this.minQueue.addLast(element);
            this.maxQueue.addLast(element);
        } else {
            this.queue.addLast(element);
            
            // For minimum deque: pop elements from back until the element at back is greater than current
            while (!this.minQueue.isEmpty() && this.minQueue.peekLast() > element) {
                this.minQueue.removeLast();
            }
            this.minQueue.addLast(element);
            
            // For maximum deque: pop elements from back until the element at back is smaller than current
            while (!this.maxQueue.isEmpty() && this.maxQueue.peekLast() < element) {
                this.maxQueue.removeLast();
            }
            this.maxQueue.addLast(element);
        }
    }

    public int dequeue() {
        int removed = this.queue.peekFirst();
        
        this.queue.removeFirst();
        
        if (!this.minQueue.isEmpty() && removed == this.minQueue.peekFirst()) {
            this.minQueue.removeFirst();
        }
        
        if (!this.maxQueue.isEmpty() && removed == this.maxQueue.peekFirst()) {
            this.maxQueue.removeFirst();
        }
        
        return removed;
    }

    public int getMin() {
        return this.minQueue.peekFirst();
    }

    public int getMax() {
        return this.maxQueue.peekFirst();
    }
}
