import java.util.*;
import java.math.*;

class Solution {
    public List<Integer> distinctGoodnessValues(List<Integer> arr) {
        int[] dp = new int[1024];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = -1;
        Set<Integer> allGoodness = new HashSet<>();
        allGoodness.add(0);
        
        for (int x : arr) {
            for (int g = 0; g < 1024; g++) {
                if (dp[g] < x) {
                    int newGoodness = g | x;
                    dp[newGoodness] = Math.min(dp[newGoodness], x);
                    allGoodness.add(newGoodness);
                }
            }
        }
        
        List<Integer> result = new ArrayList<>(allGoodness);
        Collections.sort(result);
        return result;
    }
}
