import java.util.*;
import java.math.*;

class Solution {
    public int getMaximumPoints(int[] sprintDays, int k) {
        int totalDays = 0;
        for (int days : sprintDays) {
            totalDays += days;
        }

        // Create an array to store points for each day across all sprints
        int[] points = new int[totalDays];
        int index = 0;

        // Populate the points array based on the days array
        for (int sprintPoints : sprintDays) {
            for (int i = 1; i <= sprintPoints; i++) {
                points[index++] = i;
            }
        }

        // Find the maximum sum of k consecutive days
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += points[i % totalDays];
        }

        int maxSum = currentSum;

        // Use sliding window to find the maximum sum
        for (int i = k; i < totalDays * 2 - 1; i++) {
            currentSum += points[i % totalDays] - points[(i - k) % totalDays];
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

}
