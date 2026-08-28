import java.util.*;
import java.math.*;

class Solution {
    public int getMaxEdgeSum(int[][] edge, int n) {
        int[] degree = new int[n];
        
        // Compute degrees.
        for(int[] ele : edge) {
            int from = ele[0];
            int to = ele[1];
            degree[from] += 1;
            degree[to] += 1;
        }
        
        // Sort degrees in ascending order.
        Arrays.sort(degree);
        
        int sum = 0;
        for (int i = 0; i < n; i++) {
            int sortedDegree = degree[n - 1 - i]; // descending access
            int label = n - i;
            sum += sortedDegree * label;
        }
        
        return sum;
     }
}
