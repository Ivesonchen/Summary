import java.util.*;
import java.math.*;

class Solution {
    public int[][] deleteCoveredPoint(int[][] intervals, int idx) {
        // Locate which interval contains the idx-th point
        int count = 0;
        int targetIdx = -1, targetVal = -1;
        for (int i = 0; i < intervals.length; i++) {
            int start = intervals[i][0], end = intervals[i][1];
            int len = end - start;
            if (idx < count + len) {
                targetIdx = i;
                targetVal = start + (idx - count);
                break;
            }
            count += len;
        }

        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < intervals.length; i++) {
            int s = intervals[i][0], e = intervals[i][1];
            if (i != targetIdx) {
                res.add(new int[]{s, e});
            } else {
                // Removing targetVal from [s, e)
                if (s + 1 == e && s == targetVal) {
                    // whole interval vanishes (single point interval)
                } else if (targetVal == s) {
                    // shrink from left
                    res.add(new int[]{s + 1, e});
                } else if (targetVal == e - 1) {
                    // shrink from right (removing the last point in the interval)
                    res.add(new int[]{s, e - 1});
                } else {
                    // split into two intervals
                    res.add(new int[]{s, targetVal});
                    res.add(new int[]{targetVal + 1, e});
                }
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}
