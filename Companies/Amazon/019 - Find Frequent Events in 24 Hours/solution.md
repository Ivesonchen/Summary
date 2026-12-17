# Find Frequent Events in 24 Hours

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW, HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 5 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/687e65afeab243475a7dfbf6/practice?questionId=687e65b7eab243475a7dfbf7 |

## Problem

You are given an array of log entries, where each entry contains a user ID, a timestamp, and an event type. Each entry represents an event performed by a user at a specific time.

Your task is to detect abnormal user behavior: find all users who have triggered a particular event more than `k` times in the past 24 hours.

Write a function that takes the log entries, the target event to detect, and the threshold `k`, and returns a list of user IDs that have triggered the target event more than `k` times within any rolling 24-hour window.

**Constraints:**
- Each log entry is a list in the format `[userID, timestamp, event]`.
- Timestamp is represented as an integer or string (format will be specified).
- There are no duplicate log entries.

**Example 1:**
>**Input:** logs = [[1, "2025-07-20 08:00:00", "login"], [1, "2025-07-20 09:00:00", "purchase"], [1, "2025-07-20 10:00:00", "login"], [1, "2025-07-21 07:50:00", "login"], [2, "2025-07-20 08:30:00", "login"], [2, "2025-07-21 08:00:00", "login"], [2, "2025-07-21 08:30:00", "login"]], targetEvent = "login", k = 2
**Output:** [1, 2]
**Explanation:**
> - User 1 logged in at 08:00, 10:00 (on 2025-07-20), and 07:50 (on 2025-07-21). Between 08:00 (2025-07-20) and 07:50 (2025-07-21), that's three logins within a 24-hour window, exceeding the threshold.
>- User 2 logged in at 08:30 (2025-07-20), 08:00, and 08:30 (2025-07-20), has three logins within a 24-hour window.

**Example 2:**
>**Input:** logs = [[3, "2025-07-20 09:00:00", "purchase"], [3, "2025-07-20 10:00:00", "login"], [3, "2025-07-21 09:00:00", "purchase"]], targetEvent = "purchase", k = 1
**Output:** [3]

**Example 3:**
>**Input:** logs = [[4, "2025-07-20 08:00:00", "login"], [4, "2025-07-20 09:00:00", "login"]], targetEvent = "login", k = 2
**Output:** []

## 推荐算法

**按用户分组，用滑动窗口寻找任意连续的 24 小时**

不能按自然日分桶，跨过午夜的两次事件可能只隔几秒。对每位用户的目标事件按发生时间排序，固定最新一条，再排除离它超过一天的旧记录。按本实现，两端恰好相差 24 小时仍算在一起，次数要严格大于 k。

设一共 n 条日志，用户 i 有 mᵢ 条目标事件。平均时间 O(n + Σmᵢ log(mᵢ + 1))，空间 O(n)。

## 伪代码

```text
只保留目标事件，把时间统一换算成秒，按用户编号归组
为每个用户按时间升序排列记录，左端从最早的一条开始
    依次把每条记录作为窗口右端
    只要两端相差超过 86400 秒，就把左端向后移动
    若窗口内的条数大于 k，记下该用户，停止检查此人的其他窗口
返回所有被记下的用户，每人只出现一次
```

## Solution

```java
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Solution {

    private static final long HOURS_24_IN_SECONDS = 24L * 60 * 60;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public List<String> detectAbnormalUsers(List<List<String>> logs, String targetEvent, int k) {
        Map<String, List<Long>> userEventTimestamps = new HashMap<>();

        // Filter logs by targetEvent and group timestamps by userId
        for (List<String> log : logs) {
            String userId = log.get(0);
            String timestampStr = log.get(1);
            String event = log.get(2);

            if (!event.equals(targetEvent)) {
                continue;
            }

            LocalDateTime dateTime = LocalDateTime.parse(timestampStr, formatter);
            long epochSeconds = dateTime.toEpochSecond(ZoneOffset.UTC);

            if (!userEventTimestamps.containsKey(userId)) {
                userEventTimestamps.put(userId, new ArrayList<Long>());
            }

            userEventTimestamps.get(userId).add(epochSeconds);
        }

        List<String> abnormalUsers = new ArrayList<>();

        // Check each user's timestamps using a sliding window
        for (Map.Entry<String, List<Long>> entry : userEventTimestamps.entrySet()) {
            String userId = entry.getKey();
            List<Long> timestamps = entry.getValue();

            Collections.sort(timestamps);

            int left = 0;
            for (int right = 0; right < timestamps.size(); right++) {
                while (timestamps.get(right) - timestamps.get(left) > HOURS_24_IN_SECONDS) {
                    left++;
                }
                if (right - left + 1 > k) {
                    abnormalUsers.add(userId);
                    break;
                }
            }
        }

        return abnormalUsers;
    }
}
```

## Signature

```java
public List<String> detectAbnormalUsers(List<List<String>> logs, String targetEvent, int k)
```

## Test cases

**Case 1**

```
Input:    logs = [["1", "2025-07-20 08:00:00", "login"], ["1", "2025-07-20 09:00:00", "purchase"], ["1", "2025-07-20 10:00:00", "login"], ["1", "2025-07-21 07:50:00", "login"], ["2", "2025-07-20 08:30:00", "login"], ["2", "2025-07-21 08:00:00", "login"], ["2", "2025-07-21 08:30:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: ["1", "2"]
```

**Case 2**

```
Input:    logs = [["3", "2025-07-20 09:00:00", "purchase"], ["3", "2025-07-20 10:00:00", "login"], ["3", "2025-07-21 09:00:00", "purchase"]]
Input:    targetEvent = "purchase"
Input:    k = 1
Expected: ["3"]
```

**Case 3**

```
Input:    logs = [["4", "2025-07-20 08:00:00", "login"], ["4", "2025-07-20 09:00:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: []
```

**Case 4**

```
Input:    logs = [["user1", "2025-07-20 08:00:00", "login"], ["user1", "2025-07-21 08:00:01", "login"], ["user1", "2025-07-21 08:30:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: []
```

**Case 5**

```
Input:    logs = [["user1", "2025-07-18 10:00:00", "login"], ["user1", "2025-07-19 10:00:00", "login"], ["user1", "2025-07-20 10:00:00", "login"], ["user1", "2025-07-21 10:00:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: []
```

**Case 6**

```
Input:    logs = [["user1", "2025-07-20 08:00:00", "login"], ["user1", "2025-07-21 08:30:00", "login"], ["user1", "2025-07-20 10:00:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 1
Expected: ["user1"]
```

**Case 7**

```
Input:    logs = [["user1", "2025-07-20 08:00:00", "login"], ["user1", "2025-07-20 09:00:00", "logout"], ["user1", "2025-07-20 10:00:00", "login"], ["user1", "2025-07-21 07:59:59", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: ["user1"]
```

**Case 8**

```
Input:    logs = [["user1", "2025-07-20 08:00:00", "login"], ["user2", "2025-07-20 08:00:00", "purchase"], ["user3", "2025-07-20 08:00:00", "login"], ["user3", "2025-07-21 07:59:59", "login"], ["user3", "2025-07-21 08:00:00", "login"]]
Input:    targetEvent = "login"
Input:    k = 2
Expected: ["user3"]
```
