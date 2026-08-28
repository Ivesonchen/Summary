import java.util.*;

class Solution {
    public int[] checkPrefixPermutation(int[] p) {
        int n = p.length;

        // pos[v] = index of value v in p
        int[] pos = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pos[p[i]] = i;
        }

        int[] result = new int[n];
        int minPos = Integer.MAX_VALUE;
        int maxPos = Integer.MIN_VALUE;

        for (int k = 1; k <= n; k++) {
            minPos = Math.min(minPos, pos[k]);
            maxPos = Math.max(maxPos, pos[k]);
            // values {1..k} form a contiguous block iff their index span equals k
            result[k - 1] = (maxPos - minPos + 1 == k) ? 1 : 0;
        }

        return result;
    }
}
