import java.util.*;
import java.math.*;

class WindowedKeyValueStore {
    Map<Integer, Node> map;
    Dll dll; // Double linked list
    int capacity;

    public WindowedKeyValueStore(int capacity, int windowSize) {
        map = new HashMap<>();
        this.dll = new Dll(windowSize);
        this.capacity = capacity;
    }

    public int get(int key, int time) {
        dll.removeExpiredNodes(time);

        if (map.containsKey(key)) {
            Node node = map.get(key);
            dll.remove(node);

            node.time = time;
            dll.addFirst(node);
            return node.val;
        }
        return -1;
    }

    public void put(int key, int value, int time) {
        dll.removeExpiredNodes(time);

        if (map.containsKey(key)) {
            Node node = map.get(key);
            dll.remove(node);

            node.val = value;
            node.time = time;
            dll.addFirst(node);
            return;
        }

        // If we have capacity limit
        if (dll.getSize() == capacity) {
            Node node = dll.removeLast();
            map.remove(node.key);
        }

        Node node = new Node(key, value, time); // use the current time
        map.put(key, node);
        dll.addFirst(node);
    }

    public void remove(int key) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            dll.remove(node);
            map.remove(key);
        }
    }

    public double getAverage(int time) {
        dll.removeExpiredNodes(time);

        if (dll.getSize() == 0)
            return 0;
        return (double) dll.sum / dll.getSize();
    }
}

class Dll {
    Node head, tail;
    int size;
    int sum;
    int windowSize; // time window size

    public Dll(int windowSize) {
        this.windowSize = windowSize;
        head = new Node(-1, -1, -1);
        tail = new Node(-1, -1, -1);
        head.next = tail;
        tail.prev = head;
        sum = 0;
        size = 0;
    }

    public Node addFirst(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
        size++;
        sum += node.val;
        return node;
    }

    public Node remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        sum -= node.val;
        return node;
    }

    public Node removeLast() {
        return this.remove(tail.prev);
    }

    public void removeExpiredNodes(int time) {
        // remove all expired nodes
        while (tail.prev != head && tail.prev.time + this.windowSize < time) {
            this.removeLast();
        }
    }

    public int getSize() {
        return this.size;
    }
}

class Node {
    int val, key;
    int time;
    Node prev, next;

    public Node(int key, int val, int time) {
        this.key = key;
        this.val = val;
        this.time = time;
    }
}
