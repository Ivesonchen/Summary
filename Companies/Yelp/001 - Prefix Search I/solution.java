import java.util.*;
import java.math.*;

class BizEntry {
    int index;
    String name;
    BizEntry(int index, String name) {
        this.index = index;
        this.name = name;
    }
}

class Solution {
    public List<String> topKNames(String[] bizNames, String prefix, int k) {
        // Sorts by occurrence index first, then lexicographically.
        PriorityQueue<BizEntry> heap = new PriorityQueue<>((a, b) -> {
            if (a.index != b.index) {
                return a.index - b.index;
            }
            return a.name.compareTo(b.name);
        });

        for (String name : bizNames) {
            String[] words = name.toLowerCase().split(" ");
            int idx = Integer.MAX_VALUE;
            // Check each word for the prefix with minimum index.
            for (int i = 0; i < words.length; i++) {
                if (words[i].startsWith(prefix.toLowerCase())) {
                    idx = Math.min(idx, i);
                }
            }
            // If at least one word matches, add to the heap.
            if (idx != Integer.MAX_VALUE) {
                heap.add(new BizEntry(idx, name));
            }
        }

        List<String> result = new ArrayList<>();
        for (int i = 0; i < k && !heap.isEmpty(); i++) {
            result.add(heap.poll().name);
        }
        return result;
    }
}
