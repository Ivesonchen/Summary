import java.util.*;
import java.math.*;

class Solution {
    private Map<Integer, Integer> memo;
    
    public Solution() {
        this.memo = new HashMap<>();
        this.memo.put(1, 0);
    }
    
    public int collatzSteps(int n) {
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        
        int originalN = n;
        int steps = 0;
        List<Integer> path = new ArrayList<>();  // Track the path for memoization
        
        // Follow the sequence until we hit a memoized value
        while (!memo.containsKey(n)) {
            path.add(n);
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = 3 * n + 1;
            }
            steps += 1;
        }
        
        // Now n is in memo, get its steps
        int remainingSteps = memo.get(n);
        
        // Memoize all values in the path
        for (int i = path.size() - 1; i >= 0; i--) {
            remainingSteps += 1;
            memo.put(path.get(i), remainingSteps);
        }
        
        return memo.get(originalN);
    }
}
