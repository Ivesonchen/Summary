# Design Request Rate limiter

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW |
| Interview stage | SCREENING |
| Frequency | 9 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ac40c41bf7d2097f647eef/practice?questionId=68ac41b61bf7d2097f647ef1 |

## Problem

You are building a rate limiter for a backend system. Incoming requests arrive at times specified by the array `timestamps`. Your task is to determine, for each request, whether it should be **allowed** or **rejected** based on the following rule:

* Each request at time `t` is allowed **if and only if**, after including it, there are **at most** `maxRequests` requests in the time window `[t - windowSize + 1, t]` (inclusive).
* Only requests that are **allowed** count toward the limit for future windows. Rejected requests do **not** contribute to capacity.

Return an array `result` where `result[i]` is set to `true` if the `$$i^{\text{th}}$$` request is allowed, and `false` if it is rejected.

**Constraints:**

* 1 ≤ `timestamps.length` ≤ `$$10^5$$`
* 1 ≤ `timestamps[i]` ≤ `$$10^9$$`
* 1 ≤ `maxRequests` ≤ `$$10^5$$`
* 1 ≤ `windowSize` ≤ `$$10^9$$`
* `timestamps` is strictly increasing.

**Example 1:**
> **Input:** timestamps = \[1, 100, 200, 250, 350], maxRequests = 2, windowSize = 200
> **Output:** \[true, true, false, true, true]
> **Explanation:**
>
> * At time 1, only 1 request so far in window \[1, 1] => allow.
> * At time 100, two requests in \[1, 100], both allowed so far => allow.
> * At time 200, three requests in \[1, 200], but limit is 2 => reject.
> * At time 250, the window is \[51, 250], two allowed requests in this window (100, 250) => allow.
> * At time 350, window is \[151, 350], two allowed requests (250, 350) => allow.

**Example 2:**
> **Input:** timestamps = \[10, 20, 30, 40], maxRequests = 3, windowSize = 50
> **Output:** \[true, true, true, false]

**Example 3:**
> **Input:** timestamps = \[1, 2, 3, 10, 11, 12, 20, 21, 22, 23], maxRequests = 2, windowSize = 5
> **Output:** \[true, true, false, true, true, false, true, true, false, false]

## 推荐算法

**只把获准请求加入滑动时间窗口**

时间戳严格递增，已过期的请求必在队首，移走后不会再次生效。窗口左端 t−windowSize+1 也算在内。当前请求只有在队中还留有名额时才能通过，拒绝的请求不能占用下次的名额。

设有 n 个请求，限额为 k。每个获准请求入队一次，最多出队一次，总时间 O(n)，队列空间 O(min(n,k))，另需 O(n) 结果空间。

## 伪代码

```text
准备空队列，按到达顺序处理请求
    对当前时刻 t 算出窗口左端 t−windowSize+1
    只要队首时间严格小于左端，就把它移走
    若队中请求数少于限额，记录真并把 t 加到队尾
    否则只记录假，不改变队列
返回与请求一一对应的判断结果
```

## Solution

```java
import java.util.*;
import java.math.*;

class Solution {
    public boolean[] rateLimit(int[] timestamps, int maxRequests, int windowSize) {
        boolean[] result = new boolean[timestamps.length];
        Queue<Integer> allowedRequests = new LinkedList<>();

        for (int i = 0; i < timestamps.length; i++) {
            int currentTime = timestamps[i];
            int windowStart = currentTime - windowSize + 1;

            // Remove requests outside the current window
            while (!allowedRequests.isEmpty() && allowedRequests.peek() < windowStart) {
                allowedRequests.poll();
            }

            // Check if we can allow this request
            if (allowedRequests.size() < maxRequests) {
                allowedRequests.offer(currentTime);
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }
}
```

## Signature

```java
public boolean[] rateLimit(int[] timestamps, int maxRequests, int windowSize)
```

## Test cases

**Case 1**

```
Input:    timestamps = [1, 100, 200, 250, 350]
Input:    maxRequests = 2
Input:    windowSize = 200
Expected: [true, true, false, true, true]
```

**Case 2**

```
Input:    timestamps = [10, 20, 30, 40]
Input:    maxRequests = 3
Input:    windowSize = 50
Expected: [true, true, true, false]
```

**Case 3**

```
Input:    timestamps = [1, 2, 3, 10, 11, 12, 20, 21, 22, 23]
Input:    maxRequests = 2
Input:    windowSize = 5
Expected: [true, true, false, true, true, false, true, true, false, false]
```

**Case 4**

```
Input:    timestamps = [1, 2, 3, 4, 5]
Input:    maxRequests = 2
Input:    windowSize = 10
Expected: [true, true, false, false, false]
```

**Case 5**

```
Input:    timestamps = [100]
Input:    maxRequests = 1
Input:    windowSize = 50
Expected: [true]
```
