import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> mergePriceStreams(List<List<String>> streams) {
        // Use min heap to merge k sorted streams
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> result = new ArrayList<>();
        int currentPrice = 0;

        for (int i = 0; i < streams.size(); i++) {
            List<String> stream = streams.get(i);
            if (!stream.isEmpty()) {
                int[] parsed = parseEvent(stream.get(0));
                int timestamp = parsed[0];
                int price_change = parsed[1];
                minHeap.offer(new int[]{timestamp, price_change, i, 0});
            }
        }

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int timestamp = current[0];
            int priceChange = current[1];
            int streamIndex = current[2];
            int eventIndex = current[3];

            // Aggregate all events at the same timestamp
            int totalChange = priceChange;
            while (!minHeap.isEmpty() && minHeap.peek()[0] == timestamp) {
                int[] next = minHeap.poll();
                int change = next[1];
                int streamIdx = next[2];
                int eventIdx = next[3];
                totalChange += change;

                if (eventIdx + 1 < streams.get(streamIdx).size()) {
                    int[] nextParsed = parseEvent(streams.get(streamIdx).get(eventIdx + 1));
                    int next_timestamp = nextParsed[0];
                    int next_change = nextParsed[1];
                    minHeap.offer(new int[]{next_timestamp, next_change, streamIdx, eventIdx + 1});
                }
            }

            // Update current price and add to result
            currentPrice += totalChange;
            result.add(Arrays.asList(timestamp, currentPrice));

            // Add next event from the original stream if exists
            if (eventIndex + 1 < streams.get(streamIndex).size()) {
                int[] nextParsed = parseEvent(streams.get(streamIndex).get(eventIndex + 1));
                int next_timestamp = nextParsed[0];
                int next_change = nextParsed[1];
                minHeap.offer(new int[]{next_timestamp, next_change, streamIndex, eventIndex + 1});
            }
        }

        return result;
    }

    private int[] parseEvent(String event_str) {
        String[] parts = event_str.split(",");
        int timestamp = Integer.parseInt(parts[0].trim());
        int price_change = Integer.parseInt(parts[1].trim());
        return new int[]{timestamp, price_change};
    }
}
