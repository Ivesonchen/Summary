import java.util.*;
import java.math.*;

class CreditSystem {
    private TreeMap<Integer, Integer> diffMap;
    private Map<Integer, Integer> subMap;

    public CreditSystem() {
        this.diffMap = new TreeMap<>();
        this.subMap = new HashMap<>();
    }

    public void grantCredit(String id, int amount, int startTime, int expirationTime) {
        diffAdd(startTime, amount);
        diffAdd(expirationTime, -amount);
    }

    public void subtract(int amount, int timestamp) {
        int current = subMap.get(timestamp) == null ? 0 : subMap.get(timestamp);
        subMap.put(timestamp, current + amount);
    }

    public int getBalance(int timestamp) {
        int grants = prefixSum(timestamp);
        int usageAtTime = subMap.getOrDefault(timestamp, 0);

        if (usageAtTime > grants) {
            return -1;
        }

        return grants - usageAtTime;

    }

    private void diffAdd(int time, int delta) {
        int current = diffMap.get(time) == null ? 0 : diffMap.get(time);
        diffMap.put(time, current + delta);
    }

    private int prefixSum(int time) {
        int sum = 0;

        // Sum all deltas at times <= time
        for (int t : diffMap.keySet()) {
            if (t <= time) {
                sum += diffMap.get(t);
            }
        }
        return sum;
    }
}
