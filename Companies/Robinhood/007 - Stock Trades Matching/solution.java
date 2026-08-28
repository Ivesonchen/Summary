import java.util.*;
import java.math.*;

class Solution {
    public List<String> exactTradeMatch(List<String> house, List<String> street) {
        // Count occurrences of each trade in both lists.
        Map<String, Integer> houseCounter = new HashMap<>();
        Map<String, Integer> streetCounter = new HashMap<>();
        for (String trade : house) {
            houseCounter.put(trade, houseCounter.getOrDefault(trade, 0) + 1);
        }
        for (String trade : street) {
            streetCounter.put(trade, streetCounter.getOrDefault(trade, 0) + 1);
        }

        // For every trade present in both, remove the matching pairs.
        Set<String> commonTrades = new HashSet<>(houseCounter.keySet());
        commonTrades.retainAll(streetCounter.keySet());
        for (String trade : commonTrades) {
            int matches = Math.min(houseCounter.get(trade), streetCounter.get(trade));
            houseCounter.put(trade, houseCounter.get(trade) - matches);
            streetCounter.put(trade, streetCounter.get(trade) - matches);
            if (houseCounter.get(trade) == 0) {
                houseCounter.remove(trade);
            }
            if (streetCounter.get(trade) == 0) {
                streetCounter.remove(trade);
            }
        }

        // Combine the remaining unmatched trades.
        List<String> unmatched = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : houseCounter.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                unmatched.add(entry.getKey());
            }
        }
        for (Map.Entry<String, Integer> entry : streetCounter.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                unmatched.add(entry.getKey());
            }
        }
        Collections.sort(unmatched);
        return unmatched;
    }
}
