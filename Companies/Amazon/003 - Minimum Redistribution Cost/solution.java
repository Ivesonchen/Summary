class Solution {
    public int minimumRedistributionCost(int[] products) {
        int n = products.length;
        int total = 0;
        for (int p : products) {
            total += p;
        }
        int avg = total / n;

        int[] diff = new int[n];
        for (int i = 0; i < n; i++) {
            diff[i] = products[i] - avg;
        }

        // Try both directions, using reversed diff array for counterclockwise
        return Math.min(directedCost(diff), directedCost(reverse(diff)));
    }

    private int directedCost(int[] diff) {
        int n = diff.length;
        int prefixSum = 0;
        int totalPrefix = 0;
        // prefix always ends at 0 (sum of diffs = 0), so minimum prefix is always <= 0
        int minPrefix = 0;

        for (int i = 0; i < n; i++) {
            prefixSum += diff[i];
            totalPrefix += prefixSum;
            if (prefixSum < minPrefix) {
                minPrefix = prefixSum;
            }
        }

        // Shift the circular cut to the optimal point so all edge carries are non-negative
        return totalPrefix - n * minPrefix;
    }

    private int[] reverse(int[] arr) {
        int n = arr.length;
        int[] rev = new int[n];
        for (int i = 0; i < n; i++) {
            rev[i] = arr[n - 1 - i];
        }
        return rev;
    }
}
