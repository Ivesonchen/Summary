# Maximum Interval Overlap Count

| Field | Value |
| --- | --- |
| Company | Netflix |
| Difficulty | MEDIUM |
| Topics | ARRAY |
| Interview stage | SCREENING |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/netflix/coding-questions/68eda9b25abdefad4f6693bd/practice?questionId=68eda9cd5abdefad4f6693be |

## Problem

*(This question is a variation of the LeetCode question [253. Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are given a list of **closed intervals** on the number line, where each interval is represented as a pair `[start, end]` and includes both endpoints. Two intervals **overlap at a point** if that point lies in both intervals.

Determine the **maximum** number of intervals that overlap at **any single point** on the number line.

**Constraints:**

* 1 ≤ `intervals.length` ≤ `$$10^5$$`
* `$$-10^9$$` ≤ `intervals[i][0]` ≤ `intervals[i][1]` ≤ `$$10^9$$`

**Example 1:**
> **Input:** intervals = [[1, 3], [2, 5], [4, 6]]
> **Output:** 2
> **Explanation:** At point 2, the first two intervals [1, 3] and [2, 5] overlap. At point 4, the last two intervals [2, 5] and [4, 6] overlap. And no single point is covered by all three intervals.

**Example 2:**
> **Input:** intervals = [[1, 2], [3, 4], [5, 6]]
> **Output:** 1

**Example 3:**
> **Input:** intervals = [[1, 10], [2, 5], [3, 7], [8, 9]]
> **Output:** 3

## 推荐算法

**分开排序起点和终点，用扫描线统计同时覆盖数**

只需要知道走到某个位置时有几个区间还在覆盖，不需要还原具体是哪几个区间。这里是闭区间，起点与终点相遇时必须先算开始、后算结束，才能把公共端点计入峰值。

设区间数为 n。排序时间 O(n log n)，扫描时间 O(n)，额外空间 O(n)。

## 伪代码

```text
分别收集所有起点和所有终点，各自从小到大排列
两列各放一个游标，当前重叠数和最高值从 0 开始
反复取出更早的事件，同一时刻优先取起点
    遇到起点，当前数量加一并更新最高值
    遇到终点，当前数量减一
处理完所有端点后返回最高值
```

## Solution

```java
import java.util.*;

class Solution {
    public int maxOverlap(int[][] intervals) {
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int count = 0;
        int maxCount = 0;
        int i = 0, j = 0;

        while (i < n || j < n) {
            if (i < n && (j == n || starts[i] <= ends[j])) {
                // Process start
                count++;
                maxCount = Math.max(maxCount, count);
                i++;
            } else {
                // Process end
                count--;
                j++;
            }
        }

        return maxCount;
    }
}
```

## Signature

```java
public int maxOverlap(int[][] intervals)
```

## Test cases

**Case 1**

```
Input:    intervals = [[1, 3], [2, 5], [4, 6]]
Expected: 2
```

**Case 2**

```
Input:    intervals = [[1, 2], [3, 4], [5, 6]]
Expected: 1
```

**Case 3**

```
Input:    intervals = [[1, 10], [2, 5], [3, 7], [8, 9]]
Expected: 3
```

**Case 4**

```
Input:    intervals = [[1, 10], [5, 15], [10, 20], [15, 25]]
Expected: 3
```

**Case 5**

```
Input:    intervals = [[5, 5], [5, 5], [5, 5]]
Expected: 3
```

**Case 6**

```
Input:    intervals = [[100, 200]]
Expected: 1
```

**Case 7**

```
Input:    intervals = [[1, 1000], [2, 900], [3, 800], [4, 700]]
Expected: 4
```

**Case 8**

```
Input:    intervals = [[1, 2], [1, 3], [1, 4], [1, 5]]
Expected: 4
```

**Case 9**

```
Input:    intervals = [[8, 9], [2, 4], [6, 7], [1, 5]]
Expected: 2
```
