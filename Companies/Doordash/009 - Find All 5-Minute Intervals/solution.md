# Find All 5-Minute Intervals

| Field | Value |
| --- | --- |
| Company | Doordash |
| Difficulty | MEDIUM |
| Topics | STRING |
| Interview stage | SCREENING |
| Frequency | 6 |
| Source | https://www.hack2hire.com/question-bank/companies/doordash/coding-questions/6782d1833cd890ccd3798fc4/practice?questionId=6782d18f3cd890ccd3798fc5 |

## Problem

Generate all timestamps at 5-minute intervals between a given start datetime and end datetime. The datetime format is `"Day HH:MM AM/PM"`, such as `"Mon 10:00 AM"` or `"Fri 12:00 PM"`. The result should be returned in ascending chronological order.

Note that the week is cyclic and the start time should **not** be included in the result, but the end time can be, and the initial generation time should be exactly 5 minutes after the start time.

**Constraints:**
- The input datetimes are valid and follow the `"Day HH:MM AM/PM"` format.
- `start` and `end` can span across different days, considering the week cycle.
- `start` and `end` are within the same week cycle

**Example 1:**
> **Input:** start = "Mon 10:57 AM", end = "Mon 11:15 AM"
**Output:** ["Mon 11:02 AM", "Mon 11:07 AM", "Mon 11:12 AM"]
**Explanation:** Starting just after "Mon 10:57 AM", the next 5-minute intervals are "Mon 11:02 AM", "Mon 11:07 AM", and "Mon 11:12 AM", all of which are before or equal to the end time "Mon 11:15 AM".

**Example 2:**
> **Input:** start = "Fri 11:55 AM", end = "Fri 12:10 PM"
**Output:** ["Fri 12:00 PM", "Fri 12:05 PM", "Fri 12:10 PM"]

**Example 3:**
> **Input:** start = "Sun 11:50 PM", end = "Mon 12:10 AM"
**Output:** ["Sun 11:55 PM", "Mon 12:00 AM", "Mon 12:05 AM", "Mon 12:10 AM"]

## 推荐算法

**把一周看成首尾相接的分钟序列，按距起点的偏移筛选**

五分钟的间隔从给定起点算，不是向下一个整五分对齐。先换算成从周一零点起的分钟数，经过周日午夜时回到零。起点不输出，终点只有恰好落在某个五分钟间隔上才输出。

设起终点顺着一周前进相隔 D 分钟。示例逐分钟检查，时间 O(D + 1)，额外空间 O(1)，结果占 O(⌊D/5⌋) 空间。

## 伪代码

```text
星期一到星期日编号为 0 到 6，记一周分钟数 W = 7 × 24 × 60
把起终点换成周内分钟数，凌晨 12 点转为 0 点，中午 12 点仍为 12 点
从起点后一分开始按分钟前进，超过一周就对 W 取余，起终点相同则不遍历
    计算从起点到当前时刻的分钟差，若为负就加 W
    当分钟差是 5 的倍数，转回星期、两位时分和 AM 或 PM，追加到结果
    检查完终点即停止
返回按经过时间排列的列表
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public List<String> getAllIntervals(String start, String end) {
        // Map days to their corresponding order in the week
        Map<String, Integer> dayMap = new HashMap<>();
        dayMap.put("Mon", 0);
        dayMap.put("Tue", 1);
        dayMap.put("Wed", 2);
        dayMap.put("Thu", 3);
        dayMap.put("Fri", 4);
        dayMap.put("Sat", 5);
        dayMap.put("Sun", 6);

        int totalWeekMinutes = 7 * 24 * 60;

        // Convert start and end datetime to total minutes since week start
        int startMinutes = convertToMinutes(start, dayMap);
        int endMinutes = convertToMinutes(end, dayMap);

        List<String> result = new ArrayList<>();

        // Calculate the difference considering the week cycle
        int current = (startMinutes + 1) % totalWeekMinutes;
        while (current != (endMinutes + 1) % totalWeekMinutes) {
            if (isInterval(startMinutes, current)) {
                result.add(convertToTimeString(current));
            }
            if (current == endMinutes) {
                break;
            }
            current = (current + 1) % totalWeekMinutes;
        }

        return result;
    }

    private boolean isInterval(int start, int current) {
        int diff = current - start;
        if (diff < 0) {
            diff += 7 * 24 * 60;
        }
        return diff % 5 == 0;
    }

    private int convertToMinutes(String datetime, Map<String, Integer> dayMap) {
        String[] parts = datetime.split(" ");
        String day = parts[0];
        String time = parts[1];
        String period = parts[2];

        String[] timeParts = time.split(":");
        int hour = Integer.parseInt(timeParts[0]);
        int minute = Integer.parseInt(timeParts[1]);

        if (period.equals("PM") && hour != 12) {
            hour += 12;
        }
        if (period.equals("AM") && hour == 12) {
            hour = 0;
        }

        return dayMap.get(day) * 24 * 60 + hour * 60 + minute;
    }

    private String convertToTimeString(int totalMinutes) {
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        int dayIndex = totalMinutes / (24 * 60) % 7;
        int minutesInDay = totalMinutes % (24 * 60);
        int hour = minutesInDay / 60;
        int minute = minutesInDay % 60;

        String period = "AM";
        if (hour >= 12) {
            period = "PM";
            if (hour > 12) {
                hour -= 12;
            }
        }
        if (hour == 0) {
            hour = 12;
        }

        return String.format("%s %02d:%02d %s", days[dayIndex], hour, minute, period);
    }
}
```

## Signature

```java
public List<String> getAllIntervals(String start, String end)
```

## Test cases

**Case 1**

```
Input:    start = "Mon 10:57 AM"
Input:    end = "Mon 11:15 AM"
Expected: ["Mon 11:02 AM", "Mon 11:07 AM", "Mon 11:12 AM"]
```

**Case 2**

```
Input:    start = "Fri 11:55 AM"
Input:    end = "Fri 12:10 PM"
Expected: ["Fri 12:00 PM", "Fri 12:05 PM", "Fri 12:10 PM"]
```

**Case 3**

```
Input:    start = "Sun 11:50 PM"
Input:    end = "Mon 12:10 AM"
Expected: ["Sun 11:55 PM", "Mon 12:00 AM", "Mon 12:05 AM", "Mon 12:10 AM"]
```

**Case 4**

```
Input:    start = "Wed 12:00 AM"
Input:    end = "Wed 12:01 AM"
Expected: []
```

**Case 5**

```
Input:    start = "Thu 11:58 PM"
Input:    end = "Fri 12:27 AM"
Expected: ["Fri 12:03 AM", "Fri 12:08 AM", "Fri 12:13 AM", "Fri 12:18 AM", "Fri 12:23 AM"]
```
