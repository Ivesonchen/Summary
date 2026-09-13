# Non-overlapping Intervals

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array of intervals, return the minimum number of intervals you need to remove to make the rest non-overlapping.

```text
Example: intervals = [[1,2],[2,3],[3,4],[1,3]] -> 1  (remove [1,3])
```

思路：经典贪心 —— 按"结束时间"升序排序，而不是开始时间。 直觉：结束得越早，留给后面的空间越多，所以每次都保留结束最早的那个区间。 扫描时维护 lastKeptEnd；若当前区间的 start >= lastKeptEnd，说明不冲突，保留并更新； 否则说明重叠，删掉当前这个（因为它结束得更晚，保留它只会更亏）。 这就是"活动选择问题"，交换论证可以证明贪心最优。

Time  O(n log n) - dominated by the sort. Space O(1) besides the sort.

## Solution

```java
public class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) {
            return 0;
        }

        Arrays.sort(intervals, (left, right) -> Integer.compare(left[1], right[1]));

        int keptCount = 1;
        int lastKeptEnd = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] >= lastKeptEnd) {
                keptCount++;
                lastKeptEnd = intervals[i][1];
            }
        }

        return intervals.length - keptCount;
    }
}
```
