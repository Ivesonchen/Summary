import java.util.*;
import java.math.*;

class Solution {
    public List<Double> linearInterpolate(List<List<Integer>> points, List<Integer> queries) {
        Map<Integer, Integer> lowByX = new HashMap<>();
        Map<Integer, Integer> highByX = new HashMap<>();

        for (List<Integer> point : points) {
            int x = point.get(0);
            int y = point.get(1);
            if (!lowByX.containsKey(x)) {
                lowByX.put(x, y);
                highByX.put(x, y);
            } else {
                lowByX.put(x, Math.min(lowByX.get(x), y));
                highByX.put(x, Math.max(highByX.get(x), y));
            }
        }

        List<Integer> xs = new ArrayList<>(lowByX.keySet());
        Collections.sort(xs);
        List<Integer> lows = new ArrayList<>();
        List<Integer> highs = new ArrayList<>();
        for (int x : xs) {
            lows.add(lowByX.get(x));
            highs.add(highByX.get(x));
        }
        List<Double> result = new ArrayList<>();

        for (int query : queries) {
            int idx = Collections.binarySearch(xs, query);
            
            if (idx >= 0) {
                result.add((double) highs.get(idx));
            } else {
                idx = -(idx + 1);
                if (idx == 0) {
                    double value = interpolate(xs.get(0), lows.get(0), xs.get(1), lows.get(1), query);
                    result.add(value);
                } else if (idx == xs.size()) {
                    int last = xs.size() - 1;
                    double value = interpolate(
                        xs.get(last - 1),
                        highs.get(last - 1),
                        xs.get(last),
                        highs.get(last),
                        query
                    );
                    result.add(value);
                } else {
                    double value = interpolate(
                        xs.get(idx - 1),
                        highs.get(idx - 1),
                        xs.get(idx),
                        lows.get(idx),
                        query
                    );
                    result.add(value);
                }
            }
        }

        return result;
    }

    private double interpolate(int x1, int y1, int x2, int y2, int query) {
        return y1 + (double) (y2 - y1) * (query - x1) / (x2 - x1);
    }
}
