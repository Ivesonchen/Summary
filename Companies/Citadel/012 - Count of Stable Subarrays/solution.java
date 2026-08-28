import java.util.*;
import java.math.*;

class Solution {
    public int countStableSubarrays(List<Integer> capacity) {
        int n = capacity.size();
        if (n < 3) {
            return 0;
        }
        
        int count = 0;
        
        int[] prefixSum = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefixSum[i + 1] = prefixSum[i] + capacity.get(i);
        }
        
        for (int left = 0; left < n; left++) {
            for (int right = left + 2; right < n; right++) {
                // Check if endpoints are equal
                if (capacity.get(left).equals(capacity.get(right))) {
                    int interiorSum = prefixSum[right] - prefixSum[left + 1];
                    // Check if endpoint equals interior sum
                    if (capacity.get(left) == interiorSum) {
                        count++;
                    }
                }
            }
        }
        
        return count;
    }
}
