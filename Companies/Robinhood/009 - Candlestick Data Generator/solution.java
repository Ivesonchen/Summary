import java.util.*;
import java.math.*;

class Solution {
    public List<List<Integer>> getCandlesticks(List<List<Integer>> timedPrices) {
        // Sort timedPrices by the time value (first element)
        Collections.sort(timedPrices, new Comparator<List<Integer>>() {
            public int compare(List<Integer> a, List<Integer> b) {
                return Integer.compare(a.get(0), b.get(0));
            }
        });

        // Group by floor(time/10)*10 and track max, min, open, close
        Map<Integer, List<Integer>> groups = new HashMap<>();
        for (List<Integer> pricePoint : timedPrices) {
            int t = pricePoint.get(0);
            int p = pricePoint.get(1);
            int key = (t / 10) * 10;
            if (!groups.containsKey(key)) {
                List<Integer> candlestick = new ArrayList<>();
                candlestick.add(p); // max
                candlestick.add(p); // min
                candlestick.add(p); // open
                candlestick.add(p); // close
                groups.put(key, candlestick);
            } else {
                List<Integer> candlestick = groups.get(key);
                if (p > candlestick.get(0)) {
                    candlestick.set(0, p);
                }
                if (p < candlestick.get(1)) {
                    candlestick.set(1, p);
                }
                candlestick.set(3, p);
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> sortedKeys = new ArrayList<>(groups.keySet());
        Collections.sort(sortedKeys);
        Integer prevKey = null;

        for (Integer key : sortedKeys) {
            if (prevKey != null && key != prevKey + 10) {
                // Fill in missing intervals with previous closing price
                int fillTime = prevKey + 10;
                while (fillTime < key) {
                    int lastPrice = groups.get(prevKey).get(3);
                    List<Integer> fillCandlestick = new ArrayList<>();
                    fillCandlestick.add(fillTime);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    fillCandlestick.add(lastPrice);
                    result.add(fillCandlestick);
                    fillTime += 10;
                }
            }
            // Append actual candlestick data
            List<Integer> candlData = groups.get(key);
            List<Integer> candlestick = new ArrayList<>();
            candlestick.add(key);
            candlestick.add(candlData.get(0));
            candlestick.add(candlData.get(1));
            candlestick.add(candlData.get(2));
            candlestick.add(candlData.get(3));
            result.add(candlestick);
            prevKey = key;
        }

        return result;
    }
}
