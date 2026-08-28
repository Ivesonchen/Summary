import java.util.*;

class LRUCache {
    private int capacity;
    private Map<Integer, ListNode> cache;
    private ListNode head, tail;

    private class ListNode {
        int key, val;
        ListNode prev, next;
        ListNode(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.head = new ListNode(-1, -1);
        this.tail = new ListNode(-1, -1);
        head.next = tail;
        tail.prev = head;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            ListNode oldNode = cache.get(key);
            _remove(oldNode);
        }

        ListNode node = new ListNode(key, value);
        cache.put(key, node);
        _add(node);

        if (cache.size() > capacity) {
            ListNode nodeToDel = head.next;
            _remove(nodeToDel);
            cache.remove(nodeToDel.key);
        }
    }

    public int get(int key) {
        if (cache.containsKey(key)) {
            ListNode node = cache.get(key);
            _remove(node);
            _add(node);
            return node.val;
        } else { // not found
            return -1;
        }
    }

    public void resize(int newCapacity) {
        this.capacity = newCapacity;
        // If new capacity is smaller, evict LRU items until size matches
        while (cache.size() > capacity) {
            ListNode nodeToDel = head.next;
            _remove(nodeToDel);
            cache.remove(nodeToDel.key);
        }
    }

    private void _remove(ListNode node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void _add(ListNode node) {
        ListNode previousEnd = tail.prev;
        previousEnd.next = node;
        node.prev = previousEnd;
        node.next = tail;
        tail.prev = node;
    }
}
