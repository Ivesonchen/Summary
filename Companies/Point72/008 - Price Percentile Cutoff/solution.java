import java.util.*;

class Solution {
    public int pricePercentile(String[] records) {
        Map<Integer, Integer> freq = new HashMap<>();
        int total = 0;

        for (String record : records) {
            String[] parts = record.split(",");
            int price = Integer.parseInt(parts[0]);
            int count = Integer.parseInt(parts[1]);

            freq.put(price, freq.getOrDefault(price, 0) + count);
            total += count;
        }

        int threshold = total - total / 5;

        List<Integer> prices = new ArrayList<>(freq.keySet());
        Collections.sort(prices);

        int cumulative = 0;

        for (int price : prices) {
            cumulative += freq.get(price);

            if (cumulative >= threshold) {
                return price;
            }
        }

        return prices.get(prices.size() - 1);
    }
}
