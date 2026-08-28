import java.util.*;
import java.math.*;

class Solution {
    public int minLongestDailyHike(int k, int[] t) {
        int left = 0;
        int right = t[t.length - 1] - t[0];
        
        while (left < right) {
            int mid = left + (right - left) / 2;
            
            if (canCompleteWithMaxDistance(mid, k, t)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        
        return left;
    }
    
    private boolean canCompleteWithMaxDistance(int maxDistance, int k, int[] t) {
        int stopsNeeded = 0;
        int currentPosition = t[0];
        
        for (int i = 1; i < t.length; i++) {
            if (t[i] - currentPosition > maxDistance) {
                // Need to make a stop at the previous location
                currentPosition = t[i - 1];
                stopsNeeded++;
                
                // If we're still at the same position, this max distance is impossible
                if (t[i] - currentPosition > maxDistance) {
                    return false;
                }
                
                // If we've used more than k stops, return false
                if (stopsNeeded > k) {
                    return false;
                }
                
                i--;
            }
        }
        
        return stopsNeeded <= k;
    }
}
