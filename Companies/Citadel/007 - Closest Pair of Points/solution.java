import java.util.*;
import java.math.*;

class Solution {
    public double closestPair(List<List<Integer>> points) {
        // Sort points by x-coordinate (primary) and y-coordinate (secondary)
        List<List<Integer>> px = new ArrayList<>(points);
        px.sort((p1, p2) -> {
            int cmp = Integer.compare(p1.get(0), p2.get(0));
            return cmp != 0 ? cmp : Integer.compare(p1.get(1), p2.get(1));
        });
        
        // Sort points by y-coordinate (primary) and x-coordinate (secondary)
        List<List<Integer>> py = new ArrayList<>(points);
        py.sort((p1, p2) -> {
            int cmp = Integer.compare(p1.get(1), p2.get(1));
            return cmp != 0 ? cmp : Integer.compare(p1.get(0), p2.get(0));
        });
        
        return divideAndConquer(px, py);
    }
    
    private double distance(List<Integer> p1, List<Integer> p2) {
        return Math.sqrt(Math.pow(p1.get(0) - p2.get(0), 2) + Math.pow(p1.get(1) - p2.get(1), 2));
    }
    
    private double closestInStrip(List<List<Integer>> strip, double minDist) {
        // Strip is already sorted by y-coordinate
        for (int i = 0; i < strip.size(); i++) {
            int j = i + 1;
            while (j < strip.size() && (strip.get(j).get(1) - strip.get(i).get(1)) < minDist) {
                minDist = Math.min(minDist, distance(strip.get(i), strip.get(j)));
                j++;
            }
        }
        return minDist;
    }
    
    private double divideAndConquer(List<List<Integer>> px, List<List<Integer>> py) {
        int n = px.size();
        
        // Base case
        if (n <= 3) {
            double minDist = Double.POSITIVE_INFINITY;
            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j < n; j++) {
                    minDist = Math.min(minDist, distance(px.get(i), px.get(j)));
                }
            }
            return minDist;
        }
        
        // Divide
        int mid = n / 2;
        List<Integer> midPoint = px.get(mid);
        
        // Split py maintaining y-sorted order
        List<List<Integer>> pyl = new ArrayList<>();
        List<List<Integer>> pyr = new ArrayList<>();
        for (List<Integer> point : py) {
            if (point.get(0) < midPoint.get(0) || (point.get(0).equals(midPoint.get(0)) && point.get(1) <= midPoint.get(1))) {
                pyl.add(point);
            } else {
                pyr.add(point);
            }
        }
        
        // Conquer
        double dl = divideAndConquer(px.subList(0, mid), pyl);
        double dr = divideAndConquer(px.subList(mid, px.size()), pyr);
        
        // Combine
        double minDist = Math.min(dl, dr);
        
        // Build strip maintaining y-sorted order
        List<List<Integer>> strip = new ArrayList<>();
        for (List<Integer> point : py) {
            if (Math.abs(point.get(0) - midPoint.get(0)) < minDist) {
                strip.add(point);
            }
        }
        
        return closestInStrip(strip, minDist);
    }
}
