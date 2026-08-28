import java.util.HashSet;
import java.util.Set;

class Solution {
    public int prison(int n, int m, int[] h, int[] v) {
        int maxRowGap = maxGap(n, h);
        int maxColGap = maxGap(m, v);

        return maxRowGap * maxColGap;
    }

    private int maxGap(int total, int[] removed) {
        Set<Integer> removedSet = new HashSet<>();
        for (int bar : removed) {
            removedSet.add(bar);
        }

        // Consecutive removed bars of length k create a gap of span (k + 1).
        int maxGap = 0;
        int currentGap = 0;
        for (int i = 1; i <= total; i++) {
            if (removedSet.contains(i)) {
                currentGap++;
                if (currentGap > maxGap) {
                    maxGap = currentGap;
                }
            } else {
                currentGap = 0;
            }
        }

        return maxGap + 1;
    }
}
