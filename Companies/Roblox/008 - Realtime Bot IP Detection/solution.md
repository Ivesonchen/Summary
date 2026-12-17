# Realtime Bot IP Detection

| Field | Value |
| --- | --- |
| Company | Roblox |
| Difficulty | MEDIUM |
| Topics | SLIDING_WINDOW, QUEUE |
| Interview stage | SCREENING |
| Frequency | 8 |
| Source | https://www.hack2hire.com/question-bank/companies/roblox/coding-questions/68ad766bcdaebe9459ce9a77/practice?questionId=68ad7692cdaebe9459ce9a78 |

## Problem

You are developing a lightweight, real-time bot detection system for a web service. The system tracks the number of requests from each IP address. And for each request, determine if the IP has exceeded a given maximum number of allowed requests within a window of consecutive seconds.  If so, the IP should be flagged as a bot for that request.

Implement the `DetectionSystem` class:

* `DetectionSystem(int threshold, int windowSize)`
  Initializes the system with the specified **maximum** allowed request count `threshold` and the time window length `windowSize`.

* `boolean isBot(int timestamp, String ip)`
  Registers a new request from the given IP address at the specified `timestamp`.
  Returns `true` if, **including** this request, the total number of requests from `ip` within the **inclusive** window `[timestamp - windowSize + 1, timestamp]` exceeds the threshold; otherwise, returns `false`.
  - Each IP's request history must be tracked independently.
  - You may assume that the timestamp is not decreasing.

**Constraints:**

* 1 ≤ `threshold` ≤ 10⁴
* 1 ≤ `windowSize` ≤ 10⁹
* 1 ≤ `timestamp` ≤ 10⁹
* Each `ip` is a non-empty string consisting only of digits and periods.
* The number of `isBot` calls will not exceed 10⁵.

**Example:**
> **Input:**
> \["DetectionSystem", "isBot", "isBot", "isBot", "isBot", "isBot"]
> \[\[2, 3], \[0, "192.168.1.10"], \[1, "192.168.1.10"], \[1, "192.168.1.10"], \[4, "10.0.0.25"], \[5, "192.168.1.10"]]
>
> **Output:**
> \[null, false, false, true, false, false]
>
> **Explanation:**
> - `DetectionSystem system = new DetectionSystem(2, 3)`;
> - `system.isBot(0, "192.168.1.10");` // Returns false.
> - `system.isBot(1, "192.168.1.10");` // Returns false.
> - `system.isBot(1, "192.168.1.10");` // Returns true. There are three requests from this IP within the time window [-1, 1], exceeding the threshold.
> - `system.isBot(4, "10.0.0.25");` // Returns false.
> - `system.isBot(5, "192.168.1.10");` // Returns false. Only one request from this IP exists within the time window [3, 5].

## 推荐算法

**按地址维护请求队列，计入本次请求后判断是否超限**

这道题要统计全部到达的请求，包括之前已被标记的请求。每个地址的时间戳独立排队，时间不倒退，所以过期项只会出现在队首。同一秒的多次请求各算一次，恰好达到阈值时还不标记。

设共处理 n 次请求，按定长地址计。初始化时间 O(1)，一次若移除 k 项需平均 O(k+1)，每项至多移除一次，均摊时间 O(1)。不再出现的地址也可能留有记录，最坏空间 O(n)。

## 伪代码

```text
初始化阈值和窗口秒数，给地址到队列的映射留空
收到地址 ip 在时刻 t 的请求时，取出它的队列，首次出现就新建
    算出左边界 t−窗口秒数+1
    从队首移除所有严格早于左边界的时间戳
    将 t 加到队尾，不论是否会触发标记
    返回该队列长度是否严格大于阈值
```

## Solution

```java
import java.util.*;
import java.math.*;

class DetectionSystem {
    private int threshold;
    private int windowSize;
    private Map<String, Queue<Integer>> map; // Map each IP to a deque of timestamps within the current window

    public DetectionSystem(int threshold, int windowSize) {
        this.threshold = threshold;
        this.windowSize = windowSize;
        this.map = new HashMap<>();
    }

    public boolean isBot(int timestamp, String ip) {
        map.putIfAbsent(ip, new LinkedList<>());
        Queue<Integer> requests = map.get(ip);

        int windowStart = timestamp - windowSize + 1;
        while (!requests.isEmpty() && requests.peek() < windowStart) {
            requests.poll();
        }

        requests.offer(timestamp);
        return requests.size() > threshold;
    }
}
```

## Signature

```java
public boolean isBot(int timestamp, String ip)
```

## Test cases

**Case 1**

```
# DetectionSystem
Input:    arg0 = 2
Input:    arg1 = 3
Expected: null
# isBot
Input:    timestamp = 0
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 4
Input:    ip = "10.0.0.25"
Expected: false
# isBot
Input:    timestamp = 5
Input:    ip = "192.168.1.10"
Expected: false
```

**Case 2**

```
# DetectionSystem
Input:    arg0 = 1
Input:    arg1 = 5
Expected: null
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "10.0.0.25"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 3
Input:    ip = "10.0.0.25"
Expected: true
# isBot
Input:    timestamp = 10
Input:    ip = "192.168.1.10"
Expected: false
```

**Case 3**

```
# DetectionSystem
Input:    arg0 = 2
Input:    arg1 = 4
Expected: null
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 3
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 6
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 7
Input:    ip = "192.168.1.10"
Expected: false
```

**Case 4**

```
# DetectionSystem
Input:    arg0 = 3
Input:    arg1 = 10
Expected: null
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 3
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 5
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 7
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 15
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 18
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 20
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 22
Input:    ip = "192.168.1.10"
Expected: true
```

**Case 5**

```
# DetectionSystem
Input:    arg0 = 2
Input:    arg1 = 5
Expected: null
# isBot
Input:    timestamp = 1
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 1
Input:    ip = "10.0.0.25"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "172.16.5.100"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "203.0.113.45"
Expected: false
# isBot
Input:    timestamp = 2
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 3
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 3
Input:    ip = "10.0.0.25"
Expected: false
# isBot
Input:    timestamp = 3
Input:    ip = "10.0.0.25"
Expected: true
# isBot
Input:    timestamp = 7
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 7
Input:    ip = "172.16.5.100"
Expected: false
# isBot
Input:    timestamp = 8
Input:    ip = "172.16.5.100"
Expected: false
# isBot
Input:    timestamp = 8
Input:    ip = "203.0.113.45"
Expected: false
# isBot
Input:    timestamp = 9
Input:    ip = "192.168.1.10"
Expected: false
# isBot
Input:    timestamp = 9
Input:    ip = "10.0.0.25"
Expected: false
# isBot
Input:    timestamp = 10
Input:    ip = "192.168.1.10"
Expected: true
# isBot
Input:    timestamp = 10
Input:    ip = "203.0.113.45"
Expected: false
```
