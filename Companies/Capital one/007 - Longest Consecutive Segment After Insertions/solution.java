import java.util.*;
import java.math.*;

class Solution {
    public int[] longestConsecutiveSegmentAfterInsertions(int[] queries) {
        int n = queries.length;
        int[] result = new int[n];
        Map<Integer, Integer> segLen = new HashMap<>();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            int pos = queries[i];

            // get lengths of adjacent segments
            int left = segLen.getOrDefault(pos - 1, 0);
            int right = segLen.getOrDefault(pos + 1, 0);
            int total = left + 1 + right;

            // update boundary endpoints of the merged segment
            segLen.put(pos - left, total);
            segLen.put(pos + right, total);
            segLen.put(pos, total);

            maxLen = Math.max(maxLen, total);
            result[i] = maxLen;
        }

        return result;
    }
}
