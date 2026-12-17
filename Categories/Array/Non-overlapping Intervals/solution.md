# Non-overlapping Intervals

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

Given an array of intervals, return the minimum number of intervals you need to remove to make the rest non-overlapping.

```text
Example: intervals = [[1,2],[2,3],[3,4],[1,3]] -> 1  (remove [1,3])
```

## 推荐算法

**优先保留结束最早的区间，统计被跳过的区间数**

删除最少等价于保留最多。把任一最优方案中的第一个区间换成结束最早的可选区间，后面的区间仍然放得下。因此每次都可以选结束最早且与已选部分不冲突的一段，端点相接也能保留。

时间 O(n log n)，排序外层数组副本需要 O(n) 额外空间，扫描本身只用 O(1) 空间。

## 伪代码

```text
将区间副本按结束时间升序排列
上次保留的终点 ← 最小整数，删除数 ← 0
依次查看每个区间：
    如果起点早于上次保留的终点，删除数加一
    否则保留该区间，并记下它的终点
返回删除数
```

## Solution

```java
import java.util.*;

class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int[][] sorted = intervals.clone();
        Arrays.sort(sorted, Comparator.comparingInt(a -> a[1]));
        int end = Integer.MIN_VALUE, removed = 0;
        for (int[] interval : sorted) {
            if (interval[0] < end) removed++;
            else end = interval[1];
        }
        return removed;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：经典贪心 —— 按"结束时间"升序排序，而不是开始时间。 直觉：结束得越早，留给后面的空间越多，所以每次都保留结束最早的那个区间。 扫描时维护 lastKeptEnd；若当前区间的 start >= lastKeptEnd，说明不冲突，保留并更新； 否则说明重叠，删掉当前这个（因为它结束得更晚，保留它只会更亏）。 这就是"活动选择问题"，交换论证可以证明贪心最优。

Time  O(n log n) - dominated by the sort. Space O(1) besides the sort.

### 原始代码（仅供对照）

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
