import java.util.*;

class ProductPrice {
    private final Map<Integer, Integer> timeToPrice = new HashMap<>();
    private final TreeMap<Integer, Integer> priceFreq = new TreeMap<>();

    private int latestTimestamp = Integer.MIN_VALUE;

    public ProductPrice() { }

    public void update(int timestamp, int price) {
        if (timeToPrice.containsKey(timestamp)) {        
            int old = timeToPrice.get(timestamp);
            int cnt = priceFreq.get(old) - 1;  

            if (cnt == 0) {
                priceFreq.remove(old);
            } else {
                priceFreq.put(old, cnt);
            }
        }

        timeToPrice.put(timestamp, price);
        priceFreq.put(price, priceFreq.getOrDefault(price, 0) + 1);

        if (timestamp > latestTimestamp) {
            latestTimestamp = timestamp;
        }
    }

    public int minimum() {
        return priceFreq.firstKey();
    }

    public int maximum() {
        return priceFreq.lastKey();
    }

    public int latest() {
        return timeToPrice.get(latestTimestamp);
    }
}
