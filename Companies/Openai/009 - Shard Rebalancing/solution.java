import java.util.*;

class Shard {
    String id;
    int start;
    int end;

    Shard(String id, int start, int end) {
        this.id = id;
        this.start = start;
        this.end = end;
    }

    @Override
    public String toString() {
        return id + ":" + start + ":" + end;
    }
}

public class Solution {
    public List<String> rebalance(int limit, List<String> input) {
        if (input.isEmpty()) return new ArrayList<>();

        List<Shard> shards = new ArrayList<>();
        for (String s : input) {
            String[] parts = s.split(":");
            shards.add(new Shard(parts[0], Integer.parseInt(parts[1]), Integer.parseInt(parts[2])));
        }

        int maxEnd = Integer.MIN_VALUE;
        for (Shard s : shards) {
            if (s.end > maxEnd) maxEnd = s.end;
        }

        // Sort by start asc, then end asc
        shards.sort((a, b) -> a.start != b.start
                ? Integer.compare(a.start, b.start)
                : Integer.compare(a.end, b.end));

        // Min-heap of active shard end boundaries
        PriorityQueue<Integer> endHeap = new PriorityQueue<>();
        int lastStart = Integer.MIN_VALUE;
        List<Shard> accepted = new ArrayList<>();

        for (Shard shard : shards) {
            int newStart = Math.max(shard.start, lastStart);

            // Shift start until coverage at newStart is below limit
            while (true) {
                while (!endHeap.isEmpty() && endHeap.peek() < newStart) {
                    endHeap.poll();
                }

                if (endHeap.size() < limit) break;
                // Shift past the earliest ending active shard
                newStart = endHeap.poll() + 1;
            }

            if (newStart > shard.end) {
                continue;
            }

            shard.start = newStart;
            endHeap.add(shard.end);
            lastStart = newStart;
            accepted.add(shard);
        }

        // Fill gaps and extend last shard to maxEnd
        if (!accepted.isEmpty()) {
            int coverEnd = accepted.get(0).end;
            for (int i = 1; i < accepted.size(); i = i + 1) {
                Shard prev = accepted.get(i - 1);
                Shard cur = accepted.get(i);

                if (cur.start > coverEnd + 1) {
                    // Gap exists
                    prev.end = cur.start - 1;
                    coverEnd = prev.end;
                }
                if (cur.end > coverEnd) coverEnd = cur.end;
            }
            Shard last = accepted.get(accepted.size() - 1);
            if (maxEnd > last.end) last.end = maxEnd;
        }

        List<String> result = new ArrayList<>();
        for (Shard s : accepted) {
            result.add(s.toString());
        }
        return result;
    }
}
