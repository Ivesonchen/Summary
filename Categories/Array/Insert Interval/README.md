# Insert Interval

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

You are given an array of non-overlapping intervals sorted by start time, and
a new interval. Insert the new interval so the result is still sorted and
non-overlapping (merging where necessary).

Example: intervals = [[1,3],[6,9]], newInterval = [2,5] -> [[1,5],[6,9]]

思路：输入已经有序，所以只需要一次线性扫描，分成三段处理：
  1. 完全在新区间左边的（end < newStart）直接照抄；
  2. 与新区间重叠的，不断把新区间的边界扩张成两者的并集；
  3. 剩下完全在右边的照抄。
因为原区间彼此不重叠，重叠的那些一定是连续的一段，所以三段划分是干净的。

Time  O(n)
Space O(n) for the output.

## Solution

```java
public class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> merged = new ArrayList<>();
        int index = 0;
        int intervalCount = intervals.length;

        while (index < intervalCount && intervals[index][1] < newInterval[0]) {
            merged.add(intervals[index]);
            index++;
        }

        int mergedStart = newInterval[0];
        int mergedEnd = newInterval[1];
        while (index < intervalCount && intervals[index][0] <= mergedEnd) {
            mergedStart = Math.min(mergedStart, intervals[index][0]);
            mergedEnd = Math.max(mergedEnd, intervals[index][1]);
            index++;
        }
        merged.add(new int[] { mergedStart, mergedEnd });

        while (index < intervalCount) {
            merged.add(intervals[index]);
            index++;
        }

        return merged.toArray(new int[merged.size()][]);
    }
}
```
