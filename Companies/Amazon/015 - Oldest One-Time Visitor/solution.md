# Oldest One-Time Visitor

| Field | Value |
| --- | --- |
| Company | Amazon |
| Difficulty | MEDIUM |
| Topics | QUEUE |
| Interview stage | ONSITE |
| Frequency | 7 |
| Source | https://www.hack2hire.com/question-bank/companies/amazon/coding-questions/688aefa53867670cfb894128/practice?questionId=688aefae3867670cfb894129 |

## Problem

Design a system for an e-commerce website to identify users who have visited the site only once.

Every time a user logs in, the system records their login using a unique username. Your goal is to track these users and efficiently retrieve the username of the **oldest one-time visitor**, that is, the first user (in order of login) who has logged in exactly once.

Implement a class `UserTracker` with the following methods:
- `UserTracker()` Initialize the user tracker system.
- `void userLogin(String username)` This method is called whenever a user logs in. Each login is recorded, and users may log in multiple times.
- `String getOldestOneTimeVisitingUser()` Returns the username of the **earliest logged-in user** who has visited the site **only once**. If there is no such user, return an empty string.

**Constraints:**
- Each username is a non-empty string of up to 100 characters.
- Method `userLogin` can be called up to `$$10^5$$` times.
- Usernames are case-sensitive.

**Example**
> **Input:**
> ["UserTracker", "userLogin", "userLogin", "userLogin", "userLogin", "getOldestOneTimeVisitingUser"]
> [[], ["john"], ["jeff"], ["jeff"], ["alice"]]
>
> **Output:**
> [null, null, null, null, null, "john"]
>
> **Explanation:**
> - `UserTracker tracker = new UserTracker();`
> - `tracker.userLogin("john");`
> - `tracker.userLogin("jeff");`
> - `tracker.userLogin("jeff");`
> - `tracker.userLogin("alice");`
> - `tracker.getOldestOneTimeVisitingUser();` // Returns "john". As "john" and "alice" are the only one-time visitors, and "john" is the oldest.

## 推荐算法

**队列保留时间顺序，频次表判断是否仍有资格**

一个人第二次出现之后，就不可能再恢复为“只来过一次”。把判断推迟到查询队首时做，失去资格的记录可以永久弹出，首个仍合格的就是最早的那位。

设共有 n 次访问。登录平均时间 O(1)，查询单次最坏 O(n)，全部操作均摊 O(1)，空间 O(n)。

## 伪代码

```text
建立访问次数表和按到达先后排列的空队列
每次登录，把该名字的次数加一，并把名字加入队尾
查询时反复检查队首：
    若该名字只出现一次，返回名字，不将它移除
    否则永久丢弃这条记录，继续看下一个
若队列已空，返回空字符串
```

## Solution

```java
import java.util.*;

public class UserTracker {
    private Map<String, Integer> freqMap;
    private Queue<String> queue;

    public UserTracker() {
        freqMap = new HashMap<>();
        queue = new LinkedList<>();
    }

    public void userLogin(String username) {
        freqMap.put(username, freqMap.getOrDefault(username, 0) + 1);
        queue.offer(username);
    }

    public String getOldestOneTimeVisitingUser() {
        while (!queue.isEmpty()) {
            String current = queue.peek();
            if (freqMap.get(current) == 1) {
                return current;
            }
            queue.poll();
        }
        return "";
    }
}
```

## Signature

```java
public void userLogin(String username)
public String getOldestOneTimeVisitingUser()
```

## Test cases

**Case 1**

```
# UserTracker
Expected: null
# userLogin
Input:    username = "john"
Expected: null
# userLogin
Input:    username = "jeff"
Expected: null
# userLogin
Input:    username = "jeff"
Expected: null
# userLogin
Input:    username = "alice"
Expected: null
# getOldestOneTimeVisitingUser
Expected: "john"
```

**Case 2**

```
# UserTracker
Expected: null
# userLogin
Input:    username = "alice"
Expected: null
# userLogin
Input:    username = "bob"
Expected: null
# getOldestOneTimeVisitingUser
Expected: "alice"
```

**Case 3**

```
# UserTracker
Expected: null
# userLogin
Input:    username = "alice"
Expected: null
# userLogin
Input:    username = "bob"
Expected: null
# userLogin
Input:    username = "alice"
Expected: null
# getOldestOneTimeVisitingUser
Expected: "bob"
```
