import java.util.*;
import java.math.*;

class Solution {
    public int[] countLatenciesInBuckets(int[] latencies, int numOfBuckets, int bucketWidth) {
        int[] result = new int[numOfBuckets];

        for (int val : latencies) {
            int idx = val / bucketWidth;
            if (idx >= numOfBuckets) {
                idx = numOfBuckets - 1;
            }
            result[idx]++;
        }

        return result;
    }
}
