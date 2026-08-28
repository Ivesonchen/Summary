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
