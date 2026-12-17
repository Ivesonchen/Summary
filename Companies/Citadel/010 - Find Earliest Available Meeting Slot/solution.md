# Find Earliest Available Meeting Slot

| Field | Value |
| --- | --- |
| Company | Citadel |
| Difficulty | MEDIUM |
| Topics | STRING, ARRAY |
| Interview stage | OA |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/citadel/coding-questions/68f5628e577eec16d6b9c92a/practice?questionId=68fd342247bea664c0bba313 |

## Problem

*(This question is a variation of the LeetCode question [759. Employee Free Time](https://leetcode.com/problems/employee-free-time/description/). If you haven't completed that question yet, it is recommended to solve it first.)*

You are building a meeting scheduler. You are given an array of strings, `events`, and an integer `k` representing a required meeting duration in minutes. Each string in `events` represents a person's busy schedule in the format `"<person_name> <action> <start_time> <end_time>"`.

Your goal is to find the **earliest** possible time slot of **at least** `k` minutes within a single day (from `"00:00"` to `"23:59"`) when all unique individuals are available. The busy period defined by `<start_time>` and `<end_time>` is inclusive.

Return the start time of this slot in `"HH:MM"` format. If no such time slot exists, return `""`.

**Constraints:**
- 1 ≤ `events.length` ≤ 1000
- 1 ≤ `k` ≤ 1440
- Time strings are valid and in the `"HH:MM"` format.
- For any given event, `start_time` will be less than or equal to `end_time`.

**Example 1:**
> **Input:** events = ["John Lunch 10:00 11:00", "Jane Work 12:00 13:00"], k = 30
> **Output:** "00:00"
> **Explanation:** John is busy from 10:00 to 11:00, and Jane is busy from 12:00 to 13:00. The earliest time slot where both are free for at least 30 minutes is at the start of the day.

**Example 2:**
> **Input:** events = ["A Task 00:00 08:59", "B Meeting 11:01 23:59"], k = 60
> **Output:** "09:00"

**Example 3:**
> **Input:** events = ["Peter OnCall 00:00 12:00", "Mary Standup 12:01 23:59"], k = 1
> **Output:** ""

## 推荐算法

**合并所有人的忙碌闭区间，从零点起找第一个足够长的空档**

只要有一人忙，这一分钟就不能用于会议。把所有人的忙碌时间合并即可，不用逐人求空闲交集。起止分钟都算忙，所以紧挨的两段之间没有空档，下一段空闲时间从结束分钟加 1 开始。

事件数 n，按每条记录解析为常数计，时间 O(n log(n + 1))，区间和排序占空间 O(n)。

## 伪代码

```text
把每个起止时刻换算成从 00:00 起的分钟数，按开始时间升序排序
若下一段开始不晚于当前结束加 1，就延长当前区间到两个结束时间的较大者
否则保存当前区间并开始新的一段，最后一段也要保存
若没有事件或第一段开始前有至少 k 分钟，返回 00:00
从早到晚检查相邻两段，若后段开始 − 前段结束 − 1 不小于 k
    把前段结束加 1 转成两位小时和两位分钟，立即返回
若 1439 减最后结束分钟不小于 k，返回最后结束的下一分钟
找不到合适空档则返回空字符串
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {

    int timeToMinutes(String timeStr) {
        String[] parts = timeStr.split(":");
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);
        return hours * 60 + minutes;
    }

    String minutesToTime(int minutes) {
        int hours = minutes / 60;
        int mins = minutes % 60;
        return String.format("%02d:%02d", hours, mins);
    }

    public String findEarliestSlot(String[] events, int k) {

        if (events == null || events.length == 0) {
            return k <= 1440 ? "00:00" : "-1";  // 1440 mins = 24 hours
        }

        // Extract and convert all busy intervals to minutes
        List<int[]> busyIntervals = new ArrayList<>();
        for (String event : events) {
            String[] parts = event.split("\\s+");
            int startTime = timeToMinutes(parts[2]);
            int endTime = timeToMinutes(parts[3]);
            busyIntervals.add(new int[]{startTime, endTime});
        }

        busyIntervals.sort(Comparator.comparingInt(a -> a[0]));

        // Merge overlapping or adjacent intervals
        List<int[]> mergedIntervals = new ArrayList<>();
        int currentStart = busyIntervals.get(0)[0];
        int currentEnd = busyIntervals.get(0)[1];
        for (int i = 1; i < busyIntervals.size(); i++) {
            int nextStart = busyIntervals.get(i)[0];
            int nextEnd = busyIntervals.get(i)[1];
            if (nextStart <= currentEnd + 1) {
                currentEnd = Math.max(currentEnd, nextEnd);
            } else {
                mergedIntervals.add(new int[]{currentStart, currentEnd});
                currentStart = nextStart;
                currentEnd = nextEnd;
            }
        }
        mergedIntervals.add(new int[]{currentStart, currentEnd});

        if (mergedIntervals.get(0)[0] >= k) {
            return "00:00";
        }

        // Check gaps between merged intervals
        for (int i = 1; i < mergedIntervals.size(); i++) {
            int prevEnd = mergedIntervals.get(i - 1)[1];
            currentStart = mergedIntervals.get(i)[0];
            int freeDuration = currentStart - prevEnd - 1;
            if (freeDuration >= k) {
                return minutesToTime(prevEnd + 1);
            }
        }

        // Check if there's enough time at the end of the day
        int lastEnd = mergedIntervals.get(mergedIntervals.size() - 1)[1];
        if (1439 - lastEnd >= k) {
            return minutesToTime(lastEnd + 1);
        }

        return "";
    }
}
```

## Signature

```java
public String findEarliestSlot(String[] events, int k)
```

## Test cases

**Case 1**

```
Input:    events = ["John Lunch 10:00 11:00", "Jane Work 12:00 13:00"]
Input:    k = 30
Expected: "00:00"
```

**Case 2**

```
Input:    events = ["A Task 00:00 08:59", "B Meeting 11:01 23:59"]
Input:    k = 60
Expected: "09:00"
```

**Case 3**

```
Input:    events = ["Peter OnCall 00:00 12:00", "Mary Standup 12:01 23:59"]
Input:    k = 1
Expected: ""
```

**Case 4**

```
Input:    events = ["A Task 08:00 09:00", "B Meeting 08:30 09:30", "C Review 09:15 10:00", "D Lunch 12:00 13:00"]
Input:    k = 120
Expected: "00:00"
```

**Case 5**

```
Input:    events = ["Alice Work 09:00 10:30", "Bob Project 10:00 11:00"]
Input:    k = 60
Expected: "00:00"
```

**Case 6**

```
Input:    events = ["A AllDay 00:00 22:59"]
Input:    k = 60
Expected: "23:00"
```

**Case 7**

```
Input:    events = ["Admin FullDayBlock 00:00 23:59"]
Input:    k = 1
Expected: ""
```

**Case 8**

```
Input:    events = ["Alice Morning 00:00 05:00", "Bob EarlyShift 00:00 06:00", "Charlie Brief 07:00 08:00", "David Meeting 10:00 11:00", "Eve Lunch 12:00 13:00"]
Input:    k = 60
Expected: "08:01"
```

**Case 9**

```
Input:    events = ["Person1 Block1 00:00 02:00", "Person2 Block2 01:00 03:00", "Person3 Block3 04:00 05:00", "Person4 Block4 06:00 07:00", "Person5 Block5 09:00 10:00", "Person6 Block6 11:00 12:00"]
Input:    k = 90
Expected: "07:01"
```
