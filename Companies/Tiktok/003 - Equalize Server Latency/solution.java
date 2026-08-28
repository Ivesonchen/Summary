import java.util.*;
import java.math.*;

class Solution {
    private static long totalExtra;

    public int minAdditionalLatency(int n, int[] latency) {
        totalExtra = 0;
        dfs(0, n, latency);
        return (int) totalExtra;
    }

    private int dfs(int i, int n, int[] latency) {
        if (i >= n) {
            return 0;
        }
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // Compute the max path latency in left subtree (including the edge to left child)
        int leftMax = 0;
        if (left < n) {
            leftMax = dfs(left, n, latency) + latency[left - 1];
        }

        // Compute the max path latency in right subtree (including the edge to right child)
        int rightMax = 0;
        if (right < n) {
            rightMax = dfs(right, n, latency) + latency[right - 1];
        }

        totalExtra += Math.abs(leftMax - rightMax);

        return Math.max(leftMax, rightMax);
    }
}
