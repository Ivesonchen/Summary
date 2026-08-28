import java.util.*;

class InfiniteQueue {
    private Dll dll; // Double linked list
    private Map<Node, Integer> map; // Key: Node; Value: index
    private List<Node> list;
    private Random rand;

    public InfiniteQueue() {
        this.dll = new Dll();
        this.map = new HashMap<>();
        this.list = new ArrayList<>();
        this.rand = new Random();
    }

    public void offer(int val) {
        Node node = new Node(val);
        int idx = list.size();

        dll.addFirst(node);
        map.put(node, idx);
        list.add(node);
    }

    public int poll() {
        if (list.isEmpty()) {
            return -1;
        }

        Node node = dll.removeLast();
        int idx = map.get(node);

        // Delete node in the list in O(1): Replace current node with the last node in the list
        int lastIdx = list.size() - 1;
        Node lastNode = list.get(lastIdx);
        list.set(idx, lastNode);
        map.put(lastNode, idx);

        // Remove current node from both map and list
        list.remove(lastIdx);
        map.remove(node);

        return node.val;
    }

    public int getRandom() {
        if (list.isEmpty()) {
            return -1;
        }

        int n = rand.nextInt(list.size());
        return list.get(n).val;
    }
}

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
    }
}

class Dll {
    Node head, tail;
    int size;

    Dll() {
        head = new Node(-1);
        tail = new Node(-1);
        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public Node addFirst(Node node) {
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
        node.prev = head;
        size++;
        return node;
    }

    private Node remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
        size--;
        return node;
    }

    public Node removeLast() {
        return this.remove(tail.prev);
    }
}

public class Solution {
    public static void main(String[] args) {
        InfiniteQueue queue = new InfiniteQueue();
        queue.offer(1);
        queue.offer(2);
        queue.offer(3);
        queue.offer(4);
        queue.offer(5);

        System.out.println("Below are random outputs:");
        System.out.println(queue.getRandom());
        System.out.println(queue.getRandom());
        System.out.println(queue.getRandom());
        System.out.println("Below are fixed outputs:");
        System.out.println(queue.poll()); // Expected output: 1
        System.out.println(queue.poll()); // Expected output: 2
        System.out.println(queue.poll()); // Expected output: 3
        System.out.println(queue.poll()); // Expected output: 4
        System.out.println(queue.poll()); // Expected output: 5
        System.out.println(queue.poll()); // Expected output: -1
    }
}
