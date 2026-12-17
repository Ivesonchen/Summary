# Design Meeting Scheduler

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE, BINARY_SEARCH |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/67881198e20f8f324213c29d/practice?questionId=678811c9e20f8f324213c29e |

## Problem

Design a meeting room scheduler for a predefined set of meeting rooms identified by their **unique** room IDs (e.g., ["roomA", "roomB", ...]).

Implement the `MeetingScheduler` class:

- `MeetingScheduler(List<String> roomList)` Initializes the scheduler system with the given list of room IDs.

- `String schedule(int start, int end)` Schedule a meeting in one of the available rooms between the `start` and `end` time.
  - If multiple rooms are available, assign the room with the **lexicographically smallest** room ID.
  - If no rooms are available for the specified time slot, return an empty string.

**Constraints:**
- The number of rooms will be between 1 and 10<sup>4</sup>.
- `start` and `end`  times are integers where 0 ≤ `start` < `end` ≤ 10<sup>9</sup>.
- The number of `schedule` calls will not exceed 10<sup>5</sup>.

**Example 1:**
> **Input:**
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule", "schedule", "schedule"]
[["roomB", "roomA", "roomC"], [1, 5], [1, 5], [2, 6], [2, 3], [5, 10], [8, 10]]
>
> **Output:**
> [null ,"roomA", "roomB", "roomC", "", "roomA", "roomB"]
>
> **Explanation:**
> - `MeetingScheduler scheduler = new MeetingScheduler(rooms)` // Initialize with rooms ["roomB", "roomA", "roomC"].
> - `scheduler.schedule(1, 5)` // Return "roomA", because "roomA" is available and alphabetically first.
> - `scheduler.schedule(1, 5)` // Return "roomB".
> - `scheduler.schedule(2, 6)` // Return "roomC".
> - `scheduler.schedule(2, 3)` // Return "", since no rooms are available.
> - `scheduler.schedule(5, 10)` // Return "roomA" as its previous meeting has ended, making it available again.
> - `scheduler.schedule(8, 10)`  // Return "roomB".

**Example 2:**
> **Input:**
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule"]
[["roomA"], [1, 5], [1, 5], [5, 10], [2, 6]]
**Output:**
[null, "roomA", "",  "roomA", ""]

**Example 3:**
> **Input:**
["MeetingScheduler", "schedule", "schedule", "schedule", "schedule", "schedule", "schedule"]
[["roomA", "roomB"], [1, 3], [2, 4], [3, 5], [1, 2], [4, 6], [8, 10]]
**Output:**
[null, "roomA", "roomB", "roomA", "roomB", "roomB", "roomA"]

## 推荐算法

**按房间名字典序试排，二分查找日程空档**

每间房的会议按时间排序且互不重叠，结束时间也随之递增。找到第一个结束时间晚于新会议开始的记录，只需核对插入位置的前后两场。按房间名从小到大试排，第一次成功就满足优先级。

有 r 间房、共 s 条日程，单房最多 k 条。建有序表时间 O(r log(r + 1))，单次排会最坏时间 O(r(log(r + 1) + log(k + 1)) + k)，其中 k 包括数组插入时的移动。总空间 O(r + s)。

## 伪代码

```text
把房间名存入有序表，为每间房建立空日程
收到会议 [start, end) 时，按房间名字典序逐间检查
    二分找到首个结束时间大于 start 的位置，找不到就取表尾
    若前一场结束晚于 start，或后一场开始早于 end，换下一间房
    否则在此处插入会议并返回房间名，首尾相接不冲突
所有房间都不合适就返回空字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class MeetingScheduler {
    private Map<String, List<int[]>> recordMap;

    public MeetingScheduler(List<String> roomList) {
        recordMap = new TreeMap<>(); // Use TreeMap to ensure rooms are sorted by alphabetical order
        for (String room : roomList) {
            recordMap.put(room, new ArrayList<>());
        }
    }

    public String schedule(int start, int end) {
        // Check each room in alphabetical order
        for (String room : recordMap.keySet()) {
            List<int[]> times = recordMap.get(room);

            // Use binary search to find the correct insertion point
            int insertPos = findInsertPosition(times, start, end);

            // Check if there is a conflict with the interval at insertPos-1
            if (insertPos > 0) {
                int[] prevInterval = times.get(insertPos - 1);
                if (prevInterval[1] > start) {
                    // conflict
                    continue;
                }
            }

            // Check if there is a conflict with the interval at insertPos
            if (insertPos < times.size()) {
                int[] nextInterval = times.get(insertPos);
                if (nextInterval[0] < end) {
                    // conflict
                    continue;
                }
            }

            // If no conflict, insert the new interval and return
            times.add(insertPos, new int[]{start, end});
            return room;
        }


        return ""; // No room is available
    }

    private int findInsertPosition(List<int[]> intervals, int start, int end) {
        int low = 0;
        int high = intervals.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int[] current = intervals.get(mid);

            // If the current interval starts after 'end', search left
            if (current[0] >= end) {
                high = mid - 1;
            }
            // If the current interval ends before 'start', search right
            else if (current[1] <= start) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }
        return low;
    }
}
```

## Signature

```java
public String schedule(int start, int end)
```

## Test cases

**Case 1**

```
# MeetingScheduler
Input:    arg0 = ["roomB", "roomA", "roomC"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomB"
# schedule
Input:    start = 2
Input:    end = 6
Expected: "roomC"
# schedule
Input:    start = 2
Input:    end = 3
Expected: ""
# schedule
Input:    start = 5
Input:    end = 10
Expected: "roomA"
# schedule
Input:    start = 8
Input:    end = 10
Expected: "roomB"
```

**Case 2**

```
# MeetingScheduler
Input:    arg0 = ["roomA"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 5
Expected: ""
# schedule
Input:    start = 5
Input:    end = 10
Expected: "roomA"
# schedule
Input:    start = 2
Input:    end = 6
Expected: ""
```

**Case 3**

```
# MeetingScheduler
Input:    arg0 = ["roomA", "roomB"]
Expected: null
# schedule
Input:    start = 1
Input:    end = 3
Expected: "roomA"
# schedule
Input:    start = 2
Input:    end = 4
Expected: "roomB"
# schedule
Input:    start = 3
Input:    end = 5
Expected: "roomA"
# schedule
Input:    start = 1
Input:    end = 2
Expected: "roomB"
# schedule
Input:    start = 4
Input:    end = 6
Expected: "roomB"
# schedule
Input:    start = 8
Input:    end = 10
Expected: "roomA"
```
