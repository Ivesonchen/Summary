import java.util.*;
import java.math.*;

class IntervalCounter {
    private final int[] starts;
    private final int[] ends;
    
    public IntervalCounter(int[][] intervals) {
        int n = intervals.length;
        starts = new int[n];
        ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);
    }

    public int query(int x) {
        return upperBound(starts, x) - lowerBound(ends, x);
    }

    private int upperBound(int[] a, int t) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] <= t)
                l = m + 1;
            else
                r = m;
        }
        return l;
    }

    private int lowerBound(int[] a, int t) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = l + (r - l) / 2;
            if (a[m] < t)
                l = m + 1;
            else
                r = m;
        }
        return l;
    }
}
