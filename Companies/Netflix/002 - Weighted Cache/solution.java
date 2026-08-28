import java.util.*;
import java.math.*;

class Node {
    String key;
    String value;
    int weight;

    Node(String key, String value, int weight) {
        this.key = key;
        this.value = value;
        this.weight = weight;
    }
}

class WeightedCache {
    private final int maxTotalWeight;
    private int currentWeight;

    private Map<String, Node> map;
    private PriorityQueue<Node> maxHeap;

    public WeightedCache(int maxTotalWeight) {
        this.maxTotalWeight = maxTotalWeight;
        this.currentWeight = 0;
        this.map = new HashMap<>();
        this.maxHeap = new PriorityQueue<>((a, b) -> b.weight - a.weight);
    }

    public String get(String key) {
        if (!map.containsKey(key)) {
            return "";
        }
        return map.get(key).value;
    }

    public void put(String key, String value, int weight) {
        if (weight > maxTotalWeight) {
            return;
        }

        if (map.containsKey(key)) {
            // Update existing node
            Node node = map.get(key);
            maxHeap.remove(node);
            currentWeight -= node.weight;

            node.value = value;
            node.weight = weight;

            currentWeight += weight;
            maxHeap.offer(node);

        } else {
            // Insert new node
            Node node = new Node(key, value, weight);
            map.put(key, node);
            maxHeap.offer(node);
            currentWeight += weight;
        }

        // Evict while exceeding maxTotalWeight
        while (currentWeight > maxTotalWeight) {
            Node toEvict = maxHeap.poll();
            if (toEvict != null && map.containsKey(toEvict.key)) {
                map.remove(toEvict.key);
                currentWeight -= toEvict.weight;
            }
        }
    }
}
