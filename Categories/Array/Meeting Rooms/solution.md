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

思路：按开始时间排序后，冲突只可能发生在相邻两个会议之间 —— 如果后一个会议的开始时间早于前一个的结束时间，就一定冲突。 所以排完序扫一遍相邻对即可，不需要两两比较。

Time  O(n log n) Space O(1) besides the sort.

## Solution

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
