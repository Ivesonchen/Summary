import java.util.*;
import java.math.*;

class Solution {
    public int countTargetSequences(int initial, int target, int m) {
        int minDistance = Math.abs(target - initial);
        if (minDistance > m) {
            return 0;
        }
        
        // Maximum possible shares: start + all operations as buys
        int maxShares = initial + m;
        int[] prev = new int[maxShares + 1];
        prev[initial] = 1;
        int count = 0;
        
        for (int ops = 1; ops <= m; ops++) {
            int[] curr = new int[maxShares + 1];
            for (int shares = 0; shares <= maxShares; shares++) {
                if (prev[shares] == 0) {
                    continue;
                }
                int ways = prev[shares];
                // Buy operation
                if (shares + 1 <= maxShares) {
                    curr[shares + 1] += ways;
                }
                // Sell operation
                if (shares > 0) {
                    curr[shares - 1] += ways;
                }
            }
            prev = curr;
            count += prev[target];
        }
        if (initial == target) {
            count += 1;
        }
        return count;
    }
}
