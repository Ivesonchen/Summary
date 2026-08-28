import java.util.*;

class ExperienceEntry {
    String name;
    long earnings;

    ExperienceEntry(String name, long earnings) {
        this.name = name;
        this.earnings = earnings;
    }
}

class Solution {
    public List<String> processOperations(String[] operations, String[] experiences, int[] deltas) {
        Map<String, Long> earningsMap = new HashMap<>();
        // highest earnings first -> lexicographically smallest name for tie-breaking
        PriorityQueue<ExperienceEntry> maxHeap = new PriorityQueue<>((a, b) ->
            b.earnings != a.earnings ? Long.compare(b.earnings, a.earnings) : a.name.compareTo(b.name));
        List<String> results = new ArrayList<>();

        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("U")) {
                String name = experiences[i];
                long updated = earningsMap.getOrDefault(name, 0L) + deltas[i];
                earningsMap.put(name, updated);
                maxHeap.offer(new ExperienceEntry(name, updated));
            } else {
                // discard stale heap entries before reading the top
                while (!maxHeap.isEmpty() && maxHeap.peek().earnings != earningsMap.get(maxHeap.peek().name)) {
                    maxHeap.poll();
                }
                results.add(maxHeap.peek().name);
            }
        }

        return results;
    }
}
