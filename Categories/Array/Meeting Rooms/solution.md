# Meeting Rooms

| Field | Value |
| --- | --- |
| Category | Array |

## Problem

```text
Given an array of meeting time intervals where intervals[i] = [start, end],
```

determine if a person could attend all meetings.

```text
Example: [[0,30],[5,10],[15,20]] -> false
         [[7,10],[2,4]]          -> true
```

## 推荐算法

**按开始时间排序，检查相邻两场会议能否衔接**

若每一场都在前一场结束时或之后开始，这些会议就能按顺序全部参加。反过来，遇到一次开始时间早于前场结束时间，已经足以判定无法兼顾。恰好首尾相接不算冲突。

时间 O(n log n)，额外空间 O(n)，用于复制并排序会议的引用。

## 伪代码

```text
复制会议列表，按开始时间从早到晚排序
从第二场起逐场检查：
    若本场开始时间 < 上一场结束时间，返回假
没有冲突，返回真
```

## Solution

```java
import java.util.*;

class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        int[][] meetings = intervals.clone();
        Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));
        for (int i = 1; i < meetings.length; i++) {
            if (meetings[i][0] < meetings[i - 1][1]) return false;
        }
        return true;
    }
}
```

## 原有笔记与解法

### 原始笔记

思路：按开始时间排序后，冲突只可能发生在相邻两个会议之间 —— 如果后一个会议的开始时间早于前一个的结束时间，就一定冲突。 所以排完序扫一遍相邻对即可，不需要两两比较。

Time  O(n log n) Space O(1) besides the sort.

### 原始代码（仅供对照）

```java
public class Solution {
    public boolean canAttendMeetings(int[][] intervals) {
        Arrays.sort(intervals, (left, right) -> Integer.compare(left[0], right[0]));

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < intervals[i - 1][1]) {
                return false;
            }
        }

        return true;
    }
}
```
