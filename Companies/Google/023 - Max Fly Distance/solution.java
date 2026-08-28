public class Solution {

  public int maxFlyDistance(int[] arr, int k) {
    int n = arr.length;
    int[][] dp = new int[n + 1][k + 1];

    // dp[i][e]: max distance on day i with e energy
    for (int day = 0; day < n; day++) {
      for (int energy = 0; energy <= k; energy++) {
        // Case 1: Rest
        int restEnergy = Math.min(k, energy + 1);
        dp[day + 1][restEnergy] = Math.max(dp[day + 1][restEnergy], dp[day][energy]);

        // Case 2: Fly
        if (energy > 0) {
          int flyEnergy = energy - 1;
          dp[day + 1][flyEnergy] = Math.max(dp[day + 1][flyEnergy], dp[day][energy] + arr[day]);
        }
      }
    }

    // Get max distance on final day across all energy levels
    int max = 0;
    for (int e = 0; e <= k; e++) {
      max = Math.max(max, dp[n][e]);
    }

    return max;
  }
}
