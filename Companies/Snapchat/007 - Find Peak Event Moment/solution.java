import java.util.*;
import java.math.*;

class Solution {
    public int findPeakMoment(int[][] times) {
        List<int[]> events = new ArrayList<>();

        for (int[] time : times) {
            events.add(new int[] {time[0], 1}); // entry event
            events.add(new int[] {time[1], -1}); // exit event
        }

        // Sort by time; if same time, exits (-1) before entries (1)
        Collections.sort(events, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        int currentCount = 0;
        int maxCount = 0;
        int result = 0;

        for (int[] event : events) {
            currentCount += event[1];
            // Update result when we find a higher count
            if (currentCount > maxCount) {
                maxCount = currentCount;
                result = event[0];
            }
        }

        return result;
    }
}
