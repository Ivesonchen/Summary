import java.util.*;
import java.math.*;

class DetectionSystem {
    private int threshold;
    private int windowSize;
    private Map<String, Queue<Integer>> map; // Map each IP to a deque of timestamps within the current window

    public DetectionSystem(int threshold, int windowSize) {
        this.threshold = threshold;
        this.windowSize = windowSize;
        this.map = new HashMap<>();
    }

    public boolean isBot(int timestamp, String ip) {
        map.putIfAbsent(ip, new LinkedList<>());
        Queue<Integer> requests = map.get(ip);

        int windowStart = timestamp - windowSize + 1;
        while (!requests.isEmpty() && requests.peek() < windowStart) {
            requests.poll();
        }

        requests.offer(timestamp);
        return requests.size() > threshold;
    }
}
