import java.util.*;

class ALSWrapper {
    private final Deque<Integer> timestamps = new ArrayDeque<>();
    private final Map<Integer, Double> luxMap = new HashMap<>();
    private double latestLux = -1.0;
    private int latestTimestamp = 0;
    private boolean hasValid = false;

    public synchronized void record(int status, double lux, int timestamp) {
        if (status != 1) {
            return;
        }

        int cutoff = timestamp - 600;
        while (!timestamps.isEmpty() && timestamps.peekFirst() < cutoff) {
            luxMap.remove(timestamps.pollFirst());
        }

        timestamps.offerLast(timestamp);
        luxMap.put(timestamp, lux);

        latestLux = lux;
        latestTimestamp = timestamp;
        hasValid = true;
    }

    public synchronized double getLatestLux() {
        return latestLux;
    }

    public synchronized double getLuxAt(int timestamp) {
        if (!hasValid) {
            return -2.0;
        }

        if (timestamp > latestTimestamp) {
            return -2.0;
        }

        Double lux = luxMap.get(timestamp);
        return lux == null ? -1.0 : lux;
    }
}
