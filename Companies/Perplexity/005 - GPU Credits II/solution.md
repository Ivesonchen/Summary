# GPU Credits II

| Field | Value |
| --- | --- |
| Company | Perplexity |
| Difficulty | HARD |
| Topics | HEAP, HASH_TABLE |
| Interview stage | SCREENING |
| Frequency | 10 |
| Source | https://www.hack2hire.com/question-bank/companies/perplexity/coding-questions/6913b4290ac116974ccedd12/practice?questionId=6913b4310ac116974ccedd13 |

## Problem

You are designing a system to manage GPU credits. Each credit grant has a unique ID and is valid during a specific time window. Credit grants may overlap in time.

Because of network delays, events such as adding or consuming credits may **arrive and be processed out of order** with respect to their `timestamp`. At any time, you may query the system for the total available credits at a particular timestamp or attempt to consume credits at a specified time.

Implement the `CreditSystem` class:

* `CreditSystem()` Initializes the credit system.

* `void grantCredit(String id, int amount, int startTime, int expirationTime)`
  Adds a new credit grant identified by `id`, with `amount` units. The grant is active during the interval `[startTime, expirationTime)`, meaning it is valid at `startTime` and no longer valid at `expirationTime`. Credit grants may overlap.

* `void subtract(int amount, int timestamp)`
  Records a credit usage event at `timestamp`. When replaying events in chronological order, this usage must be deducted from grants that are active at `timestamp`, starting from the grants that expire the soonest.

* `int getBalance(int timestamp)`
  Returns the total available credits at `timestamp` after replaying all currently known grants and subtracting events in chronological order.
  If any subtract event at time `t <= timestamp` cannot be fully covered by the grants active at time `t`, return `-1` instead.

**Constraints:**

* No two operations (`grantCredit` or `subtract`) share the same `timestamp`.
* All grants, usage events, and queries may arrive in any order.
* The result of `getBalance` is based on all events known so far and may change after later calls.
* All `amount`, `startTime`, and `expirationTime` are in the range [0, 1000].

**Example:**

