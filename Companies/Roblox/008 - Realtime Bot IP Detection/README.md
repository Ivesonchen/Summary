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
