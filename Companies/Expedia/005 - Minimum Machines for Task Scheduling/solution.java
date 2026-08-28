import java.util.*;

class Solution {
    public int getMinMachines(int[] start, int[] end) {
        int n = start.length;

        int[] sortedStart = start.clone();
        int[] sortedEnd = end.clone();
        Arrays.sort(sortedStart);
        Arrays.sort(sortedEnd);

        int i = 0;
        int j = 0;
        int current = 0;
        int max = 0;

        while (i < n) {
            // Inclusive intervals: a task starting at time t conflicts with a task ending at time t.
            if (sortedStart[i] <= sortedEnd[j]) {
                current = current + 1;
                if (current > max) {
                    max = current;
                }
                i = i + 1;
            } else {
                current = current - 1;
                j = j + 1;
            }
        }

        return max;
    }
}
