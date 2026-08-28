import java.util.*;
import java.math.*;

class Solution {
    public int findBusiestCenter(int[] centerCapacity, String[] dailyLog) {
        int n = centerCapacity.length;
        int[] currentLoad = new int[n];
        int[] totalHandled = new int[n];
        boolean[] closed = new boolean[n];
        int pointer = 0;

        for (String entry : dailyLog) {
            if (entry.startsWith("CLOSURE")) {
                int idx = Integer.parseInt(entry.split(" ")[1]);
                closed[idx] = true;
            } else {
                // Assign PACKAGE to the next available center
                int assigned = assignPackage(n, currentLoad, centerCapacity, closed, pointer);

                if (assigned == -1) {
                    // Reset: all non-closed centers are full
                    for (int i = 0; i < n; i++) {
                        if (!closed[i]) {
                            currentLoad[i] = 0;
                        }
                    }
                    pointer = 0;
                    assigned = assignPackage(n, currentLoad, centerCapacity, closed, pointer);
                }

                totalHandled[assigned] = totalHandled[assigned] + 1;
                currentLoad[assigned] = currentLoad[assigned] + 1;
                // Advance pointer past the assigned center
                pointer = (assigned + 1) % n;
            }
        }

        // Find center with max total, return largest index on tie
        int maxHandled = 0;
        int result = 0;
        for (int i = 0; i < n; i++) {
            if (totalHandled[i] >= maxHandled) {
                maxHandled = totalHandled[i];
                result = i;
            }
        }

        return result;
    }

    private int assignPackage(int n, int[] currentLoad, int[] centerCapacity, boolean[] closed, int startPointer) {
        for (int step = 0; step < n; step++) {
            int idx = (startPointer + step) % n;
            if (!closed[idx] && currentLoad[idx] < centerCapacity[idx]) {
                return idx;
            }
        }
        return -1;
    }

}
