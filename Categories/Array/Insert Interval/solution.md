# Insert Interval

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

You are given an array of non-overlapping intervals sorted by start time, and
a new interval. Insert the new interval so the result is still sorted and
non-overlapping (merging where necessary).

Example: intervals = [[1,3],[6,9]], newInterval = [2,5] -> [[1,5],[6,9]]

## 推荐算法

**利用已有顺序，先复制左段，再合并相交段，最后接上右段**

原区间已有序且彼此不相交，能与新区间合并的只会是连续的一段。合并时不断扩大右端点，让跨越多个旧区间的插入也能一次完成。端点相同算相交，不能提前跳过。

时间 O(n)，结果和收集结果用的列表共占 O(n) 空间。只需一次扫描，不必重新排序。

## 伪代码

```text
左、右 ← 新区间的两个端点，结果 ← 空列表
从头复制右端点严格小于左的旧区间
当还有旧区间且其左端点不大于右时：
    将左扩展到两个起点中较早的一个
    将右扩展到两个终点中较晚的一个，读下一个区间
把合并后的 [左, 右] 追加到结果
按原顺序复制剩下的区间
将结果转成二维数组并返回
```

## Solution

```java
import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int left = newInterval[0], right = newInterval[1];
        List<int[]> result = new ArrayList<>();
        int i = 0;
        while (i < intervals.length && intervals[i][1] < left) {
            result.add(intervals[i++].clone());
        }
        while (i < intervals.length && intervals[i][0] <= right) {
            left = Math.min(left, intervals[i][0]);
            right = Math.max(right, intervals[i][1]);
            i++;
        }
        result.add(new int[] {left, right});
        while (i < intervals.length) result.add(intervals[i++].clone());
        return result.toArray(int[][]::new);
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：输入已经有序，所以只需要一次线性扫描，分成三段处理：
  1. 完全在新区间左边的（end < newStart）直接照抄；
  2. 与新区间重叠的，不断把新区间的边界扩张成两者的并集；
  3. 剩下完全在右边的照抄。
因为原区间彼此不重叠，重叠的那些一定是连续的一段，所以三段划分是干净的。

Time  O(n)
Space O(n) for the output.

### 原始代码（仅供对照）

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
