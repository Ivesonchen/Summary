import java.util.*;

class Node {
    String term;
    Node prev;
    Node next;

    Node(String term) {
        this.term = term;
    }
}

class SearchHistory {
    private int capacity;
    private HashMap<String, Node> map;
    private Node head;
    private Node tail;

    SearchHistory(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = null;
        this.tail = null;
    }

    public void add(String term) {
        if (map.containsKey(term)) {
            // Remove the existing node
            Node existingNode = map.get(term);
            removeNode(existingNode);
        }

        // Create a new node and insert it at the head
        Node newNode = new Node(term);
        insertAtHead(newNode);
        map.put(term, newNode);

        // If capacity is exceeded, remove the tail node
        if (map.size() > capacity) {
            removeTail();
        }
    }
    
    public List<String> getTopK(int k) {
        List<String> result = new ArrayList<>();
        Node current = head;
        while (current != null && result.size() < k) {
            result.add(current.term);
            current = current.next;
        }
        return result;
    }

    // Inserts a node at the head of the linked list
    void insertAtHead(Node node) {
        node.next = head;
        node.prev = null;
        if (head != null)
            head.prev = node;
        head = node;
        if (tail == null)
            tail = head;
    }

    // Removes a specific node from the linked list
    void removeNode(Node node) {
        if (node.prev != null)
            node.prev.next = node.next;
        else
            head = node.next;

        if (node.next != null)
            node.next.prev = node.prev;
        else
            tail = node.prev;

        map.remove(node.term);
    }

    // Removes the tail node from the linked list
    void removeTail() {
        if (tail != null) {
            map.remove(tail.term);
            if (tail.prev != null) {
                tail.prev.next = null;
                tail = tail.prev;
            } else {
                // Only one node in the list
                head = null;
                tail = null;
            }
        }
    }
}
