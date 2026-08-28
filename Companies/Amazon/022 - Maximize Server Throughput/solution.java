import java.util.*;
import java.math.*;

class Solution {
        public int maximizeServerThroughput(int[] hostThroughput) {
        Arrays.sort(hostThroughput);
        int n = hostThroughput.length;
        int clusters = n / 3; // Maximum number of clusters we can form
        int totalThroughput = 0;
        
        // Start at the index for the first cluster's median from the end.
        // For each cluster, the median is located two positions from the end of the remaining list.
        int index = n - 2;
        for (int i = 0; i < clusters; i++) {
            totalThroughput += hostThroughput[index];
            // Move left by two indices to get the next cluster's median
            index -= 2;
        }
        
        return totalThroughput;
    }
}
