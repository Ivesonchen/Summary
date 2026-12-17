# Find Users with Valid Login Sessions

| Field | Value |
| --- | --- |
| Company | Linkedin |
| Difficulty | MEDIUM |
| Topics | HASH_TABLE |
| Interview stage | ONSITE |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/linkedin/coding-questions/68acfb6c1bf7d2097f647f6f/practice?questionId=68acfc391bf7d2097f647f71 |

## Problem

A monitoring system produces a list `logs`, where each entry records a user's action at a specific moment in time. Each log entry has the following format: `"<userId> <action> <timestamp>"`

* `userId` is a string that uniquely identifies a user.
* `action` is either `"signin"`or `"signout"`.
* `timestamp` is a non-negative integer.

You are given `logs` and an integer `maxTime`. The entries in `logs` are already sorted in chronological order.

A session is defined as a sign-in followed by the next sign-out for the same user. A session is considered **valid** if its duration is **at most** `maxTime`, where duration is the difference between the sign-out and sign-in timestamps.

Return all user IDs that have **at least** one valid session. You may return the result in any order.

**Constraints:**

* 1 ≤ `logs.length` ≤ 10⁴
* 0 ≤ `timestamp` ≤ 10⁹
* 1 ≤ `maxTime` ≤ 10⁹

**Example 1:**

> **Input:** logs = ["user1 signin 23", "user1 signout 40"], maxTime = 20
> **Output:** ["user1"]
> **Explanation:** User "user1" signs in at 23 and signs out at 40. The session duration is 17, which does not exceed 20. So, "user1" is included in the result.

**Example 2:**

> **Input:** logs = ["user1 signin 1", "user1 signout 15", "user2 signin 5", "user2 signout 7"], maxTime = 10
> **Output:** ["user2"]

**Example 3:**

> **Input:** logs = [ "user1 signin 0", "user1 signout 50", "user1 signin 60", "user1 signout 65", "user2 signin 10", "user2 signout 15", "user2 signin 100", "user2 signout 300" ], maxTime = 10
> **Output:** ["user1", "user2"]

## 推荐算法

**按用户配对时间事件，用集合保留至少一次达标的编号**

只需判断每个用户是否有一段时长不超过上限。若同一用户连续出现多个开始事件，最近一次与下个结束事件相隔最短。结束时消费掉这条记录，后续结束就不会重复配对。

日志有 n 条，共 L 个字符，涉及 u 个用户。按给定时间顺序扫描，平均时间 O(n + L)，按用户保存的状态和结果占 O(u) 个条目，另有当前行的解析空间。

## 伪代码

```text
准备一张待配对开始时间表和一个达标用户集合
逐行拆出用户编号、事件类型和时刻，字段数不对就跳过
    读到 signin 时，更新该用户最近的开始时刻
    读到 signout 却没有对应开始时刻时，跳过这一条
    否则用结束时刻减去开始时刻，差值在 0 到 maxTime 之间且含两端时把用户加入集合
    不论是否达标，移除这次已配对的开始记录
返回集合中的所有用户编号，顺序不限
```

## Solution

```java
import java.util.*;
import java.math.*;

class ValidSessionFinder {
    public List<String> findValidUserIds(List<String> logs, int maxTime) {
        Map<String, Integer> signMap = new HashMap<>();
        Set<String> good = new HashSet<>();

        for (String log : logs) {
            String[] arr = log.trim().split("\\s+");
            if (arr.length != 3) {
                continue;
            }

            String user = arr[0];
            String act = arr[1];
            int time = Integer.parseInt(arr[2]);

            if (act.equals("signin")) {
                signMap.put(user, time);
            } else {
                if (signMap.containsKey(user)) {
                    int start = signMap.get(user);
                    int dur = time - start;
                    if (dur >= 0 && dur <= maxTime) {
                        good.add(user);
                    }
                    signMap.remove(user);
                }
            }
        }

        return new ArrayList<>(good);
    }
}
```

## Signature

```java
public List<String> findValidUserIds(List<String> logs, int maxTime)
```

## Test cases

**Case 1**

```
Input:    logs = ["user1 signin 23", "user1 signout 40"]
Input:    maxTime = 20
Expected: ["user1"]
```

**Case 2**

```
Input:    logs = ["user1 signin 1", "user1 signout 15", "user2 signin 5", "user2 signout 7"]
Input:    maxTime = 10
Expected: ["user2"]
```

**Case 3**

```
Input:    logs = ["user1 signin 0", "user1 signout 50", "user1 signin 60", "user1 signout 65", "user2 signin 10", "user2 signout 15", "user2 signin 100", "user2 signout 300"]
Input:    maxTime = 10
Expected: ["user1", "user2"]
```

**Case 4**

```
Input:    logs = ["user1 signin 0", "user2 signin 5", "user1 signout 3", "user1 signin 10", "user1 signout 40", "user2 signout 8", "user3 signin 7", "user3 signout 50", "user4 signin 100", "user4 signout 105"]
Input:    maxTime = 10
Expected: ["user1", "user2", "user4"]
```

**Case 5**

```
Input:    logs = ["user5 signout 10", "user5 signin 20", "user5 signout 25"]
Input:    maxTime = 10
Expected: ["user5"]
```

**Case 6**

```
Input:    logs = ["user6 signin 1", "user7 signin 2", "user8 signin 3"]
Input:    maxTime = 10
Expected: []
```

**Case 7**

```
Input:    logs = ["user9 signin 0", "user9 signout 200", "user10 signin 5", "user10 signout 300", "user11 signin 3", "user11 signout 20"]
Input:    maxTime = 10
Expected: []
```
