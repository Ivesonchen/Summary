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
