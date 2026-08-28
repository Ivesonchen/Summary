import java.util.*;
import java.math.*;

class ChatEventAggregator {
    private final int windowSize;
    private final Map<String, Deque<Integer>> userEvents;

    public ChatEventAggregator(int m) {
        this.windowSize = m;
        this.userEvents = new HashMap<>();
    }

    public void processEvent(String userId, String chatId, int timestamp) {
        Deque<Integer> events = userEvents.get(userId);
        if (events == null) {
            events = new ArrayDeque<>();
            userEvents.put(userId, events);
        }

        // Drop history that cannot affect this or any later window
        removeExpired(events, timestamp);
        events.addLast(timestamp);
    }

    public int getChatCount(String userId, int timestamp) {
        Deque<Integer> events = userEvents.get(userId);
        if (events == null) {
            return 0;
        }

        // Queries need not be monotonic, so do not discard history based on them
        int windowStart = timestamp - windowSize + 1;
        int count = 0;
        for (int eventTimestamp : events) {
            if (eventTimestamp >= windowStart) {
                count += 1;
            }
        }

        return count;
    }

    private void removeExpired(Deque<Integer> events, int timestamp) {
        int windowStart = timestamp - windowSize + 1;
        while (!events.isEmpty() && events.peekFirst() < windowStart) {
            events.removeFirst();
        }
    }
}
