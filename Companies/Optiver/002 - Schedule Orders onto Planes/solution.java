import java.util.*;
import java.math.*;

class CargoScheduler {
    private List<List<Integer>> planes;
    private List<Integer> departTimes;
    
    public CargoScheduler(List<List<Integer>> planes) {
        this.planes = new ArrayList<>();
        for (List<Integer> p : planes) {
            this.planes.add(new ArrayList<>(p));
        }
        this.planes.sort((a, b) -> Integer.compare(a.get(0), b.get(0)));
        this.departTimes = new ArrayList<>();
        for (List<Integer> p : this.planes) {
            this.departTimes.add(p.get(0));
        }
    }

    public boolean processOrder(List<Integer> order) {
        if (order.size() <= 1) {
            return true;
        }
        int shipTime = order.get(0);

        // Find first plane with departTime > shipTime
        int startIdx = binarySearch(this.departTimes, shipTime);
        if (startIdx >= this.planes.size()) {
            return false;
        }

        // Track changes for rollback
        Map<Integer, Integer> touchedIndices = new HashMap<>();
        for (int i = 1; i < order.size(); i++) {
            int size = order.get(i);
            boolean assigned = false;
            for (int j = startIdx; j < this.planes.size(); j++) {
                if (this.planes.get(j).get(1) >= size) {
                    this.planes.get(j).set(1, this.planes.get(j).get(1) - size);
                    touchedIndices.put(j, touchedIndices.getOrDefault(j, 0) + size);
                    assigned = true;
                    break;
                }
            }
            
            if (!assigned) {
                for (Map.Entry<Integer, Integer> entry : touchedIndices.entrySet()) {
                    int idx = entry.getKey();
                    int used = entry.getValue();
                    this.planes.get(idx).set(1, this.planes.get(idx).get(1) + used);
                }
                return false;
            }
        }
                
        return true;
    }
    
    private int binarySearch(List<Integer> arr, int target) {
        int left = 0, right = arr.size();
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