> **Input:**
> ["CreditSystem", "grantCredit", "getBalance", "grantCredit", "subtract", "subtract", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance", "getBalance"]
> [[], ["a", 3, 10, 60], [10], ["b", 2, 20, 40], [1, 30], [3, 50], [10], [20], [30], [35], [40], [50]]
>
> **Output:**
> [null, null, 3, null, null, null, 3, 5, 4, 4, 3, 0]
>
> **Explanation:**
> - `CreditSystem cs = new CreditSystem();`
> - `cs.grantCredit("a", 3, 10, 60);` // Grants 3 credits for time [10, 59].
> - `cs.getBalance(10);` // Returns 3.
> - `cs.grantCredit("b", 2, 20, 40);` // Grants 2 credits for time [20, 39].
> - `cs.subtract(1, 30);` // Consumes 1 credit at t=30, deducted from the earliest-expiring grant ("b").
> - `cs.subtract(3, 50);` // Consumes 3 credits at t=50, only grant "a" is available.
> - `cs.getBalance(10);` // Returns 3. Only grant "a" active at t = 10.
> - `cs.getBalance(20);` // Returns 5. Both "a" and "b" are active at t = 20.
> - `cs.getBalance(30);` // Returns 4. Only 1 credit has been consumed at t = 30.
> - `cs.getBalance(35);` // Returns 4.
> - `cs.getBalance(40);` // Returns 3. Only "a" is active at t = 40.
> - `cs.getBalance(50);` // Returns 0. The remaining 3 credits are consumed.

## 推荐算法

**按时间重放发放和消费，用到期时间小顶堆优先扣除短期额度**

消费会永久减少对应批次的余额。迟到的发放可能使过去失败的消费重新成立，所以每次查询都从已知事件重算，不改动原记录。即使查询时有余额，只要此前有一次消费无法付清，仍要返回 −1。

设累计事件数 n。发放和记录消费的摊还时间 O(log(n+2))，一次查询最坏时间 O(n log(n+2))，事件表和重放空间 O(n)。

## 伪代码

```text
分别按生效时间保存发放批次，按消费时间累计扣款
查询时刻 T 时，合并不晚于 T 的事件时刻，按升序重放，初始堆为空
    到达时刻 t，先移除到期时间不大于 t 的批次
    把此时生效的批次复制进堆，最早到期的排在堆顶
    对当前消费，反复从堆顶取出额度，按需求和余量的较小值扣减
        如有未用完的批次，将其剩余量放回堆
    若堆已空仍有欠款，立即返回 −1
重放结束再移除截至 T 已到期的批次，返回其余批次的余额之和
```

## Solution

```java
import java.util.*;
import java.math.*;

class Grant {
    int end;
    int amount;

    Grant(int end, int amount) {
        this.end = end;
        this.amount = amount;
    }
}

class ActiveGrant {
    int end;
    int remaining;

    ActiveGrant(int end, int remaining) {
        this.end = end;
        this.remaining = remaining;
    }
}

class CreditSystem {
    private TreeMap<Integer, List<Grant>> grantsByStart;
    private TreeMap<Integer, Integer> usesByTime;

    public CreditSystem() {
        this.grantsByStart = new TreeMap<>();
        this.usesByTime = new TreeMap<>();
    }

    public void grantCredit(String id, int amount, int startTime, int expirationTime) {
        List<Grant> grants = grantsByStart.get(startTime);
        if (grants == null) {
            grants = new ArrayList<>();
            grantsByStart.put(startTime, grants);
        }
        grants.add(new Grant(expirationTime, amount));
    }

    public void subtract(int amount, int timestamp) {
        Integer current = usesByTime.get(timestamp);
        if (current == null) {
            current = 0;
        }
        usesByTime.put(timestamp, current + amount);
    }

    public int getBalance(int timestamp) {
        // Min-heap ordered by expiration time
        PriorityQueue<ActiveGrant> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));

        // Merge-iterate both maps up to timestamp
        Set<Integer> allTimes = new TreeSet<>();
        for (int time : grantsByStart.keySet()) {
            if (time <= timestamp) {
                allTimes.add(time);
            }
        }
        for (int time : usesByTime.keySet()) {
            if (time <= timestamp) {
                allTimes.add(time);
            }
        }

        for (int time : allTimes) {
            // Remove expired grants
            while (!pq.isEmpty() && pq.peek().end <= time) {
                pq.poll();
            }

            // Add grants starting at this time
            List<Grant> startsNow = grantsByStart.get(time);
            if (startsNow != null) {
                for (Grant g : startsNow) {
                    pq.offer(new ActiveGrant(g.end, g.amount));
                }
            }

            // Process subtract at this time
            Integer subtractAmount = usesByTime.get(time);
            if (subtractAmount != null) {
                int need = subtractAmount;
                List<ActiveGrant> temp = new ArrayList<>();

                while (need > 0 && !pq.isEmpty()) {
                    ActiveGrant ag = pq.poll();
                    int take = Math.min(need, ag.remaining);
                    ag.remaining -= take;
                    need -= take;

                    if (ag.remaining > 0) {
                        temp.add(ag);
                    }
                }

                // Put back grants with remaining credits
                for (ActiveGrant ag : temp) {
                    pq.offer(ag);
                }

                if (need > 0) {
                    return -1;
                }
            }
        }

        int total = 0;

        // Remove grants expired at timestamp
        while (!pq.isEmpty() && pq.peek().end <= timestamp) {
            pq.poll();
        }

        while (!pq.isEmpty()) {
            total += pq.poll().remaining;
        }

        return total;
    }
}
```

## Signature

```java
public void grantCredit(String id, int amount, int startTime, int expirationTime)
public void subtract(int amount, int timestamp)
public int getBalance(int timestamp)
```

## Test cases

**Case 1**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "a"
Input:    amount = 3
Input:    startTime = 10
Input:    expirationTime = 60
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 3
# grantCredit
Input:    id = "b"
Input:    amount = 2
Input:    startTime = 20
Input:    expirationTime = 40
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# subtract
Input:    amount = 3
Input:    timestamp = 50
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 3
# getBalance
Input:    timestamp = 20
Expected: 5
# getBalance
Input:    timestamp = 30
Expected: 4
# getBalance
Input:    timestamp = 35
Expected: 4
# getBalance
Input:    timestamp = 40
Expected: 3
# getBalance
Input:    timestamp = 50
Expected: 0
```

**Case 2**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: -1
# grantCredit
Input:    id = "a"
Input:    amount = 2
Input:    startTime = 10
Input:    expirationTime = 100
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 2
# getBalance
Input:    timestamp = 20
Expected: 2
# getBalance
Input:    timestamp = 30
Expected: 1
# getBalance
Input:    timestamp = 100
Expected: 0
```

**Case 3**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 1
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: -1
# grantCredit
Input:    id = "a"
Input:    amount = 1
Input:    startTime = 10
Input:    expirationTime = 100
Expected: null
# getBalance
Input:    timestamp = 10
Expected: 1
# getBalance
Input:    timestamp = 20
Expected: 1
# getBalance
Input:    timestamp = 30
Expected: 0
```

**Case 4**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "x"
Input:    amount = 10
Input:    startTime = 0
Input:    expirationTime = 50
Expected: null
# grantCredit
Input:    id = "y"
Input:    amount = 8
Input:    startTime = 10
Input:    expirationTime = 40
Expected: null
# subtract
Input:    amount = 3
Input:    timestamp = 15
Expected: null
# grantCredit
Input:    id = "z"
Input:    amount = 5
Input:    startTime = 20
Input:    expirationTime = 60
Expected: null
# subtract
Input:    amount = 7
Input:    timestamp = 25
Expected: null
# grantCredit
Input:    id = "w"
Input:    amount = 6
Input:    startTime = 5
Input:    expirationTime = 35
Expected: null
# subtract
Input:    amount = 4
Input:    timestamp = 30
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 45
Expected: null
# getBalance
Input:    timestamp = 5
Expected: 16
# getBalance
Input:    timestamp = 15
Expected: 21
# getBalance
Input:    timestamp = 25
Expected: 19
# getBalance
Input:    timestamp = 30
Expected: 15
# getBalance
Input:    timestamp = 40
Expected: 15
# getBalance
Input:    timestamp = 45
Expected: 13
# getBalance
Input:    timestamp = 55
Expected: 5
```

**Case 5**

```
# CreditSystem
Expected: null
# subtract
Input:    amount = 8
Input:    timestamp = 25
Expected: null
# grantCredit
Input:    id = "X"
Input:    amount = 5
Input:    startTime = 10
Input:    expirationTime = 30
Expected: null
# grantCredit
Input:    id = "Y"
Input:    amount = 10
Input:    startTime = 20
Input:    expirationTime = 50
Expected: null
# getBalance
Input:    timestamp = 25
Expected: 7
# grantCredit
Input:    id = "Z"
Input:    amount = 4
Input:    startTime = 0
Input:    expirationTime = 60
Expected: null
# getBalance
Input:    timestamp = 25
Expected: 11
# subtract
Input:    amount = 6
Input:    timestamp = 30
Expected: null
# getBalance
Input:    timestamp = 30
Expected: 5
# getBalance
Input:    timestamp = 50
Expected: 4
```

**Case 6**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "S"
Input:    amount = 3
Input:    startTime = 5
Input:    expirationTime = 6
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 5
Expected: null
# getBalance
Input:    timestamp = 4
Expected: 0
# getBalance
Input:    timestamp = 5
Expected: 1
# getBalance
Input:    timestamp = 6
Expected: 0
```

**Case 7**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "G1"
Input:    amount = 2
Input:    startTime = 0
Input:    expirationTime = 3
Expected: null
# grantCredit
Input:    id = "G2"
Input:    amount = 3
Input:    startTime = 1
Input:    expirationTime = 5
Expected: null
# grantCredit
Input:    id = "G3"
Input:    amount = 4
Input:    startTime = 2
Input:    expirationTime = 6
Expected: null
# subtract
Input:    amount = 5
Input:    timestamp = 2
Expected: null
# getBalance
Input:    timestamp = 2
Expected: 4
# subtract
Input:    amount = 3
Input:    timestamp = 4
Expected: null
# getBalance
Input:    timestamp = 4
Expected: 1
# getBalance
Input:    timestamp = 6
Expected: 0
```

**Case 8**

```
# CreditSystem
Expected: null
# grantCredit
Input:    id = "a"
Input:    amount = 1
Input:    startTime = 1
Input:    expirationTime = 4
Expected: null
# subtract
Input:    amount = 2
Input:    timestamp = 2
Expected: null
# getBalance
Input:    timestamp = 2
Expected: -1
# grantCredit
Input:    id = "c"
Input:    amount = 3
Input:    startTime = 3
Input:    expirationTime = 5
Expected: null
# getBalance
Input:    timestamp = 3
Expected: -1
```
