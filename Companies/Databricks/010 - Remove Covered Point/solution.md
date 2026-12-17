# Remove Covered Point

| Field | Value |
| --- | --- |
| Company | Databricks |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/databricks/coding-questions/684db91acab8e9bb7ea93b44/practice?questionId=684dee4b5e4cf21833c0611f |

## Problem

You are given a list of non-overlapping intervals, where each interval `[start, end]` represents a range of integers from `start` (inclusive) to `end` (exclusive). For example, the interval [10, 13] covers the integers 10, 11, and 12. These intervals collectively cover a sequence of integer points.

You are also given an integer `idx`, which refers to the index (0-based) of a point you need to remove, in the **flattened sequence** of all covered integers ordered according to the input intervals.

Removing a single point may:

* Eliminate an interval if it contains only that point.
* Shrink an interval by adjusting its boundary.
* Split an interval into two non-overlapping parts.

Return the updated list of intervals representing the remaining points after you remove the integer at position `idx` from this sequence, and your result should preserve the original order for any intervals that are unchanged or partially modified.

**Constraints:**

* 1 ≤ `intervals.length` ≤ 10⁴
* 0 ≤ `intervals[i][0]` < `intervals[i][1]` ≤ 10⁹

**Example 1:**

> **Input:** intervals = [[10, 12], [13, 16], [4, 8]], idx = 3
> **Output:** [[10, 12], [13, 14], [15, 16], [4, 8]]
> **Explanation:** The covered points are \[10, 11, 13, 14, 15, 4, 5, 6, 7]. Point 14 (at index 3) will be removed. After removal, the covered points become \[10, 11, 13, 15, 4, 5, 6, 7], resulting in the updated intervals: \[\[10, 12], \[13, 14], \[15, 16], \[4, 8]].

**Example 2:**

> **Input:** intervals = [[4, 8], [13, 16], [10, 12]], idx = 0
> **Output:** [[5, 8], [13, 16], [10, 12]]

**Example 3:**

> **Input:** intervals = [[2, 6], [8, 10], [15, 18]], idx = 3
> **Output:** [[2, 5], [8, 10], [15, 18]]

## 推荐算法

**按区间长度定位全局下标，只改命中的半开区间**

下标按输入给出的区间顺序计数，不按坐标重新排序。每个半开区间贡献终点减起点个整数，跳过整段后，剩下的偏移量加上区间起点就是要删的值。删掉一个值最多多出一个区间。

设区间数为 n。两轮扫描时间 O(n)，存放结果列表和数组的空间 O(n)，与覆盖的整数总数无关。

## 伪代码

```text
已跳过的点数置零，按输入顺序检查各区间
    若 idx 小于已跳过的点数加当前长度，记录本段和目标 x = 起点 + idx − 已跳过的点数
    否则累加本段长度，继续找
再按原顺序构造结果，未命中的区间照抄
    命中的区间 [s,e) 若只有一个点就整段删掉
    若 x 在首端或末端，就把起点加一或终点减一
    若 x 在内部，依次放入 [s,x) 和 [x + 1,e)
返回更新后的区间数组
```

## Solution

```java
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
```

## Signature

```java
public int[][] deleteCoveredPoint(int[][] intervals, int idx)
```

## Test cases

**Case 1**

```
Input:    intervals = [[10, 12], [13, 16], [4, 8]]
Input:    idx = 3
Expected: [[10, 12], [13, 14], [15, 16], [4, 8]]
```

**Case 2**

```
Input:    intervals = [[4, 8], [13, 16], [10, 12]]
Input:    idx = 0
Expected: [[5, 8], [13, 16], [10, 12]]
```

**Case 3**

```
Input:    intervals = [[2, 6], [8, 10], [15, 18]]
Input:    idx = 3
Expected: [[2, 5], [8, 10], [15, 18]]
```

**Case 4**

```
Input:    intervals = [[1, 5], [7, 9], [12, 15]]
Input:    idx = 8
Expected: [[1, 5], [7, 9], [12, 14]]
```

**Case 5**

```
Input:    intervals = [[1, 4], [5, 9], [10, 13]]
Input:    idx = 4
Expected: [[1, 4], [5, 6], [7, 9], [10, 13]]
```
