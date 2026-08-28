import java.util.*;
import java.math.*;

class Pair {
    String receiver;
    Integer count;
    
    public Pair(String receiver, Integer count) {
        this.receiver = receiver;
        this.count = count;
    }
}

class Solution {
    public List<String> getTopKReceivers(String[][] messages, int k) {
        if (messages == null || messages.length == 0 || k <= 0) {
            return new ArrayList<>();
        }

        // Filter out spam messages first using encoded sender-receiver pairs
        Set<String> uniquePairs = new HashSet<>();
        for (String[] love : messages) {
            uniquePairs.add(love[0] + "_" + love[1]);
        }
        
        // Count unique messages per receiver
        Map<String, Integer> receiverCount = new HashMap<>();
        for (String pair : uniquePairs) {
            String[] parts = pair.split("_");
            String receiver = parts[1];
            receiverCount.put(receiver, receiverCount.getOrDefault(receiver, 0) + 1);
        }
        
        // Use min heap to keep track of top k receivers
        PriorityQueue<Pair> minHeap = new PriorityQueue<>(
            (a, b) -> a.count.equals(b.count) ? b.receiver.compareTo(a.receiver) : a.count - b.count
        );
        
        for (String receiver : receiverCount.keySet()) {
            minHeap.offer(new Pair(receiver, receiverCount.get(receiver)));
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        
        // Extract the top k receivers
        List<String> result = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            result.add(0, minHeap.poll().receiver); // Add at beginning to get descending order
        }
        
        return result;
    }
}
